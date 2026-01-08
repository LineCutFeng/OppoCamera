package com.oplus.ocrservice;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public final class OcrResult implements Parcelable {
    public static final Parcelable.Creator<OcrResult> CREATOR = new Parcelable.Creator<OcrResult>() { // from class: com.oplus.ocrservice.OcrResult.1
        @Override // android.os.Parcelable.Creator
        public OcrResult createFromParcel(Parcel parcel) {
            OcrResult ocrResult = new OcrResult();
            ocrResult.mErrorCode = parcel.readInt();
            ocrResult.mJson = parcel.readString();
            ocrResult.mText = parcel.readString();
            ocrResult.mLanguage = parcel.readString();
            ocrResult.mTextAngle = parcel.readInt();
            ocrResult.mOrientation = parcel.readString();
            parcel.readTypedList(ocrResult.mRegions, OcrRegion.CREATOR);
            return ocrResult;
        }

        @Override // android.os.Parcelable.Creator
        public OcrResult[] newArray(int i) {
            return new OcrResult[i];
        }
    };
    public int mErrorCode;
    public String mJson;
    public String mLanguage;
    public int mOcrType;
    public String mOrientation;
    public List<OcrRegion> mRegions = new ArrayList();
    public String mText;
    public int mTextAngle;

    /* loaded from: classes11.dex */
    public static class OcrRegion implements Parcelable {
        public static final Parcelable.Creator<OcrRegion> CREATOR = new Parcelable.Creator<OcrRegion>() { // from class: com.oplus.ocrservice.OcrResult.OcrRegion.1
            @Override // android.os.Parcelable.Creator
            public OcrRegion createFromParcel(Parcel parcel) {
                return new OcrRegion(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public OcrRegion[] newArray(int i) {
                return new OcrRegion[i];
            }
        };
        public String mBoundingBox;
        public String mContent;
        public int mParagraphId;
        public String mTranContent;

        public OcrRegion() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // java.lang.Object
        public String toString() {
            return "mBoundingBox:" + this.mBoundingBox + ",mContent:" + this.mContent + ",mTranContent:" + this.mTranContent + ",mParagraphId:" + this.mParagraphId;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.mBoundingBox);
            parcel.writeString(this.mContent);
            parcel.writeString(this.mTranContent);
        }

        public OcrRegion(Parcel parcel) {
            this.mBoundingBox = parcel.readString();
            this.mContent = parcel.readString();
            this.mTranContent = parcel.readString();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Object
    public String toString() {
        return "OcrResult:" + this.mJson;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mErrorCode);
        parcel.writeString(this.mJson);
        parcel.writeString(this.mText);
        parcel.writeString(this.mLanguage);
        parcel.writeInt(this.mTextAngle);
        parcel.writeString(this.mOrientation);
        parcel.writeTypedList(this.mRegions);
    }
}
