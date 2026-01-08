package com.coui.appcompat.seekbar;

/* loaded from: classes5.dex */
public class DeformedValueBean {
    private float mDrawProgressScale;
    private float mHeightBottomDeformedDownValue;
    private float mHeightBottomDeformedUpValue;
    private float mHeightTopDeformedDownValue;
    private float mHeightTopDeformedUpValue;
    private int mProgress;
    private float mScale;
    private float mWidthDeformedValue;

    public DeformedValueBean(float f, float f2, float f3, float f4, float f5, int i) {
        this.mHeightBottomDeformedUpValue = f;
        this.mHeightTopDeformedUpValue = f2;
        this.mWidthDeformedValue = f3;
        this.mHeightBottomDeformedDownValue = f4;
        this.mHeightTopDeformedDownValue = f5;
        this.mProgress = i;
    }

    public float getDrawProgressScale() {
        return this.mDrawProgressScale;
    }

    public float getHeightBottomDeformedDownValue() {
        return this.mHeightBottomDeformedDownValue;
    }

    public float getHeightBottomDeformedUpValue() {
        return this.mHeightBottomDeformedUpValue;
    }

    public float getHeightTopDeformedDownValue() {
        return this.mHeightTopDeformedDownValue;
    }

    public float getHeightTopDeformedUpValue() {
        return this.mHeightTopDeformedUpValue;
    }

    public int getProgress() {
        return this.mProgress;
    }

    public float getScale() {
        return this.mScale;
    }

    public float getWidthDeformedValue() {
        return this.mWidthDeformedValue;
    }

    public void setDrawProgressScale(float f) {
        this.mDrawProgressScale = f;
    }

    public void setHeightBottomDeformedDownValue(float f) {
        this.mHeightBottomDeformedDownValue = f;
    }

    public void setHeightBottomDeformedUpValue(float f) {
        this.mHeightBottomDeformedUpValue = f;
    }

    public void setHeightTopDeformedDownValue(float f) {
        this.mHeightTopDeformedDownValue = f;
    }

    public void setHeightTopDeformedUpValue(float f) {
        this.mHeightTopDeformedUpValue = f;
    }

    public void setProgress(int i) {
        this.mProgress = i;
    }

    public void setScale(float f) {
        this.mScale = f;
    }

    public void setWidthDeformedValue(float f) {
        this.mWidthDeformedValue = f;
    }
}
