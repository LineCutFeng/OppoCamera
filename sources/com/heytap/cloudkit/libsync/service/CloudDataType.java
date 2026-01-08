package com.heytap.cloudkit.libsync.service;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.vdo;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.Objects;

/* loaded from: classes6.dex */
public class CloudDataType implements Parcelable {
    private String type;
    public static final CloudDataType PRIVATE = new CloudDataType("private");
    public static final CloudDataType PUBLIC = new CloudDataType("public");
    public static final CloudDataType SHARE = new CloudDataType("share");
    public static final CloudDataType CK_SPECIAL = new CloudDataType("ck_special");
    public static final Parcelable.Creator<CloudDataType> CREATOR = new Parcelable.Creator<CloudDataType>() { // from class: com.heytap.cloudkit.libsync.service.CloudDataType.1
        @Override // android.os.Parcelable.Creator
        public CloudDataType createFromParcel(Parcel parcel) {
            return new CloudDataType(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public CloudDataType[] newArray(int i) {
            return new CloudDataType[i];
        }
    };

    /* loaded from: classes6.dex */
    public interface CloudDataTypeAction {
        void forEach(CloudDataType cloudDataType);
    }

    private CloudDataType(String str) {
        this.type = str;
    }

    public static void forEach(CloudDataTypeAction cloudDataTypeAction) {
        cloudDataTypeAction.forEach(PRIVATE);
        cloudDataTypeAction.forEach(PUBLIC);
    }

    public static CloudDataType get(String str) {
        CloudDataType cloudDataType = PRIVATE;
        if (cloudDataType.type.equals(str)) {
            return cloudDataType;
        }
        CloudDataType cloudDataType2 = PUBLIC;
        if (cloudDataType2.type.equals(str)) {
            return cloudDataType2;
        }
        CloudDataType cloudDataType3 = SHARE;
        if (cloudDataType3.type.equals(str)) {
            return cloudDataType3;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equals(getType(), ((CloudDataType) obj).getType());
    }

    public String getType() {
        return this.type;
    }

    @Override // java.lang.Object
    public int hashCode() {
        return Objects.hash(getType());
    }

    public void readFromParcel(Parcel parcel) {
        this.type = parcel.readString();
    }

    @Override // java.lang.Object
    @NonNull
    public String toString() {
        return vdo.a(new StringBuilder(" CloudDataType:"), this.type, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.type);
    }

    public CloudDataType(Parcel parcel) {
        this.type = parcel.readString();
    }
}
