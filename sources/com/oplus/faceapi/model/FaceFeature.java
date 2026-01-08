package com.oplus.faceapi.model;

import android.net.Uri;
import com.oplus.aiunit.vision.mu7;
import com.oplus.facedetectionapi.model.FaceInfo;

/* loaded from: classes5.dex */
public class FaceFeature implements IFaceFeatureInfo {
    private int age;
    private long attributeCostTime;
    private long detectCostTime;
    private float faceBright;
    private int faceCount;
    private int faceCoverQuality;
    private int faceIndex;
    private FaceInfo faceInfo;
    private float faceQuality;
    private byte[] feature;
    private float featureScore;
    private int groupId;
    private ImageFeature imageFeature;
    private int sex;
    private long verifyCostTime;
    private int keyFrameIndex = -1;
    private long videoFramePosition = -1;
    private int videoFrameType = -1;
    private Uri uri = null;
    private String fd = "";

    public long getAttributeCostTime() {
        return this.attributeCostTime;
    }

    public long getDetectCostTime() {
        return this.detectCostTime;
    }

    public int getFaceAge() {
        return this.age;
    }

    public float getFaceBright() {
        return this.faceBright;
    }

    public int getFaceCount() {
        return this.faceCount;
    }

    public int getFaceCoverQuality() {
        return this.faceCoverQuality;
    }

    public int getFaceIndex() {
        return this.faceIndex;
    }

    public FaceInfo getFaceInfo() {
        return this.faceInfo;
    }

    public float getFaceQuality() {
        return this.faceQuality;
    }

    public int getFaceSex() {
        return this.sex;
    }

    public String getFd() {
        return this.fd;
    }

    @Override // com.oplus.faceapi.model.IFaceFeatureInfo
    public byte[] getFeature() {
        return this.feature;
    }

    public float getFeatureScore() {
        return this.featureScore;
    }

    @Override // com.oplus.faceapi.model.IFaceFeatureInfo
    public int getGroupId() {
        return this.groupId;
    }

    public ImageFeature getImageFeature() {
        return this.imageFeature;
    }

    public int getKeyFrameIndex() {
        return this.keyFrameIndex;
    }

    public float getQuality() {
        return this.faceQuality;
    }

    public Uri getUri() {
        return this.uri;
    }

    public long getVerifyCostTime() {
        return this.verifyCostTime;
    }

    public long getVideoFramePosition() {
        return this.videoFramePosition;
    }

    public int getVideoFrameType() {
        return this.videoFrameType;
    }

    public void setAttributeCostTime(long j) {
        this.attributeCostTime = j;
    }

    public void setDetectCostTime(long j) {
        this.detectCostTime = j;
    }

    public void setFaceAge(int i) {
        this.age = i;
    }

    public void setFaceBright(float f) {
        this.faceBright = f;
    }

    public void setFaceCount(int i) {
        this.faceCount = i;
    }

    public void setFaceCoverQuality(int i) {
        this.faceCoverQuality = i;
    }

    public void setFaceIndex(int i) {
        this.faceIndex = i;
    }

    public void setFaceInfo(FaceInfo faceInfo) {
        this.faceInfo = faceInfo;
    }

    public void setFaceQuality(float f) {
        this.faceQuality = f;
    }

    public void setFaceSex(int i) {
        this.sex = i;
    }

    public void setFd(String str) {
        this.fd = str;
    }

    public void setFeature(byte[] bArr) {
        this.feature = bArr;
    }

    @Override // com.oplus.faceapi.model.IFaceFeatureInfo
    public void setFeatureScore(float f) {
        this.featureScore = f;
    }

    @Override // com.oplus.faceapi.model.IFaceFeatureInfo
    public void setGroupId(int i) {
        this.groupId = i;
    }

    public void setImageFeature(ImageFeature imageFeature) {
        this.imageFeature = imageFeature;
    }

    public void setKeyFrameIndex(int i) {
        this.keyFrameIndex = i;
    }

    public void setUri(Uri uri) {
        this.uri = uri;
    }

    public void setVerifyCostTime(long j) {
        this.verifyCostTime = j;
    }

    public void setVideoFramePosition(long j) {
        this.videoFramePosition = j;
    }

    public void setVideoKeyFrameType(int i) {
        this.videoFrameType = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FaceFeature{imageFeature=");
        sb.append(this.imageFeature);
        sb.append(", groupId=");
        sb.append(this.groupId);
        sb.append(", faceInfo=");
        sb.append(this.faceInfo);
        sb.append(", faceCount=");
        sb.append(this.faceCount);
        sb.append(", faceIndex=");
        sb.append(this.faceIndex);
        sb.append(", faceBright=");
        sb.append(this.faceBright);
        sb.append(", faceQuality=");
        sb.append(this.faceQuality);
        sb.append(", featureScore=");
        sb.append(this.featureScore);
        sb.append(", faceCoverQuality=");
        sb.append(this.faceCoverQuality);
        sb.append(", detectCostTime=");
        sb.append(this.detectCostTime);
        sb.append(", attributeCostTime=");
        sb.append(this.attributeCostTime);
        sb.append(", verifyCostTime=");
        return mu7.a(sb, this.verifyCostTime, '}');
    }
}
