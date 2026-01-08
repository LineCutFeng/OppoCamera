package com.oplus.tbluniformeditor.plugins.textureblend.engine;

import android.content.Context;
import android.opengl.GLES20;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.tbluniformeditor.common.gl.OpenGlUtil;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.textureblend.constvalue.TextureBlendDetails;

/* loaded from: classes3.dex */
public class TextureBlendEngine {
    private static final String TAG = e93.d("TextureBlendEngine");
    private final Context mContext;
    private final int[] mFrameBufferId = new int[1];
    private boolean mIsInitialized;
    private TextureBlendFilter mTextureBlendFilter;

    public TextureBlendEngine(Context context) {
        this.mContext = context;
    }

    private void init() {
        this.mTextureBlendFilter = new TextureBlendFilter(this.mContext);
        this.mIsInitialized = true;
    }

    public int doTextureBlend(TextureBlendDetails textureBlendDetails) {
        return this.mTextureBlendFilter.blendFrame(textureBlendDetails);
    }

    public void ifNeedInit() {
        if (!this.mIsInitialized) {
            init();
        }
    }

    public boolean initializeOnGL(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (iPluginArgumentsAccessor == null) {
            cj0.f(TAG, "[initializeOnGL] fail, accessor is null", null);
            return false;
        }
        this.mTextureBlendFilter.ifNeedInit();
        if (this.mTextureBlendFilter.isInitialized()) {
            return true;
        }
        cj0.f(TAG, "[initializeOnGL] fail, TextureBlendFilter isn't initialized", null);
        return false;
    }

    public boolean isInitialized() {
        return this.mIsInitialized;
    }

    public void loadFBO(int i, int i2, int i3) {
        int[] iArr = this.mFrameBufferId;
        if (iArr[0] != 0) {
            GLES20.glDeleteFramebuffers(1, iArr, 0);
        }
        GLES20.glGenFramebuffers(1, this.mFrameBufferId, 0);
        OpenGlUtil.i(i, this.mFrameBufferId[0], i2, i3);
        this.mTextureBlendFilter.setFrameBufferId(this.mFrameBufferId[0]);
    }

    public void release() {
        this.mIsInitialized = false;
    }

    public boolean releaseOnGL() {
        TextureBlendFilter textureBlendFilter = this.mTextureBlendFilter;
        if (textureBlendFilter != null) {
            textureBlendFilter.release();
            this.mTextureBlendFilter = null;
        }
        GLES20.glDeleteFramebuffers(1, this.mFrameBufferId, 0);
        return true;
    }
}
