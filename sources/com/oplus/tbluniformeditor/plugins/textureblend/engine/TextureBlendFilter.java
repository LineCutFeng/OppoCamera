package com.oplus.tbluniformeditor.plugins.textureblend.engine;

import android.content.Context;
import android.opengl.GLES20;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.jxc;
import com.oplus.tbluniformeditor.common.gl.OpenGlUtil;
import com.oplus.tbluniformeditor.plugins.textureblend.R;
import com.oplus.tbluniformeditor.plugins.textureblend.constvalue.TextureBlendDetails;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* loaded from: classes3.dex */
public class TextureBlendFilter {
    private final Context mContext;
    private int mFboProgramId;
    private int mFrameBufferId;
    private boolean mIsInitialized = false;
    private int mIsPreMultiplyLoc;
    private int mIsSingleChannelLoc;
    private int mMixRatioLoc;
    private int mOverlayTextureLoc;
    private int mPositionLoc;
    private int mSourceTextureLoc;
    private int mTexCoordLoc;
    private static final String TAG = e93.d("TextureBlendFilter");
    private static final float[] VERTEX_DATA = {-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f};
    private static final float[] FBO_TEXTURE_DATA = {0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f};

    public TextureBlendFilter(Context context) {
        this.mContext = context;
    }

    private void initialize() {
        Context context = this.mContext;
        int i = R.raw.ver_shader;
        int i2 = R.raw.fbo_frag_shader;
        String str = OpenGlUtil.f16200a;
        this.mFboProgramId = OpenGlUtil.j(OpenGlUtil.l(i, context.getResources()), OpenGlUtil.l(i2, context.getResources()));
        OpenGlUtil.b();
        int i3 = this.mFboProgramId;
        if (i3 == 0) {
            cj0.f(TAG, "[initialize] fail: program id is zero", null);
            return;
        }
        this.mPositionLoc = GLES20.glGetAttribLocation(i3, "a_Position");
        OpenGlUtil.b();
        if (this.mPositionLoc == -1) {
            cj0.f(TAG, "[initialize] fail: cannot get aPositionLoc", null);
            return;
        }
        this.mTexCoordLoc = GLES20.glGetAttribLocation(this.mFboProgramId, "a_TexCoord");
        OpenGlUtil.b();
        if (this.mTexCoordLoc == -1) {
            cj0.f(TAG, "[initialize] fail: cannot get a_TexCoord", null);
            return;
        }
        this.mSourceTextureLoc = GLES20.glGetUniformLocation(this.mFboProgramId, "s_srcTexture");
        OpenGlUtil.b();
        if (this.mSourceTextureLoc == -1) {
            cj0.f(TAG, "[initialize] fail: cannot get sSourceTextureLoc", null);
            return;
        }
        this.mOverlayTextureLoc = GLES20.glGetUniformLocation(this.mFboProgramId, "s_ovlTexture");
        OpenGlUtil.b();
        if (this.mOverlayTextureLoc == -1) {
            cj0.f(TAG, "[initialize] fail: cannot get sOverlayTextureLoc", null);
            return;
        }
        this.mIsPreMultiplyLoc = GLES20.glGetUniformLocation(this.mFboProgramId, "is_preMultiply");
        OpenGlUtil.b();
        if (this.mIsPreMultiplyLoc == -1) {
            cj0.f(TAG, "[initialize] fail: cannot get isPreMultiplyLoc", null);
            return;
        }
        this.mMixRatioLoc = GLES20.glGetUniformLocation(this.mFboProgramId, "u_mixRatio");
        OpenGlUtil.b();
        if (this.mMixRatioLoc == -1) {
            cj0.f(TAG, "[initialize] fail: cannot get mMixRatioLoc", null);
            return;
        }
        this.mIsSingleChannelLoc = GLES20.glGetUniformLocation(this.mFboProgramId, "u_isSourceSingleChannel");
        OpenGlUtil.b();
        if (this.mIsSingleChannelLoc == -1) {
            cj0.f(TAG, "[initialize] fail: cannot get mIsSingleChannelLoc", null);
            return;
        }
        this.mIsInitialized = true;
        cj0.c(TAG, "[initialize] success");
    }

    public int blendFrame(TextureBlendDetails textureBlendDetails) {
        if (textureBlendDetails.getSourceTex() == 0 || textureBlendDetails.getOverlayTex() == 0) {
            cj0.f(TAG, "[blendFrame] fail: textureId is invalid", null);
            return 1;
        } else if (!this.mIsInitialized) {
            cj0.f(TAG, "[blendFrame] fail: please initialize drawer firstly", null);
            return 1;
        } else {
            GLES20.glDisable(2929);
            GLES20.glDisable(2884);
            GLES20.glDisable(3089);
            GLES20.glDisable(3042);
            FloatBuffer g = jxc.g(VERTEX_DATA);
            FloatBuffer g2 = jxc.g(FBO_TEXTURE_DATA);
            GLES20.glEnableVertexAttribArray(this.mPositionLoc);
            GLES20.glEnableVertexAttribArray(this.mTexCoordLoc);
            GLES20.glVertexAttribPointer(this.mPositionLoc, 2, 5126, false, 0, (Buffer) g);
            GLES20.glVertexAttribPointer(this.mTexCoordLoc, 2, 5126, false, 0, (Buffer) g2);
            GLES20.glUseProgram(this.mFboProgramId);
            GLES20.glBindFramebuffer(36160, this.mFrameBufferId);
            GLES20.glViewport(0, 0, textureBlendDetails.getTextureW(), textureBlendDetails.getTextureH());
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, textureBlendDetails.getSourceTex());
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, textureBlendDetails.getOverlayTex());
            GLES20.glUniform1i(this.mSourceTextureLoc, 0);
            GLES20.glUniform1i(this.mOverlayTextureLoc, 1);
            if (textureBlendDetails.isPreMultiply()) {
                GLES20.glUniform1i(this.mIsPreMultiplyLoc, 1);
            } else {
                GLES20.glUniform1i(this.mIsPreMultiplyLoc, 0);
            }
            GLES20.glUniform1f(this.mMixRatioLoc, textureBlendDetails.getMixRatio());
            GLES20.glUniform1i(this.mIsSingleChannelLoc, textureBlendDetails.isSourceSingleChannel() ? 1 : 0);
            GLES20.glDrawArrays(5, 0, 4);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, 0);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, 0);
            GLES20.glBindFramebuffer(36160, 0);
            GLES20.glDisableVertexAttribArray(this.mPositionLoc);
            GLES20.glDisableVertexAttribArray(this.mTexCoordLoc);
            return 0;
        }
    }

    public void ifNeedInit() {
        if (!this.mIsInitialized) {
            initialize();
        }
    }

    public boolean isInitialized() {
        return this.mIsInitialized;
    }

    public void release() {
        this.mIsInitialized = false;
        GLES20.glDeleteProgram(this.mFboProgramId);
    }

    public void setFrameBufferId(int i) {
        this.mFrameBufferId = i;
    }
}
