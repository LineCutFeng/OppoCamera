package com.oplus.facedetectionapi;

import android.graphics.Bitmap;
import com.oplus.facedetectionapi.model.FaceInfo;

/* loaded from: classes5.dex */
public class FaceDetectionLibrary {
    public static native float averageBrightness(Byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7);

    public static native void convertColorSpace(byte[] bArr, int i, int i2, int i3, byte[] bArr2, int i4);

    public static native void cropNv21Data(byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, byte[] bArr2);

    public static native long cvFaceCreateDetector(String str, int i);

    public static native long cvFaceCreateTracker(String str, String str2, int i);

    public static native void cvFaceDestroyDetector(long j);

    public static native void cvFaceDestroyTracker(long j);

    public static native FaceInfo[] cvFaceDetectBytes(long j, byte[] bArr, int i, int i2, int i3, int i4, int i5, int[] iArr);

    public static native FaceInfo[] cvFaceDetectInts(long j, int[] iArr, int i, int i2, int i3, int i4, int i5, int[] iArr2);

    public static native void cvFaceResetTracker(long j);

    public static native void cvFaceShowInsideModel();

    public static native FaceInfo[] cvFaceTrackBytes(long j, byte[] bArr, int i, int i2, int i3, int i4, int i5, int[] iArr);

    public static native FaceInfo[] cvFaceTrackInts(long j, int[] iArr, int i, int i2, int i3, int i4, int i5, int[] iArr2);

    public static native int cvFaceTrackSetAlignThreshold(long j, int i);

    public static native int cvFaceTrackSetDetectFaceCntLimit(long j, int i);

    public static native int cvFaceTrackSetDetectInterval(long j, int i);

    public static native void getBGRFromBitmap(Bitmap bitmap, byte[] bArr);

    public static native void getBGRFromBitmap565(Bitmap bitmap, byte[] bArr);

    public static native float getDetectThreshold(long j, int[] iArr);

    public static native int initLiscence(byte[] bArr);

    public static native int initLiscenceStr(String str);

    public static native void setDebug(boolean z);

    public static native void setDetectThreshold(long j, float f, int[] iArr);

    public static native int setenv(String str, String str2, boolean z);
}
