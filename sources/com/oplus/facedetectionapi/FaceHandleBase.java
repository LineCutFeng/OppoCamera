package com.oplus.facedetectionapi;

import android.util.Log;
import com.oplus.aiunit.vision.be8;
import com.oplus.facedetectionapi.model.ResultCode;

/* loaded from: classes5.dex */
public abstract class FaceHandleBase {
    protected byte[] mBuffer;
    protected long mCvFaceHandle;
    protected int[] mResultCode = new int[1];

    public void checkResultCode(int i) {
        if (i != ResultCode.OK.getValue()) {
            StringBuilder a2 = be8.a("Calling native method failed! ResultCode : ", i, " Reason : ");
            a2.append(ResultCode.getDescription(i));
            Log.e("FaceHandleBase", a2.toString());
        }
    }

    public byte[] createBufferIfNeed(int i, int i2) {
        int i3 = i * i2 * 3;
        byte[] bArr = this.mBuffer;
        if (bArr != null && bArr.length == i3) {
            return bArr;
        }
        byte[] bArr2 = new byte[i3];
        this.mBuffer = bArr2;
        return bArr2;
    }

    public void finalize() {
        release();
    }

    public boolean isHandleInitialized() {
        if (this.mCvFaceHandle != 0) {
            return true;
        }
        return false;
    }

    public void release() {
        if (this.mCvFaceHandle != 0) {
            this.mBuffer = null;
            releaseHandle();
            this.mCvFaceHandle = 0;
        }
    }

    public abstract void releaseHandle();

    public void checkResultCode() {
        checkResultCode(this.mResultCode[0]);
    }
}
