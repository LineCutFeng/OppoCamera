package com.heytap.cloudkit.libsync.io.transfer.upload.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.oplus.aiunit.vision.vdo;

@Keep
/* loaded from: classes6.dex */
public class CloudApplySucFile implements Parcelable {
    public static final Parcelable.Creator<CloudApplySucFile> CREATOR = new Parcelable.Creator<CloudApplySucFile>() { // from class: com.heytap.cloudkit.libsync.io.transfer.upload.bean.CloudApplySucFile.1
        @Override // android.os.Parcelable.Creator
        public CloudApplySucFile createFromParcel(Parcel parcel) {
            return new CloudApplySucFile(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public CloudApplySucFile[] newArray(int i) {
            return new CloudApplySucFile[i];
        }
    };
    public String checkPayload;
    public String md5;
    public String ocloudId;
    public String size;

    public CloudApplySucFile(Parcel parcel) {
        this.md5 = parcel.readString();
        this.ocloudId = parcel.readString();
        this.size = parcel.readString();
        this.checkPayload = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("CloudApplySucFile{md5='");
        sb.append(this.md5);
        sb.append("', ocloudId='");
        sb.append(this.ocloudId);
        sb.append("', size='");
        return vdo.a(sb, this.size, "'}");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.md5);
        parcel.writeString(this.ocloudId);
        parcel.writeString(this.size);
        parcel.writeString(this.checkPayload);
    }
}
