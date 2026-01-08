package com.oplus.tbluniformeditor.ipu.bean;

import android.graphics.ColorSpace;
import android.graphics.Rect;
import com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate;
import java.util.HashMap;

/* loaded from: classes12.dex */
public class IpuSourceInfo {
    private int mTextureWidth = 0;
    private int mTextureHeight = 0;
    private ColorSpace mTextureColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
    private int mTextureFormat = 5;
    private String mHdrScheme = IPluginMetaDelegate.HdrScheme.SCHEME_HDR_NONE;
    private String mHdrEditScheme = "none";
    private int mInputTextureId = -1;
    private int mOutputTextureId = -1;
    private int mInGainTexId = -1;
    private int mOutGainTexId = -1;
    private int mInGainWidth = 0;
    private int mInGainHeight = 0;
    private int mIntensity = 0;
    private String mFilterType = null;
    private int mSoftLightType = -1;
    private Float mColorTemperature = null;
    private Float mLuxIndex = null;
    private Float mFilterSaturation = null;
    private Rect[] mFaceList = null;
    private HashMap<String, Object> hdrInfoMap = null;

    public Float getColorTemperature() {
        return this.mColorTemperature;
    }

    public Rect[] getFaceList() {
        return this.mFaceList;
    }

    public Float getFilterSaturation() {
        return this.mFilterSaturation;
    }

    public String getFilterType() {
        return this.mFilterType;
    }

    public String getHdrEditScheme() {
        return this.mHdrEditScheme;
    }

    public HashMap<String, Object> getHdrInfoMap() {
        return this.hdrInfoMap;
    }

    public String getHdrScheme() {
        return this.mHdrScheme;
    }

    public int getInGainHeight() {
        return this.mInGainHeight;
    }

    public int getInGainTexId() {
        return this.mInGainTexId;
    }

    public int getInGainWidth() {
        return this.mInGainWidth;
    }

    public int getInputTextureId() {
        return this.mInputTextureId;
    }

    public int getIntensity() {
        return this.mIntensity;
    }

    public Float getLuxIndex() {
        return this.mLuxIndex;
    }

    public int getOutGainTexId() {
        return this.mOutGainTexId;
    }

    public int getOutputTextureId() {
        return this.mOutputTextureId;
    }

    public int getSoftLightType() {
        return this.mSoftLightType;
    }

    public ColorSpace getTextureColorSpace() {
        return this.mTextureColorSpace;
    }

    public int getTextureFormat() {
        return this.mTextureFormat;
    }

    public int getTextureHeight() {
        return this.mTextureHeight;
    }

    public int getTextureWidth() {
        return this.mTextureWidth;
    }

    public void setColorTemperature(Float f) {
        this.mColorTemperature = f;
    }

    public void setFaceList(Rect[] rectArr) {
        this.mFaceList = rectArr;
    }

    public void setFilterSaturation(Float f) {
        this.mFilterSaturation = f;
    }

    public void setFilterType(String str) {
        this.mFilterType = str;
    }

    public void setHdrEditScheme(String str) {
        this.mHdrEditScheme = str;
    }

    public void setHdrInfoMap(HashMap<String, Object> hashMap) {
        this.hdrInfoMap = hashMap;
    }

    public void setHdrScheme(String str) {
        this.mHdrScheme = str;
    }

    public void setInGainHeight(int i) {
        this.mInGainHeight = i;
    }

    public void setInGainTexId(int i) {
        this.mInGainTexId = i;
    }

    public void setInGainWidth(int i) {
        this.mInGainWidth = i;
    }

    public void setInputTextureId(int i) {
        this.mInputTextureId = i;
    }

    public void setIntensity(int i) {
        this.mIntensity = i;
    }

    public void setLuxIndex(Float f) {
        this.mLuxIndex = f;
    }

    public void setOutGainTexId(int i) {
        this.mOutGainTexId = i;
    }

    public void setOutputTextureId(int i) {
        this.mOutputTextureId = i;
    }

    public void setSoftLightType(int i) {
        this.mSoftLightType = i;
    }

    public void setTextureColorSpace(ColorSpace colorSpace) {
        this.mTextureColorSpace = colorSpace;
    }

    public void setTextureFormat(int i) {
        this.mTextureFormat = i;
    }

    public void setTextureHeight(int i) {
        this.mTextureHeight = i;
    }

    public void setTextureWidth(int i) {
        this.mTextureWidth = i;
    }

    public String toString() {
        return "IpuSourceInfo{mTextureWidth=" + this.mTextureWidth + ", mTextureHeight=" + this.mTextureHeight + ", mInputTextureId=" + this.mInputTextureId + ", mTextureColorSpace=" + this.mTextureColorSpace + ", mTextureFormat=" + this.mTextureFormat + ", mHdrScheme=" + this.mHdrScheme + ", mHdrEditScheme=" + this.mHdrEditScheme + ", mOutputTextureId=" + this.mOutputTextureId + ", mInGainTexId=" + this.mInGainTexId + ", mOutGainTexId=" + this.mOutGainTexId + ", mInGainWidth=" + this.mInGainWidth + ", mInGainHeight=" + this.mInGainHeight + ", mIntensity=" + this.mIntensity + ", mFilterType='" + this.mFilterType + "', mSoftLightType=" + this.mSoftLightType + ", hdrInfoMap=" + this.hdrInfoMap + ", mColorTemperature=" + this.mColorTemperature + ", mLuxIndex=" + this.mLuxIndex + ", mFilterSaturation=" + this.mFilterSaturation + ", mFaceList=" + this.mFaceList + '}';
    }
}
