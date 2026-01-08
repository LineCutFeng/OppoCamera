package com.oplus.tbluniformeditor.meicam.bean;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Rect;
import java.util.List;

/* loaded from: classes12.dex */
public class NveSourceInfo {
    private int mInTexId = -1;
    private int mOutTexId = -1;
    private int mInGainTexId = -1;
    private int mOutGainTexId = -1;
    private int mInSrcWidth = 0;
    private int mInSrcHeight = 0;
    private int mInGainWidth = 0;
    private int mInGainHeight = 0;
    private int mInRsWidth = 0;
    private int mInRsHeight = 0;
    private byte[] mInByteArray = null;
    private List<Rect> mFaceRectList = null;
    private List<List<PointF>> mLandmarkList = null;
    private Bitmap mBitmap = null;
    public int texFormat = 1;

    public Bitmap getBitmap() {
        return this.mBitmap;
    }

    public List<Rect> getFaceRectList() {
        return this.mFaceRectList;
    }

    public byte[] getInByteArray() {
        return this.mInByteArray;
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

    public int getInRsHeight() {
        return this.mInRsHeight;
    }

    public int getInRsWidth() {
        return this.mInRsWidth;
    }

    public int getInSrcHeight() {
        return this.mInSrcHeight;
    }

    public int getInSrcWidth() {
        return this.mInSrcWidth;
    }

    public int getInTexId() {
        return this.mInTexId;
    }

    public List<List<PointF>> getLandmarkList() {
        return this.mLandmarkList;
    }

    public int getOutGainTexId() {
        return this.mOutGainTexId;
    }

    public int getOutTexId() {
        return this.mOutTexId;
    }

    public void setBitmap(Bitmap bitmap) {
        this.mBitmap = bitmap;
    }

    public void setFaceRectList(List<Rect> list) {
        this.mFaceRectList = list;
    }

    public void setInByteArray(byte[] bArr) {
        this.mInByteArray = bArr;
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

    public void setInRsHeight(int i) {
        this.mInRsHeight = i;
    }

    public void setInRsWidth(int i) {
        this.mInRsWidth = i;
    }

    public void setInSrcHeight(int i) {
        this.mInSrcHeight = i;
    }

    public void setInSrcWidth(int i) {
        this.mInSrcWidth = i;
    }

    public void setInTexId(int i) {
        this.mInTexId = i;
    }

    public void setLandmarkList(List<List<PointF>> list) {
        this.mLandmarkList = list;
    }

    public void setOutGainTexId(int i) {
        this.mOutGainTexId = i;
    }

    public void setOutTexId(int i) {
        this.mOutTexId = i;
    }
}
