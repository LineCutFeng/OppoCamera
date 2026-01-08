package com.oplus.gallery.framework.abilities.scan.memories;

import co.polarr.processing.entities.ResultItem;

/* loaded from: classes9.dex */
public class FeatureResult {
    public static final String KEY_CLARITY = "metric_clarity";
    public static final String KEY_COLORFULNESS = "metric_colorfulness";
    public static final String KEY_EMOTION = "metric_emotion";
    public static final String KEY_EXPOSURE = "metric_exposure";
    public static final String KEY_RATING_ALL = "rating_all";
    private float mClarity;
    private float mColorfulness;
    private float mEmotion;
    private float mExposure;
    private String mFilePath;
    private boolean mInVideo;
    private float mRatingAll;
    private int mTagId;

    public FeatureResult(ResultItem resultItem) {
        this.mFilePath = resultItem.filePath;
        if (resultItem.features.get(KEY_EXPOSURE) != null) {
            this.mExposure = ((Float) resultItem.features.get(KEY_EXPOSURE)).floatValue();
        }
        if (resultItem.features.get(KEY_EMOTION) != null) {
            this.mEmotion = ((Float) resultItem.features.get(KEY_EMOTION)).floatValue();
        }
        if (resultItem.features.get(KEY_CLARITY) != null) {
            this.mClarity = ((Float) resultItem.features.get(KEY_CLARITY)).floatValue();
        }
        if (resultItem.features.get(KEY_COLORFULNESS) != null) {
            this.mColorfulness = ((Float) resultItem.features.get(KEY_COLORFULNESS)).floatValue();
        }
        if (resultItem.features.get(KEY_RATING_ALL) != null) {
            this.mRatingAll = ((Float) resultItem.features.get(KEY_RATING_ALL)).floatValue();
        }
    }

    public float getClarity() {
        return this.mClarity;
    }

    public float getColorfulness() {
        return this.mColorfulness;
    }

    public float getEmotion() {
        return this.mEmotion;
    }

    public float getExposure() {
        return this.mExposure;
    }

    public String getFilePath() {
        return this.mFilePath;
    }

    public float getRatingAll() {
        return this.mRatingAll;
    }

    public int getTagId() {
        return this.mTagId;
    }

    public boolean isInVideo() {
        return this.mInVideo;
    }

    public void setClarity(float f) {
        this.mClarity = f;
    }

    public void setColorfulness(float f) {
        this.mColorfulness = f;
    }

    public void setEmotion(float f) {
        this.mEmotion = f;
    }

    public void setExposure(float f) {
        this.mExposure = f;
    }

    public void setFilePath(String str) {
        this.mFilePath = str;
    }

    public void setInVideo(boolean z) {
        this.mInVideo = z;
    }

    public void setRatingAll(float f) {
        this.mRatingAll = f;
    }

    public void setTagId(int i) {
        this.mTagId = i;
    }

    public String toString() {
        return "file path=" + this.mFilePath + ", emotion=" + this.mEmotion + ", exposure=" + this.mExposure + ", clarity=" + this.mClarity + ", mColorfulness=" + this.mColorfulness + ", rating all=" + this.mRatingAll;
    }
}
