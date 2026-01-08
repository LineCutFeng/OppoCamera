package com.oplus.cast.service.sdk;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.aiunit.vision.kj1;

/* loaded from: classes7.dex */
public class VirtualDisplayInfo implements Parcelable {
    public static final Parcelable.Creator<VirtualDisplayInfo> CREATOR = new a();
    private int mDensity;
    private int mDisplayID;
    private Bundle mExtension;
    private int mHeight;
    private int mPort;
    private int mRotation;
    private int mWidth;

    /* loaded from: classes7.dex */
    public class a implements Parcelable.Creator<VirtualDisplayInfo> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final VirtualDisplayInfo createFromParcel(Parcel parcel) {
            return new VirtualDisplayInfo(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final VirtualDisplayInfo[] newArray(int i) {
            return new VirtualDisplayInfo[i];
        }
    }

    public VirtualDisplayInfo() {
        this.mDisplayID = -1;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mDensity = 0;
        this.mRotation = -1;
        this.mPort = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getDensity() {
        return this.mDensity;
    }

    public int getDisplayID() {
        return this.mDisplayID;
    }

    public Bundle getExtension() {
        return this.mExtension;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public int getPort() {
        return this.mPort;
    }

    public int getRotation() {
        return this.mRotation;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public void setDensity(int i) {
        if (i > 0) {
            this.mDensity = i;
        }
    }

    public void setDisplayID(int i) {
        if (i > 0) {
            this.mDisplayID = i;
        }
    }

    public void setExtension(Bundle bundle) {
        this.mExtension = bundle;
    }

    public void setHeight(int i) {
        if (i > 0) {
            this.mHeight = i;
        }
    }

    public void setPort(int i) {
        if (i > 0) {
            this.mPort = i;
        }
    }

    public void setRotation(int i) {
        if (i >= 0) {
            this.mRotation = i;
        }
    }

    public void setWidth(int i) {
        if (i > 0) {
            this.mWidth = i;
        }
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("VirtualDisplayInfo{mDisplayID='");
        sb.append(this.mDisplayID);
        sb.append("'mWidth='");
        sb.append(this.mWidth);
        sb.append("', mHeight='");
        sb.append(this.mHeight);
        sb.append("', mDensity='");
        sb.append(this.mDensity);
        sb.append("', mRotation='");
        sb.append(this.mRotation);
        sb.append("', mPort='");
        return kj1.a(sb, this.mPort, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mDisplayID);
        parcel.writeInt(this.mWidth);
        parcel.writeInt(this.mHeight);
        parcel.writeInt(this.mDensity);
        parcel.writeInt(this.mRotation);
        parcel.writeInt(this.mPort);
        parcel.writeBundle(this.mExtension);
    }

    public VirtualDisplayInfo(Parcel parcel) {
        this.mDisplayID = -1;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mDensity = 0;
        this.mRotation = -1;
        this.mPort = 0;
        this.mDisplayID = parcel.readInt();
        this.mWidth = parcel.readInt();
        this.mHeight = parcel.readInt();
        this.mDensity = parcel.readInt();
        this.mRotation = parcel.readInt();
        this.mPort = parcel.readInt();
        this.mExtension = parcel.readBundle();
    }
}
