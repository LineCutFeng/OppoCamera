package com.oplus.facedetectionapi;

/* loaded from: classes5.dex */
public class LicenseHelper {
    public static int initLicense(byte[] bArr) {
        return FaceDetectionLibrary.initLiscence(bArr);
    }

    public static int initLicense(String str) {
        return FaceDetectionLibrary.initLiscenceStr(str);
    }
}
