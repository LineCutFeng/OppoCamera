package com.oplus.synergy.bean;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes9.dex */
public class ManagerSessionWrapper implements Parcelable {
    public static final Parcelable.Creator<ManagerSessionWrapper> CREATOR = new a();
    private String engineName;
    private IBinder iBinder;
    private String mBinderType;

    /* loaded from: classes9.dex */
    public class a implements Parcelable.Creator<ManagerSessionWrapper> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final ManagerSessionWrapper createFromParcel(Parcel parcel) {
            return new ManagerSessionWrapper(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final ManagerSessionWrapper[] newArray(int i) {
            return new ManagerSessionWrapper[i];
        }
    }

    public ManagerSessionWrapper() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getBinderType() {
        return this.mBinderType;
    }

    public String getEngineName() {
        return this.engineName;
    }

    public IBinder getiBinder() {
        return this.iBinder;
    }

    public void setBinderType(String str) {
        this.mBinderType = str;
    }

    public void setEngineName(String str) {
        this.engineName = str;
    }

    public void setiBinder(IBinder iBinder) {
        this.iBinder = iBinder;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.engineName);
        parcel.writeStrongBinder(this.iBinder);
        parcel.writeString(this.mBinderType);
    }

    public ManagerSessionWrapper(Parcel parcel) {
        this.engineName = parcel.readString();
        this.iBinder = parcel.readStrongBinder();
        this.mBinderType = parcel.readString();
    }
}
