package com.oplus.tbluniformeditor.plugins.aibesttake.engine;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.tbluniformeditor.common.gl.OpenGlUtil;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import java.util.List;

/* loaded from: classes12.dex */
public class AIBestTakeEngine {
    private static final String TAG = e93.d("AIBestTakeEngine");
    private AIBestTakeFilter mBestTakeFilter;
    private final Context mContext;
    private final int[] mFrameBufferId = new int[1];
    private boolean mIsInitialized;

    public AIBestTakeEngine(Context context) {
        this.mContext = context;
    }

    private void init() {
        this.mBestTakeFilter = new AIBestTakeFilter(this.mContext);
        this.mIsInitialized = true;
    }

    public int doReplaceFace(int i, List<Pair<Bitmap, float[]>> list, int i2, int i3, int i4, int i5) {
        return this.mBestTakeFilter.blendFrame(i, list, i2, i3, i4, i5);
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
        this.mBestTakeFilter.ifNeedInit();
        if (this.mBestTakeFilter.isInitialized()) {
            return true;
        }
        cj0.f(TAG, "[initializeOnGL] fail, TextureBlendFilter isn't initialized", null);
        return false;
    }

    public boolean isInitialized() {
        return this.mIsInitialized;
    }

    public void loadFBO(int i, int i2, int i3) {
        String str = TAG;
        StringBuilder a2 = bl2.a("[loadFBO]  outTextureId: ", i, ", bgWidth: ", i2, ", bgHeight: ");
        a2.append(i3);
        cj0.c(str, a2.toString());
        GLES20.glGenFramebuffers(1, this.mFrameBufferId, 0);
        OpenGlUtil.i(i, this.mFrameBufferId[0], i2, i3);
        this.mBestTakeFilter.setFrameBufferId(this.mFrameBufferId[0]);
    }

    public void release() {
        this.mIsInitialized = false;
    }

    public boolean releaseOnGL() {
        AIBestTakeFilter aIBestTakeFilter = this.mBestTakeFilter;
        if (aIBestTakeFilter != null) {
            aIBestTakeFilter.release();
            this.mBestTakeFilter = null;
        }
        GLES20.glDeleteFramebuffers(1, this.mFrameBufferId, 0);
        return true;
    }
}
