package com.oplus.ocrservice;

import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes11.dex */
public final class PaddleResult implements Parcelable {
    public static final Parcelable.Creator<PaddleResult> CREATOR = new Parcelable.Creator<PaddleResult>() { // from class: com.oplus.ocrservice.PaddleResult.1
        @Override // android.os.Parcelable.Creator
        public PaddleResult createFromParcel(Parcel parcel) {
            PaddleResult paddleResult = new PaddleResult();
            paddleResult.mResultRectF = (RectF) parcel.readParcelable(RectF.class.getClassLoader());
            paddleResult.mImageWidth = parcel.readInt();
            paddleResult.mImageHeight = parcel.readInt();
            return paddleResult;
        }

        @Override // android.os.Parcelable.Creator
        public PaddleResult[] newArray(int i) {
            return new PaddleResult[i];
        }
    };
    public int mImageHeight;
    public int mImageWidth;
    public RectF mResultRectF;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.mResultRectF, i);
        parcel.writeInt(this.mImageWidth);
        parcel.writeInt(this.mImageHeight);
    }
}
