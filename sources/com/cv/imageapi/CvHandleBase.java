package com.cv.imageapi;

import android.graphics.Bitmap;
import android.util.Log;
import com.cv.imageapi.model.ModelType;
import com.oplus.aiunit.vision.ynb;
import com.oplus.aiunit.vision.zm7;

/* loaded from: classes5.dex */
public abstract class CvHandleBase {
    protected String TAG;
    protected long mCvImageHandle = 0;
    protected int[] mResultCode = new int[1];
    protected ModelType modelType;

    public void checkResultCode(String str, int i) {
        if (i == 0) {
            String str2 = this.TAG;
            Log.i(str2, str + " success!");
            return;
        }
        ynb.a(zm7.b(str, " fail! Error code："), this.mResultCode[0], this.TAG);
    }

    public void finalize() {
        release();
    }

    public String getVersion() {
        return CvImageLibrary.getVersion();
    }

    public boolean preCheck(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            Log.e(this.TAG, "Bitmap is null or recycled!!!");
            return false;
        } else if (bitmap.getConfig() != Bitmap.Config.ARGB_8888) {
            Log.e(this.TAG, "Invalid bitmap color space!");
            return false;
        } else if (this.mCvImageHandle > 0) {
            return true;
        } else {
            Log.e(this.TAG, "Handle not init!");
            return false;
        }
    }

    public void release() {
        long j = this.mCvImageHandle;
        if (j > 0) {
            CvImageLibrary.releaseHandle(j, this.modelType.getValue(), this.mResultCode);
            checkResultCode("release", this.mResultCode[0]);
            this.mCvImageHandle = 0;
        }
    }

    public void setDebug() {
        CvImageLibrary.setDebug(true);
    }
}
