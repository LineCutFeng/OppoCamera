package com.oplus.tbl.exoplayer2.effect;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import androidx.annotation.CallSuper;
import androidx.annotation.RequiresApi;
import com.google.common.util.concurrent.MoreExecutors;
import com.oplus.aiunit.vision.y95;
import com.oplus.tbl.exoplayer2.GlObjectsProvider;
import com.oplus.tbl.exoplayer2.GlTextureInfo;
import com.oplus.tbl.exoplayer2.VideoFrameProcessingException;
import com.oplus.tbl.exoplayer2.effect.ConvolutionFunction1D;
import com.oplus.tbl.exoplayer2.effect.GlShaderProgram;
import com.oplus.tbl.exoplayer2.effect.SeparableConvolutionShaderProgram;
import com.oplus.tbl.exoplayer2.util.Assertions;
import com.oplus.tbl.exoplayer2.util.GlProgram;
import com.oplus.tbl.exoplayer2.util.GlUtil;
import com.oplus.tbl.exoplayer2.util.Size;
import com.oplus.tbl.exoplayer2.util.UnstableApi;
import java.io.IOException;
import java.nio.ShortBuffer;
import java.util.concurrent.Executor;

@RequiresApi(26)
@UnstableApi
/* loaded from: classes11.dex */
public class SeparableConvolutionShaderProgram implements GlShaderProgram {
    private static final int FP16_EXPONENT_BIAS = 15;
    private static final int FP16_EXPONENT_SHIFT = 10;
    private static final int FP16_SIGN_SHIFT = 15;
    private static final int FP32_EXPONENT_BIAS = 127;
    private static final int FP32_EXPONENT_SHIFT = 23;
    private static final int FP32_SHIFTED_EXPONENT_MASK = 255;
    private static final int FP32_SIGNIFICAND_MASK = 8388607;
    private static final int FP32_SIGN_SHIFT = 31;
    private static final String FRAGMENT_SHADER_PATH = "shaders/fragment_shader_separable_convolution_es2.glsl";
    private static final int FUNCTION_LUT_PADDING = 5;
    private static final int RASTER_SAMPLES_PER_TEXEL = 5;
    private static final String VERTEX_SHADER_PATH = "shaders/vertex_shader_transformation_es2.glsl";
    private final ConvolutionFunction1D.Provider convolutionFunction1DProvider;
    private GlShaderProgram.ErrorListener errorListener;
    private Executor errorListenerExecutor;
    private float functionLutCenterX;
    private float functionLutDomainStart;
    private float functionLutTexelStep;
    private GlTextureInfo functionLutTexture;
    private float functionLutWidth;
    private final GlProgram glProgram;
    private GlShaderProgram.InputListener inputListener;
    private Size intermediateSize;
    private GlTextureInfo intermediateTexture;
    private ConvolutionFunction1D lastConvolutionFunction;
    private Size lastInputSize;
    private GlShaderProgram.OutputListener outputListener;
    private Size outputSize;
    private GlTextureInfo outputTexture;
    private boolean outputTextureInUse;
    private final boolean useHdr;

    /* loaded from: classes11.dex */
    public static final class SeparableConvolutionWrapper implements ConvolutionFunction1D.Provider {
        private final float scaleHeight;
        private final float scaleWidth;
        private final SeparableConvolution separableConvolution;

        public SeparableConvolutionWrapper(SeparableConvolution separableConvolution, float f, float f2) {
            this.separableConvolution = separableConvolution;
            this.scaleWidth = f;
            this.scaleHeight = f2;
        }

        @Override // com.oplus.tbl.exoplayer2.effect.ConvolutionFunction1D.Provider
        public Size configure(Size size) {
            return new Size((int) (((float) size.getWidth()) * this.scaleWidth), (int) (((float) size.getHeight()) * this.scaleHeight));
        }

