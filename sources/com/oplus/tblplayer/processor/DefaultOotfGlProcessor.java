package com.oplus.tblplayer.processor;

import android.content.Context;
import android.opengl.GLES20;
import android.util.Log;
import com.oplus.tbl.exoplayer2.ColorInfo;
import com.oplus.tbl.exoplayer2.VideoFrameProcessingException;
import com.oplus.tbl.exoplayer2.util.Assertions;
import com.oplus.tbl.exoplayer2.util.GlProgram;
import com.oplus.tbl.exoplayer2.util.GlUtil;
import com.oplus.tblplayer.processor.GlProcessorEffect;
import java.io.IOException;

/* loaded from: classes8.dex */
public class DefaultOotfGlProcessor implements GlProcessorEffect.Processor {
    private static final String FRAGMENT_SHADER_OOTF_ES3_PATH = "shaders/fragment_shader_transformation_ootf_es3.glsl";
    private static final String TAG = "DefaultOotfGlProcessor";
    private static final String VERTEX_SHADER_TRANSFORMATION_ES3_PATH = "shaders/vertex_shader_transformation_es3.glsl";
    private GlProgram glProgram;
    private int intermediateColorSpace = 10;
    private ColorInfo streamColorInfo;
    private boolean useHighPrecisionColorComponents;
    private ColorInfo workingColorInfo;

    @Override // com.oplus.tblplayer.processor.GlProcessorEffect.Processor
    public void configureWorkingColorInfo(ColorInfo colorInfo, ColorInfo colorInfo2) {
        this.streamColorInfo = (ColorInfo) Assertions.checkNotNull(colorInfo);
        this.workingColorInfo = (ColorInfo) Assertions.checkNotNull(colorInfo2);
        Log.d(TAG, "configureWorkingColorInfo: " + colorInfo.toLogString());
        Log.d(TAG, "configureWorkingColorInfo: " + colorInfo2.toLogString());
        boolean z = true;
        if (colorInfo2.colorTransfer != 1) {
            z = false;
        }
        Assertions.checkArgument(z);
        this.glProgram.setIntUniform("uInputColorSpace", colorInfo.colorSpace);
        this.glProgram.setIntUniform("uInputColorTransfer", colorInfo.colorTransfer);
        this.glProgram.setIntUniform("uIntermediateColorSpace", this.intermediateColorSpace);
        this.glProgram.setIntUniform("uOutputColorSpace", colorInfo2.colorSpace);
    }

    @Override // com.oplus.tblplayer.processor.GlProcessorEffect.Processor
    public void init(Context context, boolean z) {
        Assertions.checkArgument(z, "Only supports HDR texture processing");
        this.useHighPrecisionColorComponents = z;
        try {
            GlProgram glProgram = new GlProgram(context, VERTEX_SHADER_TRANSFORMATION_ES3_PATH, FRAGMENT_SHADER_OOTF_ES3_PATH);
            this.glProgram = glProgram;
            glProgram.setBufferAttribute("aFramePosition", GlUtil.getNormalizedCoordinateBounds(), 4);
            float[] create4x4IdentityMatrix = GlUtil.create4x4IdentityMatrix();
            this.glProgram.setFloatsUniform("uTransformationMatrix", create4x4IdentityMatrix);
            this.glProgram.setFloatsUniform("uTexTransformationMatrix", create4x4IdentityMatrix);
        } catch (GlUtil.GlException | IOException e) {
            throw new VideoFrameProcessingException(e);
        }
    }

    @Override // com.oplus.tblplayer.processor.GlProcessorEffect.Processor
    public boolean isColorComponentsSupported(boolean z) {
        Log.d(TAG, "isColorComponentsSupported: " + z);
        return z;
    }

    @Override // com.oplus.tblplayer.processor.GlProcessorEffect.Processor
    public void processTexture(GlProcessorEffect.GlFrameInfo glFrameInfo, GlProcessorEffect.GlFrameInfo glFrameInfo2, long j) {
        try {
            this.glProgram.use();
            this.glProgram.setSamplerTexIdUniform("uTexSampler", glFrameInfo.getTextureId(), 0);
            this.glProgram.bindAttributesAndUniforms();
            GLES20.glDrawArrays(5, 0, 4);
        } catch (GlUtil.GlException e) {
            throw new VideoFrameProcessingException(e, j);
        }
    }

    @Override // com.oplus.tblplayer.processor.GlProcessorEffect.Processor
    public void release() {
        try {
            this.glProgram.delete();
        } catch (GlUtil.GlException e) {
            throw new VideoFrameProcessingException(e);
        }
    }
}
