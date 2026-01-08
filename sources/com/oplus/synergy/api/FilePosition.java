package com.oplus.synergy.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.synergy.sdk.bean.SynergyFilePosition;

/* loaded from: classes9.dex */
public class FilePosition implements Parcelable {
    public static final Parcelable.Creator<FilePosition> CREATOR = new a();
    private int mPositionX;
    private int mPositionY;

    /* loaded from: classes9.dex */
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

    public SynergyFilePosition toSynergyFilePosition() {
        SynergyFilePosition synergyFilePosition = new SynergyFilePosition();
        synergyFilePosition.setPositionX(this.mPositionX);
        synergyFilePosition.setPositionY(this.mPositionY);
        return synergyFilePosition;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mPositionX);
        parcel.writeInt(this.mPositionY);
    }
}