        @Override // com.oplus.tbl.exoplayer2.effect.ConvolutionFunction1D.Provider
        public ConvolutionFunction1D getConvolution(long j) {
            return this.separableConvolution.getConvolution(j);
        }
    }

    public SeparableConvolutionShaderProgram(Context context, boolean z, SeparableConvolution separableConvolution, float f, float f2) {
        this(context, z, new SeparableConvolutionWrapper(separableConvolution, f, f2));
    }

    private GlTextureInfo configurePixelTexture(GlObjectsProvider glObjectsProvider, GlTextureInfo glTextureInfo, Size size) {
        if (size.getWidth() == glTextureInfo.width && size.getHeight() == glTextureInfo.height) {
            return glTextureInfo;
        }
        glTextureInfo.release();
        return glObjectsProvider.createBuffersForTexture(GlUtil.createTexture(size.getWidth(), size.getHeight(), this.useHdr), size.getWidth(), size.getHeight());
    }

    private void ensureTexturesAreConfigured(GlObjectsProvider glObjectsProvider, Size size, long j) {
        this.outputSize = this.convolutionFunction1DProvider.configure(size);
        ConvolutionFunction1D convolution = this.convolutionFunction1DProvider.getConvolution(j);
        if (!convolution.equals(this.lastConvolutionFunction)) {
            updateFunctionTexture(glObjectsProvider, convolution);
            this.lastConvolutionFunction = convolution;
        }
        if (!size.equals(this.lastInputSize)) {
            this.glProgram.setBufferAttribute("aFramePosition", GlUtil.getNormalizedCoordinateBounds(), 4);
            float[] create4x4IdentityMatrix = GlUtil.create4x4IdentityMatrix();
            this.glProgram.setFloatsUniform("uTransformationMatrix", create4x4IdentityMatrix);
            this.glProgram.setFloatsUniform("uTexTransformationMatrix", create4x4IdentityMatrix);
            Size size2 = new Size(this.outputSize.getWidth(), size.getHeight());
            this.intermediateSize = size2;
            this.intermediateTexture = configurePixelTexture(glObjectsProvider, this.intermediateTexture, size2);
            this.outputTexture = configurePixelTexture(glObjectsProvider, this.outputTexture, this.outputSize);
            this.lastInputSize = size;
        }
    }

