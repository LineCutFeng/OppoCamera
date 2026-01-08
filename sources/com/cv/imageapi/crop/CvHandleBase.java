package com.cv.imageapi.crop;

import android.util.Log;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.v61;
import com.oplus.aiunit.vision.ynb;
import com.oplus.aiunit.vision.zm7;

/* loaded from: classes5.dex */
public abstract class CvHandleBase {
    private String TAG;
    protected long handle = -1;
    protected int[] ret = {-1};

    public CvHandleBase(String str) {
        this.TAG = str;
    }

    private void checkRet(String str) {
        if (this.ret[0] != 0) {
            ynb.a(zm7.b(str, " fail! Error code "), this.ret[0], this.TAG);
            return;
        }
        String str2 = this.TAG;
        Log.i(str2, str + " success!");
    }

    public void execute(byte[] bArr, int i, int i2, float f) {
        if (bArr == null || i <= 0 || i2 <= 0 || f <= 0.0f) {
            String str = this.TAG;
            StringBuilder a2 = bl2.a("Pixel is null or [", i, ", ", i2, "] with ratio ");
            a2.append(f);
            a2.append(" not valid!");
            Log.e(str, a2.toString());
        } else if (this.handle == -1) {
            Log.e(this.TAG, "Crop has not been init!");
        } else {
            this.ret[0] = executeFromNative(bArr, i, i2, f);
            checkRet("Execute single model");
        }
    }

    public abstract int executeFromNative(byte[] bArr, int i, int i2, float f);

    public long getHandle() {
        return this.handle;
    }

    public int init(String str) {
        if (str == null) {
            Log.e(this.TAG, "Model path is null!");
            return -1;
        }
        if (this.handle > 0) {
            Log.w(this.TAG, "handle has been init!");
            release();
        }
        this.handle = initFromNative(str);
        v61.c(new StringBuilder("handle is : "), this.handle, this.TAG);
        if (this.handle < 1) {
            String str2 = this.TAG;
            Log.e(str2, "handle is failed: " + this.handle);
            return -1;
        }
        checkRet("Init handle from ".concat(str));
        return 0;
    }

    public abstract long initFromNative(String str);

    public int release() {
        if (this.handle <= 0) {
            Log.w(this.TAG, "Handle has not been init!");
            return -1;
        }
        Log.i(this.TAG, "Release handle!");
        releaseFromNative();
        this.handle = -1;
        return 0;
    }

    public abstract int releaseFromNative();
}
