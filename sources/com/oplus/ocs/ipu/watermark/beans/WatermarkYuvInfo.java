package com.oplus.ocs.ipu.watermark.beans;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.util.Size;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.j61;
import com.oplus.aiunit.vision.m0c;
import com.oplus.ocs.ipu.watermark.WatermarkConstant$FrameWatermarkStyle;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class WatermarkYuvInfo implements Cloneable {
    private static final String TAG = "WatermarkYuvInfo";
    public boolean afterRebuildChangeStyle;
    public String filterText;
    public boolean isCaptureModeType;
    public boolean isFolderOpened;
    public boolean isVideoWaterMarkMirror;
    public JSONObject jsonObject;
    public List<Integer> mBorderWaterMarkColors;
    public String mCardColors;
    public int mImageStageType;
    public Size mScreenSize;
    public boolean mbNeedDraw4KLiveImage;
    public String oTestPath;
    public String photoStyleId;
    public String plugName;
    public float scaleRatio;
    public boolean isFromVisual = false;
    public boolean mbIsFromSetting = false;
    public String mRearMainFocalLength = null;
    public String mModeName = null;
    public boolean mbIsGallery = false;
    public boolean isFromQuick = false;
    public boolean mbOplusR = false;
    public float finalJpegBottomHeight = 0.0f;
    public Size mXpanCropSize = null;
    public Point mXpanCropCoordinate = null;
    public boolean is10bitEnable = false;
    public Size mPictureSize = null;
    public boolean mIsXPanPortraitMode = false;
    public int mImageRatioType = 0;
    public boolean mbIsFoldProject = false;
    public int mOrientation = 0;
    public int mWatermarkMode = 0;
    public int mDeviceSeries = -1;
    public String marketName = null;
    public WatermarkUserConfigure mWatermarkUserConfigure = new WatermarkUserConfigure();
    public WatermarkConstant$FrameWatermarkStyle mFrameWatermarkStyle = WatermarkConstant$FrameWatermarkStyle.NONE;
    public boolean mIsColorEnable = false;
    public boolean mIsUseBlackBackground = false;
    public boolean mbTolFilter = false;
    public String mTolTitleText = "";
    public String mFestivalColors = "";
    public String mFestivalCustomInfo = "";
    public int mSubWatermarkType = 0;
    public Bitmap mColorSelectBitmap = null;

    @Override // java.lang.Object
    @NonNull
    public Object clone() {
        try {
            return (WatermarkYuvInfo) super.clone();
        } catch (CloneNotSupportedException e) {
            m0c.d(TAG, "some thing has error!", e);
            return null;
        }
    }

    public boolean isHasselbladXpanType() {
        if (3 == this.mWatermarkMode) {
            return true;
        }
        return false;
    }

    public boolean isNotPhotoWatermarkType() {
        if (this.mWatermarkMode != 0) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Object
    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("WatermarkYuvInfo{isFromVisual：");
        sb.append(this.isFromVisual);
        sb.append(", mbIsFromSetting: ");
        sb.append(this.mbIsFromSetting);
        sb.append(", isFromQuick: ");
        sb.append(this.isFromQuick);
        sb.append(", finalJpegBottomHeight: ");
        sb.append(this.finalJpegBottomHeight);
        sb.append(", mXpanCropSize: ");
        sb.append(this.mXpanCropSize);
        sb.append(", mXpanCropCoordinate: ");
        sb.append(this.mXpanCropCoordinate);
        sb.append(", isVideoWaterMarkMirror: ");
        sb.append(this.isVideoWaterMarkMirror);
        sb.append(", filterText: ");
        sb.append(this.filterText);
        sb.append(", mPictureSize: ");
        sb.append(this.mPictureSize);
        sb.append(", mImageRatioType: ");
        sb.append(this.mImageRatioType);
        sb.append(", mbIsFoldProject: ");
        sb.append(this.mbIsFoldProject);
        sb.append(", mOrientation: ");
        sb.append(this.mOrientation);
        sb.append(", mWatermarkMode: ");
        sb.append(this.mWatermarkMode);
        sb.append(", mDeviceSeries: ");
        sb.append(this.mDeviceSeries);
        sb.append(", marketName: ");
        sb.append(this.marketName);
        sb.append(", mWatermarkUserConfigure: ");
        sb.append(this.mWatermarkUserConfigure.toString());
        sb.append(", mbTolFilter: ");
        sb.append(this.mbTolFilter);
        sb.append(", mTolTitleText: ");
        sb.append(this.mTolTitleText);
        sb.append(", isFolderOpened: ");
        sb.append(this.isFolderOpened);
        sb.append(", mScreenSize: ");
        sb.append(this.mScreenSize);
        sb.append(", scaleRatio: ");
        return j61.a(sb, this.scaleRatio, "}");
    }
}
