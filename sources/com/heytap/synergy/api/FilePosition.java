package com.heytap.synergy.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.aiunit.vision.col;

/* loaded from: classes6.dex */
public class FilePosition implements Parcelable {
    public static final Parcelable.Creator<FilePosition> CREATOR = new a();
    private int mPositionX;
    private int mPositionY;

    /* loaded from: classes6.dex */
    public class a implements Parcelable.Creator<FilePosition> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final FilePosition createFromParcel(Parcel parcel) {
            return new FilePosition(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final FilePosition[] newArray(int i) {
            return new FilePosition[i];
        }
    }

    public FilePosition() {
    }

    public FilePosition(Parcel parcel) {
        this.mPositionX = parcel.readInt();
        this.mPositionY = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getPositionX() {
        return this.mPositionX;
    }

    public int getPositionY() {
        return this.mPositionY;
    }

    public void setPositionX(int i) {
        this.mPositionX = i;
    }

    public void setPositionY(int i) {
        this.mPositionY = i;
    }

    public col toSynergyFilePosition() {
        col col = new col();
        col.f2929a = this.mPositionX;
        col.b = this.mPositionY;
        return col;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mPositionX);
        parcel.writeInt(this.mPositionY);
    }
}
