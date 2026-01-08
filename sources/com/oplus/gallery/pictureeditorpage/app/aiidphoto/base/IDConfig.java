package com.oplus.gallery.pictureeditorpage.app.aiidphoto.base;

import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.tbluniformeditor.plugins.transform.Const;

/* loaded from: classes10.dex */
public class IDConfig implements Parcelable {
    public static final Parcelable.Creator<IDConfig> CREATOR = new a();
    public static final int DEFAULT = 0;
    public static final int DRIVER_ID_CN = 4;
    public static final int FREE_SIZE = -1;
    public static final int ID_CN = 1;
    public static final int ONE_INCH = 5;
    public static final int ONE_INCH_BIG = 7;
    public static final int ONE_INCH_SMALL = 6;
    public static final int PASSPORT_EN = 2;
    public static final int TWO_INCH = 8;
    public static final int TWO_INCH_BIG = 10;
    public static final int TWO_INCH_SMALL = 9;
    public static final int VISA_US = 3;
    private int mIdType;
    private boolean mIsFreeType;
    private float mMarginHorizontal;
    private float mMarginTop;
    private int mPxHeight;
    private int mPxWidth;
    private int mSizeHeight;
    private int mSizeWidth;

    /* loaded from: classes10.dex */
    public class a implements Parcelable.Creator<IDConfig> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final IDConfig createFromParcel(Parcel parcel) {
            return new IDConfig(parcel, (a) null);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final IDConfig[] newArray(int i) {
            return new IDConfig[i];
        }
    }

    public /* synthetic */ IDConfig(Parcel parcel, a aVar) {
        this(parcel);
    }

    private void initSize() {
        switch (this.mIdType) {
            case 1:
                this.mSizeWidth = 26;
                this.mSizeHeight = 32;
                this.mPxWidth = 358;
                this.mPxHeight = 441;
                this.mMarginHorizontal = 5.7f;
                this.mMarginTop = 1.1f;
                this.mIsFreeType = false;
                return;
            case 2:
                this.mSizeWidth = 35;
                this.mSizeHeight = 45;
                this.mPxWidth = 600;
                this.mPxHeight = 750;
                this.mMarginHorizontal = 10.0f;
                this.mMarginTop = 6.0f;
                this.mIsFreeType = false;
                return;
            case 3:
                this.mSizeWidth = 51;
                this.mSizeHeight = 51;
                this.mPxWidth = 600;
                this.mPxHeight = 600;
                this.mMarginHorizontal = 16.0f;
                this.mMarginTop = 6.0f;
                this.mIsFreeType = false;
                return;
            case 4:
                this.mSizeWidth = 22;
                this.mSizeHeight = 32;
                this.mPxWidth = 260;
                this.mPxHeight = 378;
                this.mMarginHorizontal = 4.8f;
                this.mMarginTop = 1.1f;
                this.mIsFreeType = false;
                return;
            case 5:
                this.mSizeWidth = 25;
                this.mSizeHeight = 35;
                this.mPxWidth = 295;
                this.mPxHeight = Const.TRANSFORM_CODE_INPUT_MAP_WIDTH_INVALID;
                this.mMarginHorizontal = 0.0f;
                this.mMarginTop = 0.0f;
                this.mIsFreeType = true;
                return;
            case 6:
                this.mSizeWidth = 22;
                this.mSizeHeight = 32;
                this.mPxWidth = 260;
                this.mPxHeight = 378;
                this.mMarginHorizontal = 0.0f;
                this.mMarginTop = 0.0f;
                this.mIsFreeType = true;
                return;
            case 7:
                this.mSizeWidth = 33;
                this.mSizeHeight = 48;
                this.mPxWidth = 390;
                this.mPxHeight = 567;
                this.mMarginHorizontal = 0.0f;
                this.mMarginTop = 0.0f;
                this.mIsFreeType = true;
                return;
            case 8:
                this.mSizeWidth = 35;
                this.mSizeHeight = 49;
                this.mPxWidth = Const.TRANSFORM_CODE_INPUT_MAP_WIDTH_INVALID;
                this.mPxHeight = 579;
                this.mMarginHorizontal = 0.0f;
                this.mMarginTop = 0.0f;
                this.mIsFreeType = true;
                return;
            case 9:
                this.mSizeWidth = 35;
                this.mSizeHeight = 45;
                this.mPxWidth = Const.TRANSFORM_CODE_INPUT_MAP_WIDTH_INVALID;
                this.mPxHeight = 531;
                this.mMarginHorizontal = 0.0f;
                this.mMarginTop = 0.0f;
                this.mIsFreeType = true;
                return;
            case 10:
                this.mSizeWidth = 35;
                this.mSizeHeight = 53;
                this.mPxWidth = Const.TRANSFORM_CODE_INPUT_MAP_WIDTH_INVALID;
                this.mPxHeight = 626;
                this.mMarginHorizontal = 0.0f;
                this.mMarginTop = 0.0f;
                this.mIsFreeType = true;
                return;
            default:
                this.mSizeWidth = 63;
                this.mSizeHeight = 84;
                this.mPxWidth = 750;
                this.mPxHeight = 1000;
                this.mMarginHorizontal = 0.0f;
                this.mMarginTop = 0.0f;
                this.mIsFreeType = true;
                return;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getIdType() {
        return this.mIdType;
    }

    public float getMarginHorizontal() {
        return this.mMarginHorizontal;
    }

    public float getMarginTop() {
        return this.mMarginTop;
    }

    public int getPxHeight() {
        return this.mPxHeight;
    }

    public int getPxWidth() {
        return this.mPxWidth;
    }

    public int getSizeHeight() {
        return this.mSizeHeight;
    }

    public int getSizeWidth() {
        return this.mSizeWidth;
    }

    public boolean isFreeType() {
        return this.mIsFreeType;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mIdType);
        parcel.writeInt(this.mSizeWidth);
        parcel.writeInt(this.mSizeHeight);
        parcel.writeInt(this.mPxWidth);
        parcel.writeInt(this.mPxHeight);
        parcel.writeFloat(this.mMarginHorizontal);
        parcel.writeFloat(this.mMarginTop);
    }

    private IDConfig(Parcel parcel) {
        this.mIsFreeType = false;
        this.mIdType = parcel.readInt();
        this.mSizeWidth = parcel.readInt();
        this.mSizeHeight = parcel.readInt();
        this.mPxWidth = parcel.readInt();
        this.mPxHeight = parcel.readInt();
        this.mMarginHorizontal = parcel.readFloat();
        this.mMarginTop = parcel.readFloat();
    }

    public IDConfig(int i) {
        this.mIsFreeType = false;
        this.mIdType = i;
        initSize();
    }

    public IDConfig(int i, int i2) {
        this.mIdType = -1;
        this.mSizeWidth = 0;
        this.mSizeHeight = 0;
        this.mPxWidth = i;
        this.mPxHeight = i2;
        this.mMarginHorizontal = 0.0f;
        this.mMarginTop = 0.0f;
        this.mIsFreeType = true;
    }
}
