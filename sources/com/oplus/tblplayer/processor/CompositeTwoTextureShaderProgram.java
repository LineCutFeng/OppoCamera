package com.oplus.tblplayer.processor;

import android.annotation.SuppressLint;
import android.content.Context;
import android.opengl.GLES20;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import com.arcsoft.livebroadcast.ArcSpotlightOffscreen;
import com.google.common.net.HttpHeaders;
import com.oplus.tbl.exoplayer2.GlTextureInfo;
import com.oplus.tbl.exoplayer2.VideoFrameProcessingException;
import com.oplus.tbl.exoplayer2.effect.BaseGlShaderProgram;
import com.oplus.tbl.exoplayer2.util.Assertions;
import com.oplus.tbl.exoplayer2.util.GlProgram;
import com.oplus.tbl.exoplayer2.util.GlUtil;
import com.oplus.tbl.exoplayer2.util.Log;
import com.oplus.tbl.exoplayer2.util.Size;
import java.io.IOException;

/* loaded from: classes8.dex */
public class CompositeTwoTextureShaderProgram extends BaseGlShaderProgram {
    private static final String FRAGMENT_SHADER_PATH = "shaders/fragment_shader_composite_two_tex_alpha_scale_es2.glsl";
    private static final String TAG = "CompositeTwoTextureShaderProgram";
    private static final String VERTEX_SHADER_PATH = "shaders/vertex_shader_composite_two_tex_es2.glsl";
    private float alphaScale;
    private final GlProgram glProgram;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CompositeTwoTextureShaderProgram(Context context, boolean z, @FloatRange(from = 0.0d) float f) {
        super(z, 1);
        boolean z2 = true;
        z2 = 0.0f > f ? false : z2;
        Assertions.checkArgument(z2, "Invalid input alpha-scale value: " + f);
        try {
            GlProgram glProgram = new GlProgram(context, VERTEX_SHADER_PATH, FRAGMENT_SHADER_PATH);
            this.glProgram = glProgram;
            glProgram.setBufferAttribute("aFramePosition", GlUtil.getNormalizedCoordinateBounds(), 4);
            this.alphaScale = f;
        } catch (GlUtil.GlException | IOException e) {
            throw new VideoFrameProcessingException(e);
        }
    }

    private void blendOntoOutputTexture(int i, float f) {
        this.glProgram.setSamplerTexIdUniform("uTexSampler", i, 0);
        this.glProgram.setFloatUniform("uAlphaScale", f);
        this.glProgram.bindAttributesAndUniforms();
        GLES20.glDrawArrays(5, 0, 4);
        GlUtil.checkGlError();
    }

    private void changeOverlayTextureAlpha(@FloatRange(from = 0.0d) float f) {
        boolean z;
        if (0.0f <= f) {
            z = true;
        } else {
            z = false;
        }
        Assertions.checkArgument(z, "Invalid input alpha-scale value: " + f);
        this.alphaScale = f;
    }

    @Override // com.oplus.tbl.exoplayer2.effect.BaseGlShaderProgram
    @NonNull
    public Size configure(int i, int i2) {
        return new Size(i, i2);
    }

    @Override // com.oplus.tbl.exoplayer2.effect.BaseGlShaderProgram
    public void drawFrame(int i, long j) {
        throw new VideoFrameProcessingException(new UnsupportedOperationException());
    }

    @Override // com.oplus.tbl.exoplayer2.effect.BaseGlShaderProgram, com.oplus.tbl.exoplayer2.effect.GlShaderProgram
    @SuppressLint({HttpHeaders.RANGE})
    public void release() {
        super.release();
        try {
            GlProgram glProgram = this.glProgram;
            if (glProgram != null) {
                glProgram.delete();
            }
        } catch (GlUtil.GlException e) {
            Log.e(TAG, "Error releasing GL Program", e);
        }
    }

    public void drawFrame(@NonNull InputFrameInfoPair inputFrameInfoPair, GlTextureInfo glTextureInfo) {
        InputFrameInfo inputFrameInfo = inputFrameInfoPair.videoInput;
        InputFrameInfo inputFrameInfo2 = inputFrameInfoPair.alphaOverlayInput;
        GlUtil.focusFramebufferUsingCurrentContext(glTextureInfo.fboId, glTextureInfo.width, glTextureInfo.height);
        GlUtil.clearFocusedBuffers();
        ((GlProgram) Assertions.checkNotNull(this.glProgram)).use();
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(ArcSpotlightOffscreen.ASVL_PAF_RGB32_B8G8R8A8, 771, 1, 771);
        GlUtil.checkGlError();
        blendOntoOutputTexture(inputFrameInfo.textureInfo.texId, 1.0f);
        blendOntoOutputTexture(inputFrameInfo2.textureInfo.texId, this.alphaScale);
        GLES20.glDisable(3042);
        GlUtil.checkGlError();
    }
}
