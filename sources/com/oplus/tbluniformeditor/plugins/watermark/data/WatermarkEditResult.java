package com.oplus.tbluniformeditor.plugins.watermark.data;

import android.graphics.Bitmap;
import android.graphics.RectF;
import androidx.annotation.NonNull;

/* loaded from: classes4.dex */
public class WatermarkEditResult {
    private Bitmap mBitmap;
    private WatermarkCode mCode;
    private RectF mDisplayRectF;
    private String mErrorMsg;
    private RectF mImageDisplayRectF;
    private boolean mIsSuccess;
    private Bitmap mTransparentBgBitmap;

    public WatermarkEditResult(boolean z, WatermarkCode watermarkCode, String str, RectF rectF, Bitmap bitmap, Bitmap bitmap2) {
        this.mIsSuccess = z;
        this.mCode = watermarkCode;
        this.mErrorMsg = str;
        this.mDisplayRectF = rectF;
        this.mBitmap = bitmap;
        this.mTransparentBgBitmap = bitmap2;
        this.mImageDisplayRectF = null;
    }

    @NonNull
    public WatermarkEditResult copy(boolean z, WatermarkCode watermarkCode, String str, RectF rectF, Bitmap bitmap, Bitmap bitmap2, RectF rectF2) {
        return new WatermarkEditResult(z, watermarkCode, str, rectF, bitmap, bitmap2, rectF2);
    }

    public Bitmap getBitmap() {
        return this.mBitmap;
    }

    public WatermarkCode getCode() {
        return this.mCode;
    }

    public RectF getDisplayRectF() {
        return this.mDisplayRectF;
    }

    public String getErrorMsg() {
        return this.mErrorMsg;
    }

    public RectF getImageDisplayRectF() {
        return this.mImageDisplayRectF;
    }

    public Bitmap getTransparentBgBitmap() {
        return this.mTransparentBgBitmap;
    }

    public boolean isSuccess() {
        return this.mIsSuccess;
    }

    public void setBitmap(Bitmap bitmap) {
        this.mBitmap = bitmap;
    }

    public void setCode(WatermarkCode watermarkCode) {
        this.mCode = watermarkCode;
    }

    public void setDisplayRectF(RectF rectF) {
        this.mDisplayRectF = rectF;
    }

    public void setErrorMsg(String str) {
        this.mErrorMsg = str;
    }

    public void setImageDisplayRectF(RectF rectF) {
        this.mImageDisplayRectF = rectF;
    }

    public void setSuccess(boolean z) {
        this.mIsSuccess = z;
    }

    public void setTransparentBgBitmap(Bitmap bitmap) {
        this.mTransparentBgBitmap = bitmap;
    }

    @NonNull
    public String toString() {
        return "WatermarkTaskResult(isSuccess=" + this.mIsSuccess + ", code=" + this.mCode + ", errorMsg=" + this.mErrorMsg + ", displayRectF=" + this.mDisplayRectF + ", bitmap=" + this.mBitmap + ", transparentBgBitmap=" + this.mTransparentBgBitmap + ")";
    }

    public WatermarkEditResult(boolean z, WatermarkCode watermarkCode, String str, RectF rectF, Bitmap bitmap, Bitmap bitmap2, RectF rectF2) {
        this.mIsSuccess = z;
        this.mCode = watermarkCode;
        this.mErrorMsg = str;
        this.mDisplayRectF = rectF;
        this.mBitmap = bitmap;
        this.mTransparentBgBitmap = bitmap2;
        this.mImageDisplayRectF = rectF2;
    }
}
