package com.oplus.faceapi;

import com.oplus.faceapi.model.FaceAction;
import com.oplus.faceapi.model.FaceAttrInfo;
import com.oplus.facedetectionapi.model.FaceInfo;

/* loaded from: classes5.dex */
public class FaceLibrary {
    public static native float averageBrightness(Byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7);

    public static native FaceAction cvFaceActionDetect(FaceInfo faceInfo, int i);

    public static native FaceAttrInfo cvFaceAttributeBytes(long j, byte[] bArr, int i, int i2, int i3, int i4, FaceInfo faceInfo, int[] iArr);

    public static native FaceAttrInfo cvFaceAttributeInts(long j, int[] iArr, int i, int i2, int i3, int i4, FaceInfo faceInfo, int[] iArr2);

    public static native void cvFaceCluster(long j, byte[][] bArr, int[] iArr, int[] iArr2);

    public static native byte[][] cvFaceClusterV2(long j, byte[][] bArr, int[] iArr, byte[][] bArr2, int[] iArr2);

    public static native float cvFaceCompareFeature(long j, byte[] bArr, byte[] bArr2, int[] iArr);

    public static native long cvFaceCreateAttribute(String str, int i);

    public static native long cvFaceCreateCluster(String str);

    public static native long cvFaceCreateFigureSeg(String str, int i);

    public static native long cvFaceCreateHackness(String str);

    public static native long cvFaceCreateMatrixAttribute(String str, int i);

    public static native long cvFaceCreateTracker(String str, String str2, int i);

    public static native long cvFaceCreateVerify(String str);

    public static native long cvFaceDeserialize(byte[] bArr);

    public static native float[] cvFaceDeserializeFeature(byte[] bArr);

    public static native void cvFaceDestroyAttribute(long j);

    public static native void cvFaceDestroyCluster(long j);

    public static native void cvFaceDestroyFigureSeg(long j);

    public static native void cvFaceDestroyHackness(long j);

    public static native void cvFaceDestroyMatrixAttribute(long j);

    public static native void cvFaceDestroyTracker(long j);

    public static native void cvFaceDestroyVerify(long j);

    public static native FaceAttrInfo cvFaceExpressionPara(FaceInfo faceInfo);

    public static native int cvFaceFigureSeg(long j, byte[] bArr, int i, int i2, int i3, int i4, int i5, byte[] bArr2);

    public static native int cvFaceFigureSeg(long j, byte[] bArr, int i, int i2, int i3, int i4, int i5, byte[] bArr2, int i6, int i7, int i8);

    public static native int cvFaceFigureSegSetOuputLength(long j, int i, int i2, int i3, int[] iArr);

    public static native byte[] cvFaceGetFeatureBytes(long j, byte[] bArr, int i, int i2, int i3, int i4, FaceInfo faceInfo, int[] iArr);

    public static native byte[] cvFaceGetFeatureInts(long j, int[] iArr, int i, int i2, int i3, int i4, FaceInfo faceInfo, int[] iArr2);

    public static native int cvFaceGetVerifyLength(long j);

    public static native int cvFaceGetVerifyVersion(long j);

    public static native float cvFaceHackness(long j, byte[] bArr, int i, int i2, int i3, int i4, int i5, FaceInfo faceInfo, int[] iArr);

    public static native FaceAttrInfo cvFaceMatrixAttributeBytes(long j, byte[] bArr, int i, int i2, int i3, int i4, FaceInfo faceInfo, int[] iArr);

    public static native void cvFaceResetTracker(long j);

    public static native FaceInfo[] cvFaceTrackBytes(long j, byte[] bArr, int i, int i2, int i3, int i4, int i5, int[] iArr);

    public static native FaceInfo[] cvFaceTrackInts(long j, int[] iArr, int i, int i2, int i3, int i4, int i5, int[] iArr2);

    public static native int cvFaceTrackSetAlignThreshold(long j, int i);

    public static native int cvFaceTrackSetDetectFaceCntLimit(long j, int i);

    public static native int cvFaceTrackSetDetectInterval(long j, int i);

    public static native void getClusterQualityScore(long j, float[] fArr, int[] iArr);

    public static native void getNoneRepresentative(long j, int i, int i2, int[] iArr, int[] iArr2);

    public static native void getRepresentative(long j, int i, int i2, int[] iArr, int[] iArr2);

    public static native int initLiscence(byte[] bArr);

    public static native int initLiscenceStr(String str);

    public static native void setClusterAffinityThreshold(long j, float f, int[] iArr);

    public static native void setClusterDicisionThreshold(long j, float f, int[] iArr);

    public static native void setClusterGoodPicThreshold(long j, float f, int[] iArr);

    public static native void setClusterPasserByThreshold(long j, int i, int[] iArr);

    public static native void setClusterQualityThreshold(long j, float f, int[] iArr);

    public static native void setDebug(boolean z);

    public static native void setModulePath(int i, String[] strArr);

    public static native void setSleepTime(long j, int i);

    public static native int setenv(String str, String str2, boolean z);
}
