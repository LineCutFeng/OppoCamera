package com.cv.imageapi.model;

import java.util.List;

/* loaded from: classes5.dex */
public class CvFeatureInfo {
    public int configType;
    public int featureLength;
    public List<float[]> featureList;
    public List<String> tagList;

    public CvFeatureInfo(List<String> list, List<float[]> list2, int i, int i2) {
        this.tagList = list;
        this.featureList = list2;
        this.featureLength = i;
        this.configType = i2;
    }
}
