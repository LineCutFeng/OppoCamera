package com.oplus.faceapi;

/* loaded from: classes5.dex */
public class LicenseHelper {
    public static int initLicense(byte[] bArr) {
        return FaceLibrary.initLiscence(bArr);
    }

    public static int initLicense(String str) {
        return FaceLibrary.initLiscenceStr(str);
    }
}
