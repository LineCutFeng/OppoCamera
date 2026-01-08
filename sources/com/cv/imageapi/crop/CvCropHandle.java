package com.cv.imageapi.crop;

/* loaded from: classes5.dex */
public class CvCropHandle extends CvHandleBase {
    public CvCropHandle() {
        super("CvCropHandle");
    }

    @Override // com.cv.imageapi.crop.CvHandleBase
    public int executeFromNative(byte[] bArr, int i, int i2, float f) {
        return 0;
    }

    @Override // com.cv.imageapi.crop.CvHandleBase
    public long initFromNative(String str) {
        return CvCropJNILib.initCropFromFile(str, this.ret);
    }

    @Override // com.cv.imageapi.crop.CvHandleBase
    public int releaseFromNative() {
        return CvCropJNILib.releaseCrop(this.handle);
    }
}
