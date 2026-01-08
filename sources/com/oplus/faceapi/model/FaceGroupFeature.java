package com.oplus.faceapi.model;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class FaceGroupFeature {
    private String coverPath;
    private int groupId;
    private List<FaceFeature> coverFeatures = new ArrayList();
    private List<FaceFeature> features = new ArrayList();

    public List<FaceFeature> getCoverFeatures() {
        return this.coverFeatures;
    }

    public String getCoverPath() {
        return this.coverPath;
    }

    public List<FaceFeature> getFeatures() {
        return this.features;
    }

    public int getGroupId() {
        return this.groupId;
    }

    public void setCoverFeatures(List<FaceFeature> list) {
        this.coverFeatures = list;
    }

    public void setCoverPath(String str) {
        this.coverPath = str;
    }

    public void setFeatures(List<FaceFeature> list) {
        this.features = list;
    }

    public void setGroupId(int i) {
        this.groupId = i;
    }
}
