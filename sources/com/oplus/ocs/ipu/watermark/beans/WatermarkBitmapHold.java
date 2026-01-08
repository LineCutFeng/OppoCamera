package com.oplus.ocs.ipu.watermark.beans;

import android.graphics.Bitmap;
import android.util.Size;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.dl2;
import java.util.Arrays;

/* loaded from: classes11.dex */
public class WatermarkBitmapHold {
    private String mBackgroundColor;
    private String mBackgroundPath;
    private Bitmap[] mBitmapList;
    private int[] mBorderXList;
    private int[] mBorderYList;
    private byte[][] mByteArrayList;
    private int[] mCompositeExtInfo;
    private Bitmap[] mDownBitmapList;
    private byte[] mElementExtInfosBackground;
    private byte[] mElementExtInfosBottom;
    private byte[] mElementExtInfosLeft;
    private byte[] mElementExtInfosOverlay;
    private byte[] mElementExtInfosRight;
    private byte[] mElementExtInfosTop;
    private int[] mElementsNumArray;
    private int[] mImageDisplayRect;
    private int[] mLivePhotoVideoDisplayRect;
    private int[] mRefWidthArray;
    private String mStyleId;
    private Bitmap[] mUpperBitmapList;
    private int[] mWatermarkHeightArray;
    private int[] mWatermarkWidthArray;
    private byte[] mBuffer = null;
    private int mRefWidth = 0;
    private int mBorderX = 0;
    private int mBorderY = 0;
    private int mLogoAreaWidth = 0;
    private int mLogoCornerTransverse = 0;
    private int mMakeupImageWidth = 0;
    private int mMakeupImageHeight = 0;
    private int mMakeupImageStartX = 0;
    private int mMakeupImageStartY = 0;
    private Size mSize = null;
    private Bitmap mBitmap = null;
    private Bitmap mFinalBitmap = null;
    private long mFinalBuffer = 0;
    private long mGainMapBuffer = 0;
    private WatermarkYuvInfo mYuvInfo = null;
    private boolean mColorUseBlackBackground = false;
    private boolean mIsRotateStyle = false;
    private boolean mColorEnable = false;
    private int mBackgroundType = -1;
    private int mColorX = 0;
    private int mColorY = 0;
    private int mColorType = 0;
    private int mColorDistance = 0;
    private int mColorCount = 0;
    private int mColorRadius = 0;
    private int mColorBlurScope = 0;
    private int mWatermarkType = 0;
    private boolean mbUseForQuickWatermarkScale = false;

    public String getBackgroundColor() {
        return this.mBackgroundColor;
    }

    public String getBackgroundPath() {
        return this.mBackgroundPath;
    }

    public int getBackgroundType() {
        return this.mBackgroundType;
    }

    public Bitmap getBitmap() {
        return this.mBitmap;
    }

    public Bitmap[] getBitmapList() {
        return this.mBitmapList;
    }

    public int getBorderX() {
        return this.mBorderX;
    }

    public int[] getBorderXList() {
        return this.mBorderXList;
    }

    public int getBorderY() {
        return this.mBorderY;
    }

    public int[] getBorderYList() {
        return this.mBorderYList;
    }

    public byte[] getBuffer() {
        return this.mBuffer;
    }

    public byte[][] getBufferList() {
        return this.mByteArrayList;
    }

    public int getColorBlurScope() {
        return this.mColorBlurScope;
    }

    public int getColorCount() {
        return this.mColorCount;
    }

    public int getColorDistance() {
        return this.mColorDistance;
    }

    public int getColorRadius() {
        return this.mColorRadius;
    }

    public int getColorType() {
        return this.mColorType;
    }

    public int getColorX() {
        return this.mColorX;
    }

    public int getColorY() {
        return this.mColorY;
    }

    public int[] getCompositeExtInfo() {
        return this.mCompositeExtInfo;
    }

    public Bitmap[] getDownBitmapList() {
        return this.mDownBitmapList;
    }

    public byte[] getElementExtInfosBackground() {
        return this.mElementExtInfosBackground;
    }

    public byte[] getElementExtInfosBottom() {
        return this.mElementExtInfosBottom;
    }

    public byte[] getElementExtInfosLeft() {
        return this.mElementExtInfosLeft;
    }

    public byte[] getElementExtInfosOverlay() {
        return this.mElementExtInfosOverlay;
    }

    public byte[] getElementExtInfosRight() {
        return this.mElementExtInfosRight;
    }

    public byte[] getElementExtInfosTop() {
        return this.mElementExtInfosTop;
    }

