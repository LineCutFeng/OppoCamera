package com.oplus.synergy.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.aiunit.vision.mu7;

/* loaded from: classes9.dex */
public class SynergyRequest implements Parcelable {
    public static final Parcelable.Creator<SynergyRequest> CREATOR = new a();
    private long requestType;
    private long requestTypeExtra;

    /* loaded from: classes9.dex */
    public class a implements Parcelable.Creator<SynergyRequest> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final SynergyRequest createFromParcel(Parcel parcel) {
            return new SynergyRequest(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final SynergyRequest[] newArray(int i) {
            return new SynergyRequest[i];
        }
    }

    public SynergyRequest() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getRequestType() {
        return this.requestType;
    }

    public long getRequestTypeExtra() {
        return this.requestTypeExtra;
    }

    public void setRequestType(long j) {
        this.requestType = j;
    }

    public void setRequestTypeExtra(long j) {
        this.requestTypeExtra = j;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("SynergyRequest{requestType=");
        sb.append(this.requestType);
        sb.append(", requestTypeExtra=");
        return mu7.a(sb, this.requestTypeExtra, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.requestType);
        parcel.writeLong(this.requestTypeExtra);
    }

    public SynergyRequest(Parcel parcel) {
        this.requestType = parcel.readLong();
        this.requestTypeExtra = parcel.readLong();
    }
}
