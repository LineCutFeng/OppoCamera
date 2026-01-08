package com.oplus.faceapi;

import com.oplus.facedetectionapi.model.CvPixelFormat;
import com.oplus.facedetectionapi.model.FaceInfo;
import com.oplus.facedetectionapi.model.FaceOrientation;

/* loaded from: classes5.dex */
public class FaceHacker extends FaceHandleBase {
    public FaceHacker(String str) {
        this.mCvFaceHandle = FaceLibrary.cvFaceCreateHackness(str);
    }

    public float hacker(byte[] bArr, CvPixelFormat cvPixelFormat, int i, int i2, int i3, FaceOrientation faceOrientation, FaceInfo faceInfo) {
        return FaceLibrary.cvFaceHackness(this.mCvFaceHandle, bArr, cvPixelFormat.getValue(), i, i2, i3, faceOrientation.getValue(), faceInfo, this.mResultCode);
    }

    @Override // com.oplus.faceapi.FaceHandleBase
    public void releaseHandle() {
        FaceLibrary.cvFaceDestroyHackness(this.mCvFaceHandle);
    }
}
