package com.cv.imageapi.model;

/* loaded from: classes5.dex */
public enum CvImageFormat {
    CV_PIX_FMT_RGBA8888(0),
    CV_PIX_FMT_GRAY8(1),
    CV_PIX_FMT_YUV420P(2),
    CV_PIX_FMT_NV12(3),
    CV_PIX_FMT_NV21(4),
    CV_PIX_FMT_BGRA8888(5),
    CV_PIX_FMT_BGR888(6);
    
    int value;

    CvImageFormat(int i) {
        this.value = i;
    }

    public int getImageFormatValue() {
        return this.value;
    }
}
