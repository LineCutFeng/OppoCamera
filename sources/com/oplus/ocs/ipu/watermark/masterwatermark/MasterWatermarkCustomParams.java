package com.oplus.ocs.ipu.watermark.masterwatermark;

import android.graphics.Bitmap;
import android.util.Size;
import androidx.annotation.NonNull;
import com.oplus.ocs.ipu.watermark.beans.WatermarkYuvInfo;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes11.dex */
public class MasterWatermarkCustomParams {
    public static final int BOTTOM = 3;
    public static final int COMPOSITE_EXT_INFO_SIZE = 2;
    public static final int CONTINUER_SIZE = 6;
    public static final int GRADIENT = 5;
    public static final int LEFT = 0;
    public static final int OVERLAY = 4;
    public static final int RIGHT = 2;
    public static final int TOP = 1;
    private String mBackgroundColor;
    private String mBackgroundPath;
    private int mBottomMargin;
    private int[] mCompositeExtInfo;
    private Size mFinalPictureSize;
    private boolean mIsRotateStyle;
    private int mLeftMargin;
    private int mRightMargin;
    private int mStartX;
    private int mStartY;
    private String mStyleId;
    private int mTopMargin;
    private WatermarkYuvInfo mYuvInfo;
    private int mBackgroundType = -1;
    private boolean mColorEnable = false;
    private int mColorX = 0;
    private int mColorY = 0;
    private int mColorType = 0;
    private int mColorDistance = 0;
    private int mColorCount = 0;
    private int mColorRadius = 0;
    private int mColorBlurScope = 0;
    private Bitmap[] mBitmapList = new Bitmap[6];
    private Bitmap[] mUpperBitmapList = new Bitmap[6];
    private Bitmap[] mDownBitmapList = new Bitmap[6];
    private byte[][] mByteArrayList = new byte[6];
    private int[] mBorderXList = new int[6];
    private int[] mBorderYList = new int[6];
    private int[] mBitmapWidthList = new int[6];
    private int[] mBitmapHeightList = new int[6];
    private ArrayList<byte[]> mElementExtInfosLeft = new ArrayList<>();
    private ArrayList<byte[]> mElementExtInfosTop = new ArrayList<>();
    private ArrayList<byte[]> mElementExtInfosRight = new ArrayList<>();
    private ArrayList<byte[]> mElementExtInfosBottom = new ArrayList<>();
    private ArrayList<byte[]> mElementExtInfosOverlay = new ArrayList<>();
    private ArrayList<byte[]> mElementExtInfosBackground = new ArrayList<>();

    public String getBackgroundColor() {
        return this.mBackgroundColor;
    }

    public String getBackgroundPath() {
        return this.mBackgroundPath;
    }

    public int getBackgroundType() {
        return this.mBackgroundType;
    }

    public int[] getBitmapHeightList() {
        return this.mBitmapHeightList;
    }

    public Bitmap[] getBitmapList() {
        return this.mBitmapList;
    }

    public int[] getBitmapWidthList() {
        return this.mBitmapWidthList;
    }

    public int[] getBorderXList() {
        return this.mBorderXList;
    }

    public int[] getBorderYList() {
        return this.mBorderYList;
    }

    public int getBottomMargin() {
        return this.mBottomMargin;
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

    public ArrayList<byte[]> getElementExtInfosBackground() {
        return this.mElementExtInfosBackground;
    }

    public ArrayList<byte[]> getElementExtInfosBottom() {
        return this.mElementExtInfosBottom;
    }

    public ArrayList<byte[]> getElementExtInfosLeft() {
        return this.mElementExtInfosLeft;
    }

    public ArrayList<byte[]> getElementExtInfosOverlay() {
        return this.mElementExtInfosOverlay;
    }

    public ArrayList<byte[]> getElementExtInfosRight() {
        return this.mElementExtInfosRight;
    }

    public ArrayList<byte[]> getElementExtInfosTop() {
        return this.mElementExtInfosTop;
    }

    public Size getFinalPictureSize() {
        return this.mFinalPictureSize;
    }

    public int getLeftMargin() {
        return this.mLeftMargin;
    }

    public int getRightMargin() {
        return this.mRightMargin;
    }

    public boolean getRotateStyle() {
        return this.mIsRotateStyle;
    }

    public int getStartX() {
        return this.mStartX;
    }

    public int getStartY() {
        return this.mStartY;
    }

    public String getStyleId() {
        return this.mStyleId;
    }

    public int getTopMargin() {
        return this.mTopMargin;
    }

    public Bitmap[] getUpperBitmapList() {
        return this.mUpperBitmapList;
    }

    public WatermarkYuvInfo getYuvInfo() {
        return this.mYuvInfo;
    }

    public boolean isColorEnable() {
        return this.mColorEnable;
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

    public void setBottomMargin(int i) {
        this.mBottomMargin = i;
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

    public void setColorX(int i) {
        this.mColorX = i;
    }

    public void setColorY(int i) {
        this.mColorY = i;
    }

    public void setCompositeExtInfo(int[] iArr) {
        this.mCompositeExtInfo = iArr;
    }

    public void setElementExtInfosBackground(ArrayList<byte[]> arrayList) {
        this.mElementExtInfosBackground = arrayList;
    }

    public void setElementExtInfosBottom(ArrayList<byte[]> arrayList) {
        this.mElementExtInfosBottom = arrayList;
    }

    public void setElementExtInfosLeft(ArrayList<byte[]> arrayList) {
        this.mElementExtInfosLeft = arrayList;
    }

    public void setElementExtInfosOverlay(ArrayList<byte[]> arrayList) {
        this.mElementExtInfosOverlay = arrayList;
    }

    public void setElementExtInfosRight(ArrayList<byte[]> arrayList) {
        this.mElementExtInfosRight = arrayList;
    }

    public void setElementExtInfosTop(ArrayList<byte[]> arrayList) {
        this.mElementExtInfosTop = arrayList;
    }

    public void setFinalPictureSize(Size size) {
        this.mFinalPictureSize = size;
    }

    public void setIsRotateStyle(boolean z) {
        this.mIsRotateStyle = z;
    }

    public void setLeftMargin(int i) {
        this.mLeftMargin = i;
    }

    public void setRightMargin(int i) {
        this.mRightMargin = i;
    }

    public void setStartX(int i) {
        this.mStartX = i;
    }

    public void setStartY(int i) {
        this.mStartY = i;
    }

    public void setStyleId(String str) {
        this.mStyleId = str;
    }

    public void setTopMargin(int i) {
        this.mTopMargin = i;
    }

    public void setYuvInfo(WatermarkYuvInfo watermarkYuvInfo) {
        this.mYuvInfo = watermarkYuvInfo;
    }

    @NonNull
    public String toString() {
        return "BorderXList: " + Arrays.toString(getBorderXList()) + ", BorderYList: " + Arrays.toString(getBorderYList()) + ", BitmapWidthList: " + Arrays.toString(getBitmapWidthList()) + ", BitmapHeightList: " + Arrays.toString(getBitmapHeightList()) + ", FinalPictureSize: " + getFinalPictureSize() + ", StartX: " + getStartX() + ", StartY: " + getStartY() + ", BackgroundType: " + getBackgroundType() + ", BackgroundColor: " + getBackgroundColor() + ", BackgroundPath: " + getBackgroundPath() + ", ColorX: " + getColorX() + ", ColorY: " + getColorY() + ", ColorType: " + getColorType() + ", ColorDistance: " + getColorDistance() + ", ColorBlurScope: " + getColorBlurScope() + ", ColorRadius: " + getColorRadius() + ", ColorCount: " + getColorCount();
    }
}
