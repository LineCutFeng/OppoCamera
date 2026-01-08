package com.heytap.cloudkit.libsync.service;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.mu7;

@Keep
/* loaded from: classes6.dex */
public class CloudSpaceInfo implements Parcelable {
    public static final Parcelable.Creator<CloudSpaceInfo> CREATOR = new Parcelable.Creator<CloudSpaceInfo>() { // from class: com.heytap.cloudkit.libsync.service.CloudSpaceInfo.1
        @Override // android.os.Parcelable.Creator
        public CloudSpaceInfo createFromParcel(Parcel parcel) {
            return new CloudSpaceInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public CloudSpaceInfo[] newArray(int i) {
            return new CloudSpaceInfo[i];
        }
    };
    @SerializedName("availableAmount")
    public long availableAmount;
    @SerializedName("frozenAmount")
    public long frozenAmount;
    @SerializedName("pageType")
    public long pageType;
    @SerializedName("quota")
    public long quota;
    @SerializedName("usedAmount")
    public long usedAmount;

    public CloudSpaceInfo(Parcel parcel) {
        this.quota = parcel.readLong();
        this.usedAmount = parcel.readLong();
        this.frozenAmount = parcel.readLong();
        this.availableAmount = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("CloudSpaceInfo{quota=");
        sb.append(this.quota);
        sb.append(", usedAmount=");
        sb.append(this.usedAmount);
        sb.append(", frozenAmount=");
        sb.append(this.frozenAmount);
        sb.append(", availableAmount=");
        return mu7.a(sb, this.availableAmount, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.quota);
        parcel.writeLong(this.usedAmount);
        parcel.writeLong(this.frozenAmount);
        parcel.writeLong(this.availableAmount);
    }
}
