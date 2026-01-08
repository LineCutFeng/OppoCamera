package com.oplus.tbluniformeditor.plugins.watermark.data;

import android.content.res.Resources;
import androidx.annotation.NonNull;
import com.oplus.tbluniformeditor.plugins.watermark.R;

/* loaded from: classes4.dex */
public class StreetParameters {
    private float mCircleRadius;
    private float mCircleStrokeWidth;
    private float mFilterDeviceTextSize;
    private float mFirstCircleY;
    private float mFirstLineY;
    private float mLogoFilterGapX;
    private float mPaddingLeft;
    private float mPaddingRight;
    @NonNull
    private Resources mResources;
    private float mScale;
    private float mSecondCircleY;
    private float mSecondLineY;
    private float mShotTextSize;

    public StreetParameters(float f, @NonNull Resources resources) {
        this.mScale = f;
        this.mResources = resources;
        this.mFilterDeviceTextSize = ((float) resources.getDimensionPixelSize(R.dimen.graphiceditorability_street_filter_device_text_size)) * this.mScale;
        this.mShotTextSize = ((float) this.mResources.getDimensionPixelSize(R.dimen.graphiceditorability_street_shooting_text_size)) * this.mScale;
        this.mPaddingLeft = ((float) this.mResources.getDimensionPixelSize(R.dimen.graphiceditorability_street_padding_left)) * this.mScale;
        this.mPaddingRight = ((float) this.mResources.getDimensionPixelSize(R.dimen.graphiceditorability_street_padding_right)) * this.mScale;
        this.mFirstLineY = ((float) this.mResources.getDimensionPixelSize(R.dimen.graphiceditorability_street_first_line_y)) * this.mScale;
        this.mSecondLineY = ((float) this.mResources.getDimensionPixelSize(R.dimen.graphiceditorability_street_second_line_y)) * this.mScale;
        this.mLogoFilterGapX = ((float) this.mResources.getDimensionPixelSize(R.dimen.graphiceditorability_street_logo_filter_gap_x)) * this.mScale;
        this.mCircleRadius = ((float) this.mResources.getDimensionPixelSize(R.dimen.graphiceditorability_street_circle_radius)) * this.mScale;
        this.mCircleStrokeWidth = ((float) this.mResources.getDimensionPixelSize(R.dimen.graphiceditorability_street_circle_stroke_width)) * this.mScale;
        this.mFirstCircleY = ((float) this.mResources.getDimensionPixelSize(R.dimen.graphiceditorability_street_first_circle_y)) * this.mScale;
        this.mSecondCircleY = ((float) this.mResources.getDimensionPixelSize(R.dimen.graphiceditorability_street_second_circle_y)) * this.mScale;
    }

    public StreetParameters copy(float f, @NonNull Resources resources) {
        return new StreetParameters(f, resources);
    }

    public float getCircleRadius() {
        return this.mCircleRadius;
    }

    public float getCircleStrokeWidth() {
        return this.mCircleStrokeWidth;
    }

    public float getFilterDeviceTextSize() {
        return this.mFilterDeviceTextSize;
    }

    public float getFirstCircleY() {
        return this.mFirstCircleY;
    }

    public float getFirstLineY() {
        return this.mFirstLineY;
    }

    public float getLogoFilterGapX() {
        return this.mLogoFilterGapX;
    }

    public float getPaddingLeft() {
        return this.mPaddingLeft;
    }

    public float getPaddingRight() {
        return this.mPaddingRight;
    }

    @NonNull
    public Resources getResources() {
        return this.mResources;
    }

    public float getScale() {
        return this.mScale;
    }

    public float getSecondCircleY() {
        return this.mSecondCircleY;
    }

    public float getSecondLineY() {
        return this.mSecondLineY;
    }

    public float getShotTextSize() {
        return this.mShotTextSize;
    }

    public void setCircleRadius(float f) {
        this.mCircleRadius = f;
    }

    public void setCircleStrokeWidth(float f) {
        this.mCircleStrokeWidth = f;
    }

    public void setFilterDeviceTextSize(float f) {
        this.mFilterDeviceTextSize = f;
    }

    public void setFirstCircleY(float f) {
        this.mFirstCircleY = f;
    }

    public void setFirstLineY(float f) {
        this.mFirstLineY = f;
    }

    public void setLogoFilterGapX(float f) {
        this.mLogoFilterGapX = f;
    }

    public void setPaddingLeft(float f) {
        this.mPaddingLeft = f;
    }

    public void setPaddingRight(float f) {
        this.mPaddingRight = f;
    }

    public void setResources(@NonNull Resources resources) {
        this.mResources = resources;
    }

    public void setScale(float f) {
        this.mScale = f;
    }

    public void setSecondCircleY(float f) {
        this.mSecondCircleY = f;
    }

    public void setSecondLineY(float f) {
        this.mSecondLineY = f;
    }

    public void setShotTextSize(float f) {
        this.mShotTextSize = f;
    }

    @NonNull
    public String toString() {
        return "StreetParameters(scale=" + this.mScale + ", resources=" + this.mResources + ")";
    }
}