    public int[] getElementsNumArray() {
        return this.mElementsNumArray;
    }

    public Bitmap getFinalBitmap() {
        return this.mFinalBitmap;
    }

    public long getFinalBuffer() {
        return this.mFinalBuffer;
    }

    public long getGainMapBuffer() {
        return this.mGainMapBuffer;
    }

    public int[] getImageDisplayRect() {
        return this.mImageDisplayRect;
    }

    public int[] getLivePhotoVideoDisplayRect() {
        return this.mLivePhotoVideoDisplayRect;
    }

    public int getLogoAreaWidth() {
        return this.mLogoAreaWidth;
    }

    public int getLogoCornerTransverse() {
        return this.mLogoCornerTransverse;
    }

    public int getMakeupImageHeight() {
        return this.mMakeupImageHeight;
    }

    public int getMakeupImageStartX() {
        return this.mMakeupImageStartX;
    }

    public int getMakeupImageStartY() {
        return this.mMakeupImageStartY;
    }

    public int getMakeupImageWidth() {
        return this.mMakeupImageWidth;
    }

    public int getRefWidth() {
        return this.mRefWidth;
    }

    public int[] getRefWidthArray() {
        return this.mRefWidthArray;
    }

    public Size getSize() {
        return this.mSize;
    }

    public String getStyleId() {
        return this.mStyleId;
    }

    public Bitmap[] getUpperBitmapList() {
        return this.mUpperBitmapList;
    }

    public int[] getWatermarkHeightArray() {
        return this.mWatermarkHeightArray;
    }

    public int getWatermarkType() {
        return this.mWatermarkType;
    }

    public int[] getWatermarkWidthArray() {
        return this.mWatermarkWidthArray;
    }

    public WatermarkYuvInfo getYuvInfo() {
        return this.mYuvInfo;
    }

    public boolean isColorEnable() {
        return this.mColorEnable;
    }

    public boolean isColorUseBlackBackground() {
        return this.mColorUseBlackBackground;
    }

    public boolean isRotateStyle() {
        return this.mIsRotateStyle;
    }

    public boolean isUseForQuickWatermarkScale() {
        return this.mbUseForQuickWatermarkScale;
    }

    public void setBackgroundColor(String str) {
        this.mBackgroundColor = str;
    }

    public void setBackgroundPath(String str) {
        this.mBackgroundPath = str;
    }

    public void setBackgroundType(int i) {
        this.mBackgroundType = i;
    }

    public void setBitmap(Bitmap bitmap) {
        this.mBitmap = bitmap;
    }

    public void setBitmapList(Bitmap[] bitmapArr) {
        this.mBitmapList = bitmapArr;
    }

    public void setBorderX(int i) {
        this.mBorderX = i;
    }

    public void setBorderXList(int[] iArr) {
        this.mBorderXList = iArr;
    }

    public void setBorderY(int i) {
        this.mBorderY = i;
    }

    public void setBorderYList(int[] iArr) {
        this.mBorderYList = iArr;
    }

    public void setBuffer(byte[] bArr) {
        this.mBuffer = bArr;
    }

    public void setBufferList(byte[][] bArr) {
        this.mByteArrayList = bArr;
    }

    public void setColorBlurScope(int i) {
        this.mColorBlurScope = i;
    }

    public void setColorCount(int i) {
        this.mColorCount = i;
    }

    public void setColorDistance(int i) {
        this.mColorDistance = i;
    }

    public void setColorEnable(boolean z) {
        this.mColorEnable = z;
    }

    public void setColorRadius(int i) {
        this.mColorRadius = i;
    }

    public void setColorType(int i) {
        this.mColorType = i;
    }

    public void setColorUseBlackBackground(boolean z) {
        this.mColorUseBlackBackground = z;
    }

    public void setColorX(int i) {
        this.mColorX = i;
    }

    public void setColorY(int i) {
        this.mColorY = i;
    }

    public void setCompositeExtInfo(int[] iArr) {
        this.mCompositeExtInfo = iArr;
    }

    public void setDownBitmapList(Bitmap[] bitmapArr) {
        this.mDownBitmapList = bitmapArr;
    }

    public void setElementExtInfosBackground(byte[] bArr) {
        this.mElementExtInfosBackground = bArr;
    }

    public void setElementExtInfosBottom(byte[] bArr) {
        this.mElementExtInfosBottom = bArr;
    }

    public void setElementExtInfosLeft(byte[] bArr) {
        this.mElementExtInfosLeft = bArr;
    }

    public void setElementExtInfosOverlay(byte[] bArr) {
        this.mElementExtInfosOverlay = bArr;
    }

