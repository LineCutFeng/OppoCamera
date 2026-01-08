package com.oplus.faceapi;

import com.oplus.faceapi.model.IFaceFeatureInfo;
import java.util.List;

/* loaded from: classes5.dex */
public class FaceCluster {
    private static String version = "1.8.3";
    private FaceClusterProxy mFaceClusterProxy;

    public FaceCluster(String str) {
        this.mFaceClusterProxy = null;
        this.mFaceClusterProxy = FaceClusterProxy.getInstance(str);
    }

    public static String getClusterVersion() {
        return version;
    }

    public int faceCluste(List<IFaceFeatureInfo> list, int[] iArr) {
        return this.mFaceClusterProxy.faceCluste(list, iArr);
    }

    public int faceClusteV2(List<IFaceFeatureInfo> list, int[] iArr, List<byte[]> list2, List<byte[]> list3) {
        return this.mFaceClusterProxy.faceCluste(list, iArr, list2, list3);
    }

    public int faceClusterEx(List<IFaceFeatureInfo> list, int[] iArr) {
        return this.mFaceClusterProxy.faceClusterEx(list, iArr);
    }

    public int getBestCover(int i) {
        return this.mFaceClusterProxy.getBestCover(i);
    }

    public void getClusterQualityScore(float[] fArr) {
        this.mFaceClusterProxy.getClusterQualityScore(fArr);
    }

    public int[] getNoneRepresentative(int i, int i2) {
        return this.mFaceClusterProxy.getNoneRepresentative(i, i2);
    }

    public boolean isInitialized() {
        FaceClusterProxy faceClusterProxy = this.mFaceClusterProxy;
        if (faceClusterProxy == null) {
            return false;
        }
        return faceClusterProxy.isHandleInitialized();
    }

    public void release() {
        this.mFaceClusterProxy.release();
        this.mFaceClusterProxy = null;
    }

    public void setClusterAffinityThreshold(float f) {
        this.mFaceClusterProxy.setClusterAffinityThreshold(f);
    }

    public void setClusterGoodPicThreshold(float f) {
        this.mFaceClusterProxy.setClusterGoodPicThreshold(f);
    }

    public void setClusterPasserByThreshold(int i) {
        this.mFaceClusterProxy.setClusterPasserByThreshold(i);
    }

    public void setClusterQualityThreshold(float f) {
        this.mFaceClusterProxy.setClusterQualityThreshold(f);
    }

    public void setCompareThreshold(float f) {
        this.mFaceClusterProxy.setCompareThreshold(f);
    }

    public void setFaceClusterParameter(int i, int i2, int i3) {
        this.mFaceClusterProxy.setFaceClusterParameter(i, i2, i3);
    }

    public void setSleepTime(int i) {
        this.mFaceClusterProxy.setSleepTime(i);
    }

    public void setVerifyInstance(FaceVerify faceVerify) {
        this.mFaceClusterProxy.setVerifyInstance(faceVerify);
    }

    public int faceCluste(byte[][] bArr, int[] iArr) {
        return this.mFaceClusterProxy.faceCluste(bArr, iArr);
    }

    public int[] getBestCover(int i, int i2) {
        return this.mFaceClusterProxy.getBestCover(i, i2);
    }
}
