package com.cv.imageapi.model;

/* loaded from: classes5.dex */
public class ImageInfo {
    public float iqaScore;
    public CvClassifyLabel[] label;
    public int topLabel;

    public ImageInfo() {
        this.label = null;
        this.topLabel = 0;
        this.iqaScore = 0.0f;
    }

    public ImageInfo(CvClassifyLabel[] cvClassifyLabelArr, int i, float f) {
        this.label = cvClassifyLabelArr;
        this.topLabel = i;
        this.iqaScore = f;
    }
}
