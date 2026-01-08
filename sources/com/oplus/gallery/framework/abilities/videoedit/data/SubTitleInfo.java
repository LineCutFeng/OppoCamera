package com.oplus.gallery.framework.abilities.videoedit.data;

import android.graphics.PointF;
import java.util.List;

/* loaded from: classes9.dex */
public class SubTitleInfo {
    public static final int INDEX_INVALID = -1;
    private long mEndTimePos;
    private List<PointF> mFourPointPos;
    private PointF mInitPointF;
    private PointF mInitPointPos;
    private PointF mMovedPointPos;
    private PointF mNowPointF;
    private long mStartTimePos;
    private String mSubTitle;
    private long mSubTitleIndex;
    private boolean mIsRemoved = false;
    private boolean mBold = false;
    private boolean mIsDrawOutline = false;
    private boolean mIsClipAffinityEnabled = false;
    private float mFontSize = 0.0f;
    private int mTextColor = 0;
    private int mOutlineColor = 0;
    private boolean mVisibility = true;

    public SubTitleInfo(String str, long j, long j2, long j3, PointF pointF) {
        this.mSubTitle = str;
        this.mSubTitleIndex = j;
        this.mStartTimePos = j2;
        this.mEndTimePos = j3;
        this.mInitPointPos = pointF;
    }

    public long getEndTimePos() {
        return this.mEndTimePos;
    }

    public float getFontSize() {
        return this.mFontSize;
    }

    public List<PointF> getFourPointPos() {
        return this.mFourPointPos;
    }

    public PointF getInitPointPos() {
        return this.mInitPointF;
    }

    public PointF getNowPointPos() {
        return this.mNowPointF;
    }

    public int getOutlineColor() {
        return this.mOutlineColor;
    }

    public PointF getPointPos() {
        if (this.mIsRemoved) {
            return this.mMovedPointPos;
        }
        return this.mInitPointPos;
    }

    public long getStartTimePos() {
        return this.mStartTimePos;
    }

    public String getSubTitle() {
        return this.mSubTitle;
    }

    public long getSubTitleIndex() {
        return this.mSubTitleIndex;
    }

    public int getTextColor() {
        return this.mTextColor;
    }

    public boolean getVisibility() {
        return this.mVisibility;
    }

    public boolean isBold() {
        return this.mBold;
    }

    public boolean isClipAffinityEnabled() {
        return this.mIsClipAffinityEnabled;
    }

    public boolean isDrawOutline() {
        return this.mIsDrawOutline;
    }

    public boolean isMoved() {
        if (this.mNowPointF != null) {
            return true;
        }
        return false;
    }

    public void moveSubTitle(PointF pointF) {
        this.mMovedPointPos = pointF;
        this.mIsRemoved = true;
    }

    public void setBold(boolean z) {
        this.mBold = z;
    }

    public void setClipAffinityEnabled(boolean z) {
        this.mIsClipAffinityEnabled = z;
    }

    public void setDrawOutline(boolean z) {
        this.mIsDrawOutline = z;
    }

    public void setFontSize(float f) {
        this.mFontSize = f;
    }

    public void setFourPointPos(List<PointF> list) {
        this.mFourPointPos = list;
    }

    public void setInitPointPos(PointF pointF) {
        this.mInitPointF = pointF;
    }

    public void setNowPointPos(PointF pointF) {
        this.mNowPointF = pointF;
    }

    public void setOutlineColor(int i) {
        this.mOutlineColor = i;
    }

    public void setSubTitle(String str) {
        this.mSubTitle = str;
    }

    public void setTextColor(int i) {
        this.mTextColor = i;
    }

    public void setVisibility(boolean z) {
        this.mVisibility = z;
    }
}
