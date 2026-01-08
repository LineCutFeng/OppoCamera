package com.heytap.cloudkit.libsync.cloudswitch.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.heytap.cloudkit.libsync.bean.CloudDeviceType;
import com.oplus.aiunit.vision.mu7;

@Keep
/* loaded from: classes6.dex */
public class SyncSwitchOpenDeviceInfo implements Parcelable {
    public static final Parcelable.Creator<SyncSwitchOpenDeviceInfo> CREATOR = new Parcelable.Creator<SyncSwitchOpenDeviceInfo>() { // from class: com.heytap.cloudkit.libsync.cloudswitch.bean.SyncSwitchOpenDeviceInfo.1
        @Override // android.os.Parcelable.Creator
        public SyncSwitchOpenDeviceInfo createFromParcel(Parcel parcel) {
            return new SyncSwitchOpenDeviceInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public SyncSwitchOpenDeviceInfo[] newArray(int i) {
            return new SyncSwitchOpenDeviceInfo[i];
        }
    };
    private boolean currentDevice;
    private String deviceModel;
    private int deviceType;
    private long switchUpdateTime;

    public SyncSwitchOpenDeviceInfo(Parcel parcel) {
        boolean z;
        this.deviceType = parcel.readInt();
        this.deviceModel = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.currentDevice = z;
        this.switchUpdateTime = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CloudDeviceType getCloudDeviceType() {
        return CloudDeviceType.getDeviceType(this.deviceType);
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public int getDeviceType() {
        return this.deviceType;
    }

    public long getSwitchUpdateTime() {
        return this.switchUpdateTime;
    }

    public boolean isCurrentDevice() {
        return this.currentDevice;
    }

    public void setCurrentDevice(boolean z) {
        this.currentDevice = z;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public void setDeviceType(int i) {
        this.deviceType = i;
    }

    public void setSwitchUpdateTime(long j) {
        this.switchUpdateTime = j;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("SyncSwitchOpenDeviceInfo{deviceType=");
        sb.append(this.deviceType);
        sb.append(", deviceModel='");
        sb.append(this.deviceModel);
        sb.append("', currentDevice=");
        sb.append(this.currentDevice);
        sb.append(", switchUpdateTime=");
        return mu7.a(sb, this.switchUpdateTime, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        parcel.writeInt(this.deviceType);
        parcel.writeString(this.deviceModel);
        parcel.writeByte(this.currentDevice ? (byte) 1 : 0);
        parcel.writeLong(this.switchUpdateTime);
    }
}
