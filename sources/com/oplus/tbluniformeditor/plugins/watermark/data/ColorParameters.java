package com.oplus.tbluniformeditor.plugins.watermark.data;

import android.content.res.Resources;
import androidx.annotation.NonNull;
import com.oplus.tbluniformeditor.plugins.watermark.R;

/* loaded from: classes4.dex */
public class ColorParameters {
    private float mCardLineY;
    private float mCardStartY;
    private float mCircleRadius;
    private float mDeviceTextLineY;
    private float mDeviceTextSize;
    private float mDirectorFirstDividerHeight;
    private float mDirectorFirstDividerStrokeWidth;
    private float mDirectorFirstPadding;
    private float mDirectorSecondPadding;
    private float mDirectorSecondRadius;
    private float mDirectorShotTextSize;
    private float mDirectorTitleTextSize;
    private float mDistance;
    private float mHyperImageIconHeight;
    private float mHyperImageInterval;
    private float mHyperImagePaddingTop;
    private float mHyperImageShotTextSize;
    private float mPadding;
    @NonNull
    private Resources mResources;
    private float mScale;
    private float mShotTextLineY;
    private float mShotTextSize;

    public ColorParameters(float f, @NonNull Resources resources) {
        this.mScale = f;
        this.mResources = resources;
        this.mDeviceTextSize = ((float) resources.getDimensionPixelSize(R.dimen.graphiceditorability_color_device_text_size)) * this.mScale;
        this.mShotTextSize = ((float) this.mResources.getDimensionPixelSize(R.dimen.graphiceditorability_color_shot_text_size)) * this.mScale;
        this.mDirectorTitleTextSize = ((float) this.mResources.getDimensionPixelSize(R.dimen.graphiceditorability_color_director_title_text_size)) * this.mScale;
        this.mDirectorShotTextSize = ((float) this.mResources.getDimensionPixelSize(R.dimen.graphiceditorability_color_director_shot_text_size)) * this.mScale;
        this.mDeviceTextLineY = ((float) this.mResources.getDimensionPixelSize(R.dimen.graphiceditorability_color_device_text_offset_y)) * this.mScale;
        this.mShotTextLineY = ((float) this.mResources.getDimensionPixelSize(R.dimen.graphiceditorability_color_shot_text_offset_y)) * this.mScale;
        this.mDirectorFirstPadding = ((float) this.mResources.getDimensionPixelSize(R.dimen.graphiceditorability_color_director_first_divider_padding)) * this.mScale;
        this.mDirectorSecondPadding = ((float) this.mResources.getDimensionPixelSize(R.dimen.graphiceditorability_color_director_second_divider_padding)) * this.mScale;
        this.mDirectorSecondRadius = ((float) this.mResources.getDimensionPixelSize(R.dimen.graphiceditorability_color_director_second_divider_radius)) * this.mScale;
        this.mPadding = ((float) this.mResources.getDimensionPixelSize(R.dimen.graphiceditorability_color_padding)) * this.mScale;
        this.mDirectorFirstDividerStrokeWidth = ((float) this.mResources.getDimensionPixelSize(R.dimen.graphiceditorability_color_director_first_divider_stroke_width)) * this.mScale;
        this.mDirectorFirstDividerHeight = ((float) this.mResources.getDimensionPixelSize(R.dimen.graphiceditorability_color_director_first_divider_height)) * this.mScale;
        this.mCardLineY = ((float) this.mResources.getDimensionPixelSize(R.dimen.graphiceditorability_color_card_text_offset_y)) * this.mScale;
        this.mDistance = ((float) this.mResources.getDimensionPixelSize(R.dimen.graphiceditorability_color_card_distance)) * this.mScale;
        this.mCircleRadius = ((float) this.mResources.getDimensionPixelSize(R.dimen.graphiceditorability_color_card_circle_radius)) * this.mScale;
        this.mCardStartY = ((float) this.mResources.getDimensionPixelSize(R.dimen.graphiceditorability_color_card_start_offset_y)) * this.mScale;
        this.mHyperImageInterval = ((float) this.mResources.getDimensionPixelSize(R.dimen.graphiceditorability_color_hyper_image_interval)) * this.mScale;
        this.mHyperImageShotTextSize = ((float) this.mResources.getDimensionPixelSize(R.dimen.graphiceditorability_color_hyper_image_shot_text_size)) * this.mScale;
        this.mHyperImageIconHeight = ((float) this.mResources.getDimensionPixelSize(R.dimen.graphiceditorability_color_hyper_image_hight)) * this.mScale;
        this.mHyperImagePaddingTop = ((float) this.mResources.getDimensionPixelSize(R.dimen.graphiceditorability_color_hyper_image_logo_offset_y)) * this.mScale;
    }

