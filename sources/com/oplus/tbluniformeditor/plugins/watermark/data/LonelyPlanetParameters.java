package com.oplus.tbluniformeditor.plugins.watermark.data;

import android.content.res.Resources;
import androidx.annotation.NonNull;
import com.oplus.tbluniformeditor.plugins.watermark.R;

/* loaded from: classes4.dex */
public class LonelyPlanetParameters {
    private float mDeviceTextMarginTop;
    private float mDeviceTextSize;
    private float mGapLineHeight;
    private float mGapLineMarginTop;
    private float mGapLineStrokeWidth;
    private float mLogoHeight;
    private float mLogoMarginTop;
    private int mLonelyPlanetDrawableId = R.drawable.ic_watermark_lonely_planet_logo;
    private float mPadding;
    @NonNull
    private Resources mResources;
    private float mScale;

    public LonelyPlanetParameters(float f, @NonNull Resources resources) {
        this.mScale = f;
        this.mResources = resources;
        this.mDeviceTextSize = ((float) resources.getDimensionPixelSize(R.dimen.graphiceditorability_lonely_planet_device_text_size)) * this.mScale;
        this.mDeviceTextMarginTop = ((float) this.mResources.getDimensionPixelSize(R.dimen.graphiceditorability_lonely_planet_device_text_margin_top)) * this.mScale;
        this.mLogoHeight = ((float) this.mResources.getDimensionPixelSize(R.dimen.graphiceditorability_lonely_planet_logo_height)) * this.mScale;
        this.mLogoMarginTop = ((float) this.mResources.getDimensionPixelSize(R.dimen.graphiceditorability_lonely_planet_logo_margin_top)) * this.mScale;
        this.mGapLineStrokeWidth = ((float) this.mResources.getDimensionPixelSize(R.dimen.graphiceditorability_lonely_planet_gap_line_stroke_width)) * this.mScale;
        this.mGapLineMarginTop = ((float) this.mResources.getDimensionPixelSize(R.dimen.graphiceditorability_lonely_planet_gap_line_margin_top)) * this.mScale;
        this.mGapLineHeight = ((float) this.mResources.getDimensionPixelSize(R.dimen.graphiceditorability_lonely_planet_gap_line_height)) * this.mScale;
        this.mPadding = ((float) this.mResources.getDimensionPixelSize(R.dimen.graphiceditorability_lonely_planet_padding)) * this.mScale;
    }

    public LonelyPlanetParameters copy(float f, @NonNull Resources resources) {
        return new LonelyPlanetParameters(f, resources);
    }

    public float getDeviceTextMarginTop() {
        return this.mDeviceTextMarginTop;
    }

    public float getDeviceTextSize() {
        return this.mDeviceTextSize;
    }

    public float getGapLineHeight() {
        return this.mGapLineHeight;
    }

    public float getGapLineMarginTop() {
        return this.mGapLineMarginTop;
    }

    public float getGapLineStrokeWidth() {
        return this.mGapLineStrokeWidth;
    }

    public float getLogoHeight() {
        return this.mLogoHeight;
    }

    public float getLogoMarginTop() {
        return this.mLogoMarginTop;
    }

    public int getLonelyPlanetDrawableId() {
        return this.mLonelyPlanetDrawableId;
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

    public void setDeviceTextMarginTop(float f) {
        this.mDeviceTextMarginTop = f;
    }

    public void setDeviceTextSize(float f) {
        this.mDeviceTextSize = f;
    }

    public void setGapLineHeight(float f) {
        this.mGapLineHeight = f;
    }

    public void setGapLineMarginTop(float f) {
        this.mGapLineMarginTop = f;
    }

    public void setGapLineStrokeWidth(float f) {
        this.mGapLineStrokeWidth = f;
    }

    public void setLogoHeight(float f) {
        this.mLogoHeight = f;
    }

    public void setLogoMarginTop(float f) {
        this.mLogoMarginTop = f;
    }

    public void setLonelyPlanetDrawableId(int i) {
        this.mLonelyPlanetDrawableId = i;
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

    @NonNull
    public String toString() {
        return "LonelyPlanetParameters(mScale=" + this.mScale + ", resources=" + this.mResources + ")";
    }
}