    private static short fp16FromFloat(float f) {
        int floatToRawIntBits = Float.floatToRawIntBits(f);
        int i = floatToRawIntBits >>> 31;
        int i2 = (floatToRawIntBits >>> 23) & 255;
        int i3 = floatToRawIntBits & FP32_SIGNIFICAND_MASK;
        int i4 = 31;
        int i5 = 0;
        if (i2 != 255) {
            int i6 = (i2 - 127) + 15;
            if (i6 < 31) {
                if (i6 > 0) {
                    i5 = i3 >>> 13;
                    if ((i3 & 8191) + (i5 & 1) > 4096) {
                        i5++;
                    }
                    i4 = i6;
                } else if (i6 >= -10) {
                    int i7 = i3 | 8388608;
                    int i8 = 14 - i6;
                    int i9 = i7 >>> i8;
                    if ((i7 & ((1 << i8) - 1)) + (i9 & 1) > (1 << (i8 - 1))) {
                        i9++;
                    }
                    i4 = 0;
                    i5 = i9;
                } else {
                    i4 = 0;
                }
            }
        } else if (i3 != 0) {
            i5 = 512;
        }
        return (short) ((i << 15) | ((i4 << 10) + i5));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$queueInputFrame$1(GlUtil.GlException glException, long j) {
        this.errorListener.onError(VideoFrameProcessingException.from(glException, j));
    }

    private void renderHorizontal(GlTextureInfo glTextureInfo) {
        GlTextureInfo glTextureInfo2 = this.intermediateTexture;
        GlUtil.focusFramebufferUsingCurrentContext(glTextureInfo2.fboId, glTextureInfo2.width, glTextureInfo2.height);
        GlUtil.clearFocusedBuffers();
        renderOnePass(glTextureInfo.texId, true);
    }

    private void renderOnePass(int i, boolean z) {
        int i2;
        if (z) {
            i2 = this.lastInputSize.getWidth();
        } else {
            i2 = this.intermediateSize.getHeight();
        }
        this.glProgram.use();
        this.glProgram.setSamplerTexIdUniform("uTexSampler", i, 0);
        this.glProgram.setIntUniform("uIsHorizontal", z ? 1 : 0);
        float f = (float) i2;
        this.glProgram.setFloatUniform("uSourceTexelSize", 1.0f / f);
        this.glProgram.setFloatUniform("uSourceFullSize", f);
        this.glProgram.setFloatUniform("uConvStartTexels", this.functionLutDomainStart);
        this.glProgram.setFloatUniform("uConvWidthTexels", this.functionLutWidth);
        this.glProgram.setFloatUniform("uFunctionLookupStepSize", this.functionLutTexelStep);
        this.glProgram.setFloatsUniform("uFunctionLookupCenter", new float[]{this.functionLutCenterX, 0.5f});
        this.glProgram.setSamplerTexIdUniform("uFunctionLookupSampler", this.functionLutTexture.texId, 1);
        this.glProgram.bindAttributesAndUniforms();
        GLES20.glDrawArrays(5, 0, 4);
        GlUtil.checkGlError();
    }

    private void renderVertical() {
        GlTextureInfo glTextureInfo = this.outputTexture;
        GlUtil.focusFramebufferUsingCurrentContext(glTextureInfo.fboId, glTextureInfo.width, glTextureInfo.height);
        GlUtil.clearFocusedBuffers();
        renderOnePass(this.intermediateTexture.texId, false);
    }

    private void updateFunctionTexture(GlObjectsProvider glObjectsProvider, ConvolutionFunction1D convolutionFunction1D) {
        float f;
        int ceil = (int) Math.ceil((double) ((convolutionFunction1D.width() * 5.0f) + 10.0f));
        float f2 = (float) ceil;
        this.functionLutTexelStep = 1.0f / (f2 / 5.0f);
        ShortBuffer allocate = ShortBuffer.allocate(ceil * 4);
        float domainStart = convolutionFunction1D.domainStart();
        int i = 0;
        for (int i2 = 0; i2 < ceil; i2++) {
            int i3 = i2 - 5;
            float f3 = (((float) i3) * 0.2f) + domainStart;
            if (i3 < 0 || i2 > ceil - 5) {
                f = 0.0f;
            } else {
                f = convolutionFunction1D.value(f3);
            }
            short fp16FromFloat = fp16FromFloat(f);
            int i4 = i + 1;
            allocate.put(i, fp16FromFloat);
            int i5 = i4 + 1;
            allocate.put(i4, fp16FromFloat);
            int i6 = i5 + 1;
            allocate.put(i5, fp16FromFloat);
            i = i6 + 1;
            allocate.put(i6, fp16FromFloat(1.0f));
        }
        this.functionLutCenterX = (-(domainStart - 1.1f)) / (0.2f * f2);
        this.functionLutDomainStart = convolutionFunction1D.domainStart();
        this.functionLutWidth = convolutionFunction1D.width();
        Bitmap createBitmap = Bitmap.createBitmap(ceil, 1, Bitmap.Config.RGBA_F16);
        createBitmap.copyPixelsFromBuffer(allocate);
        GlTextureInfo glTextureInfo = this.functionLutTexture;
        if (glTextureInfo == GlTextureInfo.UNSET || glTextureInfo.width != ceil) {
            glTextureInfo.release();
            this.functionLutTexture = glObjectsProvider.createBuffersForTexture(GlUtil.createTexture(ceil, 1, true), ceil, 1);
        }
        GLUtils.texImage2D(3553, 0, createBitmap, 0);
        GlUtil.checkGlError();
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlShaderProgram
    public final void flush() {
        this.outputTextureInUse = false;
        this.inputListener.onFlush();
        this.inputListener.onReadyToAcceptInputFrame();
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlShaderProgram
    public final void queueInputFrame(GlObjectsProvider glObjectsProvider, GlTextureInfo glTextureInfo, long j) {
        Assertions.checkState(!this.outputTextureInUse, "The shader program does not currently accept input frames. Release prior output frames first.");
        try {
            ensureTexturesAreConfigured(glObjectsProvider, new Size(glTextureInfo.width, glTextureInfo.height), j);
            this.outputTextureInUse = true;
            renderHorizontal(glTextureInfo);
            renderVertical();
            onBlurRendered(glTextureInfo);
            GLES20.glDrawArrays(5, 0, 4);
            GlUtil.checkGlError();
            this.inputListener.onInputFrameProcessed(glTextureInfo);
            this.outputListener.onOutputFrameAvailable(this.outputTexture, j);
        } catch (GlUtil.GlException e) {
            this.errorListenerExecutor.execute(new Runnable(e, j) { // from class: com.oplus.aiunit.vision.lyj
                public final /* synthetic */ GlUtil.GlException b;
                public final /* synthetic */ long c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    SeparableConvolutionShaderProgram.this.lambda$queueInputFrame$1(this.b, this.c);
                }
            });
        }
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlShaderProgram
    @CallSuper
    public void release() {
        try {
            this.outputTexture.release();
            this.intermediateTexture.release();
            this.functionLutTexture.release();
            this.glProgram.delete();
        } catch (GlUtil.GlException e) {
            throw new VideoFrameProcessingException(e);
        }
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlShaderProgram
    public final void releaseOutputFrame(GlTextureInfo glTextureInfo) {
        this.outputTextureInUse = false;
        this.inputListener.onReadyToAcceptInputFrame();
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlShaderProgram
    public final void setErrorListener(Executor executor, GlShaderProgram.ErrorListener errorListener) {
        this.errorListenerExecutor = executor;
        this.errorListener = errorListener;
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlShaderProgram
    public final void setInputListener(GlShaderProgram.InputListener inputListener) {
        this.inputListener = inputListener;
        if (!this.outputTextureInUse) {
            inputListener.onReadyToAcceptInputFrame();
        }
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlShaderProgram
    public final void setOutputListener(GlShaderProgram.OutputListener outputListener) {
        this.outputListener = outputListener;
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlShaderProgram
    public final void signalEndOfCurrentInputStream() {
        this.outputListener.onCurrentOutputStreamEnded();
    }

    public SeparableConvolutionShaderProgram(Context context, boolean z, ConvolutionFunction1D.Provider provider) {
        this.useHdr = z;
        this.convolutionFunction1DProvider = provider;
        this.inputListener = new GlShaderProgram.InputListener() { // from class: com.oplus.tbl.exoplayer2.effect.SeparableConvolutionShaderProgram.1
        };
        this.outputListener = new GlShaderProgram.OutputListener() { // from class: com.oplus.tbl.exoplayer2.effect.SeparableConvolutionShaderProgram.2
        };
        this.errorListener = new y95();
        this.errorListenerExecutor = MoreExecutors.directExecutor();
        GlTextureInfo glTextureInfo = GlTextureInfo.UNSET;
        this.functionLutTexture = glTextureInfo;
        this.intermediateTexture = glTextureInfo;
        this.outputTexture = glTextureInfo;
        Size size = Size.ZERO;
        this.lastInputSize = size;
        this.intermediateSize = size;
        this.outputSize = size;
        this.lastConvolutionFunction = null;
        try {
            this.glProgram = new GlProgram(context, VERTEX_SHADER_PATH, FRAGMENT_SHADER_PATH);
        } catch (GlUtil.GlException | IOException e) {
            throw new VideoFrameProcessingException(e);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$new$0(VideoFrameProcessingException videoFrameProcessingException) {
    }

    public void onBlurRendered(GlTextureInfo glTextureInfo) {
    }
}
