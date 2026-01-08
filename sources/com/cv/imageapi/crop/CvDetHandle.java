package com.cv.imageapi.crop;

/* loaded from: classes5.dex */
public class CvDetHandle extends CvHandleBase {
    public CvDetHandle() {
        super("CvDetHandle");
    }

    @Override // com.cv.imageapi.crop.CvHandleBase
    public int executeFromNative(byte[] bArr, int i, int i2, float f) {
        return CvCropJNILib.testDet(this.handle, bArr, i, i2, f);
    }

    @Override // com.cv.imageapi.crop.CvHandleBase
    public long initFromNative(String str) {
        return CvCropJNILib.initDetFromFile(str, this.ret);
    }

    @Override // com.cv.imageapi.crop.CvHandleBase
    public int releaseFromNative() {
        return CvCropJNILib.releaseDet(this.handle);
    }
}