    public void setElementExtInfosRight(byte[] bArr) {
        this.mElementExtInfosRight = bArr;
    }

    public void setElementExtInfosTop(byte[] bArr) {
        this.mElementExtInfosTop = bArr;
    }

    public void setElementsNumArray(int[] iArr) {
        this.mElementsNumArray = iArr;
    }

    public void setFinalBitmap(Bitmap bitmap) {
        this.mFinalBitmap = bitmap;
    }

    public void setFinalBuffer(long j) {
        this.mFinalBuffer = j;
    }

    public void setGainMapBuffer(long j) {
        this.mGainMapBuffer = j;
    }

    public void setImageDisplayRect(int[] iArr) {
        this.mImageDisplayRect = iArr;
    }

    public void setIsRotateStyle(boolean z) {
        this.mIsRotateStyle = z;
    }

    public void setLivePhotoVideoDisplayRect(int[] iArr) {
        this.mLivePhotoVideoDisplayRect = iArr;
    }

    public void setLogoAreaWidth(int i) {
        this.mLogoAreaWidth = i;
    }

    public void setLogoCornerTransverse(int i) {
        this.mLogoCornerTransverse = i;
    }

    public void setMakeupImageHeight(int i) {
        this.mMakeupImageHeight = i;
    }

    public void setMakeupImageStartX(int i) {
        this.mMakeupImageStartX = i;
    }

    public void setMakeupImageStartY(int i) {
        this.mMakeupImageStartY = i;
    }

    public void setMakeupImageWidth(int i) {
        this.mMakeupImageWidth = i;
    }

    public void setRefWidth(int i) {
        this.mRefWidth = i;
    }

    public void setRefWidthArray(int[] iArr) {
        this.mRefWidthArray = iArr;
    }

    public void setSize(Size size) {
        this.mSize = size;
    }

    public void setStyleId(String str) {
        this.mStyleId = str;
    }

    public void setUpperBitmapList(Bitmap[] bitmapArr) {
        this.mUpperBitmapList = bitmapArr;
    }

    public void setUseForQuickWatermarkScale(boolean z) {
        this.mbUseForQuickWatermarkScale = z;
    }

    public void setWatermarkHeightArray(int[] iArr) {
        this.mWatermarkHeightArray = iArr;
    }

    public void setWatermarkType(int i) {
        this.mWatermarkType = i;
    }

    public void setWatermarkWidthArray(int[] iArr) {
        this.mWatermarkWidthArray = iArr;
    }

    public void setYuvInfo(WatermarkYuvInfo watermarkYuvInfo) {
        this.mYuvInfo = watermarkYuvInfo;
    }

    @NonNull
    public String toString() {
        Integer num;
        StringBuilder sb = new StringBuilder("WatermarkBitmapHold{mBuffer: ");
        byte[] bArr = this.mBuffer;
        if (bArr != null) {
            num = Integer.valueOf(Arrays.hashCode(bArr));
        } else {
            num = null;
        }
        sb.append(num);
        sb.append(", mRefWidth: ");
        sb.append(this.mRefWidth);
        sb.append(", mBorderX: ");
        sb.append(this.mBorderX);
        sb.append(", mBorderY: ");
        sb.append(this.mBorderY);
        sb.append(", mLogoAreaWidth: ");
        sb.append(this.mLogoAreaWidth);
        sb.append(", mLogoCornerTransverse: ");
        sb.append(this.mLogoCornerTransverse);
        sb.append(", mMakeupImageWidth: ");
        sb.append(this.mMakeupImageWidth);
        sb.append(", mMakeupImageHeight: ");
        sb.append(this.mMakeupImageHeight);
        sb.append(", mMakeupImageStartX: ");
        sb.append(this.mMakeupImageStartX);
        sb.append(", mMakeupImageStartY: ");
        sb.append(this.mMakeupImageStartY);
        sb.append(", size: ");
        sb.append(this.mSize);
        sb.append(", mBitmap: ");
        sb.append(this.mBitmap);
        sb.append(", mYuvInfo: ");
        sb.append(this.mYuvInfo);
        sb.append(", refArray: ");
        dl2.b(this.mRefWidthArray, sb, ", bitmapWidthArray: ");
        dl2.b(this.mWatermarkWidthArray, sb, ", bitmapHeightArray: ");
        dl2.b(this.mWatermarkHeightArray, sb, ", borderXArray: ");
        dl2.b(this.mBorderXList, sb, ", borderYArray: ");
        sb.append(Arrays.toString(this.mBorderYList));
        sb.append("}");
        return sb.toString();
    }
}
