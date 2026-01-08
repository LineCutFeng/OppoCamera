package com.heytap.cloudkit.libsync.service;

import android.os.Parcel;
import android.os.Parcelable;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;

/* loaded from: classes6.dex */
public class CloudMetaDataServerCount implements Parcelable {
    public static final Parcelable.Creator<CloudMetaDataServerCount> CREATOR = new Parcelable.Creator<CloudMetaDataServerCount>() { // from class: com.heytap.cloudkit.libsync.service.CloudMetaDataServerCount.1
        @Override // android.os.Parcelable.Creator
        public CloudMetaDataServerCount createFromParcel(Parcel parcel) {
            return new CloudMetaDataServerCount(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public CloudMetaDataServerCount[] newArray(int i) {
            return new CloudMetaDataServerCount[i];
        }
    };
    private CloudKitError error;
    private long metadataServerCount;

    public CloudMetaDataServerCount() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CloudKitError getError() {
        return this.error;
    }

    public long getMetadataServerCount() {
        return this.metadataServerCount;
    }

    public void setError(CloudKitError cloudKitError) {
        this.error = cloudKitError;
    }

    public void setMetadataServerCount(long j) {
        this.metadataServerCount = j;
    }

    @Override // java.lang.Object
    public String toString() {
        return "CloudMetaDataServerCount{metadataServerCount=" + this.metadataServerCount + ", error=" + this.error + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.metadataServerCount);
        parcel.writeParcelable(this.error, i);
    }

    public CloudMetaDataServerCount(long j, CloudKitError cloudKitError) {
        this.metadataServerCount = j;
        this.error = cloudKitError;
    }

    public CloudMetaDataServerCount(Parcel parcel) {
        this.metadataServerCount = parcel.readLong();
        this.error = (CloudKitError) parcel.readParcelable(CloudKitError.class.getClassLoader());
    }
}
