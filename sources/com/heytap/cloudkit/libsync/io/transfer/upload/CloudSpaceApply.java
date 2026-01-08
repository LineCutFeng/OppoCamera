package com.heytap.cloudkit.libsync.io.transfer.upload;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.oplus.aiunit.vision.lg2;

@Keep
/* loaded from: classes6.dex */
public class CloudSpaceApply implements Parcelable {
    public static final Parcelable.Creator<CloudSpaceApply> CREATOR = new Parcelable.Creator<CloudSpaceApply>() { // from class: com.heytap.cloudkit.libsync.io.transfer.upload.CloudSpaceApply.1
        @Override // android.os.Parcelable.Creator
        public CloudSpaceApply createFromParcel(Parcel parcel) {
            return new CloudSpaceApply(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public CloudSpaceApply[] newArray(int i) {
            return new CloudSpaceApply[i];
        }
    };
    public boolean alert;
    public String applyId;
    public boolean applyResult;
    public long freeSpace;

    public CloudSpaceApply(Parcel parcel) {
        boolean z;
        this.freeSpace = -1;
        boolean z2 = false;
        this.alert = false;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.applyResult = z;
        this.applyId = parcel.readString();
        this.freeSpace = parcel.readLong();
        this.alert = parcel.readByte() != 0 ? true : z2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("CloudSpaceApply{applyResult=");
        sb.append(this.applyResult);
        sb.append(", applyId='");
        sb.append(this.applyId);
        sb.append("', freeSpace=");
        sb.append(this.freeSpace);
        sb.append(", alert=");
        return lg2.c(sb, this.alert, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.applyResult ? (byte) 1 : 0);
        parcel.writeString(this.applyId);
        parcel.writeLong(this.freeSpace);
        parcel.writeByte(this.alert ? (byte) 1 : 0);
    }
}