    public ColorParameters copy(float f, @NonNull Resources resources) {
        return new ColorParameters(f, resources);
    }

    public float getCardLineY() {
        return this.mCardLineY;
    }

    public float getCardStartY() {
        return this.mCardStartY;
    }

    public float getCircleRadius() {
        return this.mCircleRadius;
    }

    public float getDeviceTextLineY() {
        return this.mDeviceTextLineY;
    }

    public float getDeviceTextSize() {
        return this.mDeviceTextSize;
    }

    public float getDirectorFirstDividerHeight() {
        return this.mDirectorFirstDividerHeight;
    }

    public float getDirectorFirstDividerStrokeWidth() {
        return this.mDirectorFirstDividerStrokeWidth;
    }

    public float getDirectorFirstPadding() {
        return this.mDirectorFirstPadding;
    }

    public float getDirectorSecondPadding() {
        return this.mDirectorSecondPadding;
    }

    public float getDirectorSecondRadius() {
        return this.mDirectorSecondRadius;
    }

    public float getDirectorShotTextSize() {
        return this.mDirectorShotTextSize;
    }

    public float getDirectorTitleTextSize() {
        return this.mDirectorTitleTextSize;
    }

    public float getDistance() {
        return this.mDistance;
    }

    public float getHyperImageIconHeight() {
        return this.mHyperImageIconHeight;
    }

    public float getHyperImageInterval() {
        return this.mHyperImageInterval;
    }

    public float getHyperImagePaddingTop() {
        return this.mHyperImagePaddingTop;
    }

    public float getHyperImageShotTextSize() {
        return this.mHyperImageShotTextSize;
    }

    public float getPadding() {
        return this.mPadding;
    }

    @NonNull
    public Resources getResources() {
        return this.mResources;
    }

    public float getScale() {
        return this.mScale;
    }

    public float getShotTextLineY() {
        return this.mShotTextLineY;
    }

    public float getShotTextSize() {
        return this.mShotTextSize;
    }

    public void setCardLineY(float f) {
        this.mCardLineY = f;
    }

    public void setCardStartY(float f) {
        this.mCardStartY = f;
    }

    public void setCircleRadius(float f) {
        this.mCircleRadius = f;
    }

    public void setDeviceTextLineY(float f) {
        this.mDeviceTextLineY = f;
    }

    public void setDeviceTextSize(float f) {
        this.mDeviceTextSize = f;
    }

    public void setDirectorFirstDividerHeight(float f) {
        this.mDirectorFirstDividerHeight = f;
    }

    public void setDirectorFirstDividerStrokeWidth(float f) {
        this.mDirectorFirstDividerStrokeWidth = f;
    }

    public void setDirectorFirstPadding(float f) {
        this.mDirectorFirstPadding = f;
    }

    public void setDirectorSecondPadding(float f) {
        this.mDirectorSecondPadding = f;
    }

    public void setDirectorSecondRadius(float f) {
        this.mDirectorSecondRadius = f;
    }

    public void setDirectorShotTextSize(float f) {
        this.mDirectorShotTextSize = f;
    }

    public void setDirectorTitleTextSize(float f) {
        this.mDirectorTitleTextSize = f;
    }

    public void setDistance(float f) {
        this.mDistance = f;
    }

    public void setHyperImageIconHeight(float f) {
        this.mHyperImageIconHeight = f;
    }

    public void setHyperImageInterval(float f) {
        this.mHyperImageInterval = f;
    }

    public void setHyperImagePaddingTop(float f) {
        this.mHyperImagePaddingTop = f;
    }

    public void setHyperImageShotTextSize(float f) {
        this.mHyperImageShotTextSize = f;
    }

    public void setPadding(float f) {
        this.mPadding = f;
    }

    public void setResources(@NonNull Resources resources) {
        this.mResources = resources;
    }

    public void setScale(float f) {
        this.mScale = f;
    }

    public void setShotTextLineY(float f) {
        this.mShotTextLineY = f;
    }

    public void setShotTextSize(float f) {
        this.mShotTextSize = f;
    }

    @NonNull
    public String toString() {
        return "ColorParameters(scale=" + this.mScale + ", resources=" + this.mResources + ")";
    }
}
