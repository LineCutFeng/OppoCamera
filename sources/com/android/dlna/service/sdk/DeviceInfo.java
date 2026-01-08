package com.android.dlna.service.sdk;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public class DeviceInfo implements Parcelable {
    public static final Parcelable.Creator<DeviceInfo> CREATOR = new a();
    private String mDeviceIp;
    private String mDeviceManufacturer;
    private String mDeviceName;
    private int mDevicePort;
    private boolean mSupportMirror;
    private String mUid;

    /* loaded from: classes.dex */
    public static class a implements Parcelable.Creator<DeviceInfo> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final DeviceInfo createFromParcel(Parcel parcel) {
            return new DeviceInfo(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final DeviceInfo[] newArray(int i) {
            return new DeviceInfo[i];
        }
    }

    public DeviceInfo() {
        this.mDeviceName = null;
        this.mDeviceIp = null;
        this.mDevicePort = -1;
        this.mDeviceManufacturer = null;
        this.mSupportMirror = false;
        this.mUid = null;
    }

    public void clear() {
        this.mDeviceName = null;
        this.mDeviceIp = null;
        this.mDevicePort = -1;
        this.mDeviceManufacturer = null;
        this.mSupportMirror = false;
        this.mUid = null;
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
        DeviceInfo deviceInfo = (DeviceInfo) obj;
        String str = this.mUid;
        if (str != null && !str.equals(deviceInfo.mUid)) {
            return false;
        }
        String str2 = this.mDeviceIp;
        if (str2 != null && !str2.equals(deviceInfo.mDeviceIp)) {
            return false;
        }
        String str3 = this.mDeviceName;
        if (str3 == null || str3.equals(deviceInfo.mDeviceName)) {
            return true;
        }
        return false;
    }

    public String getDeviceIp() {
        return this.mDeviceIp;
    }

    public String getDeviceManufacturer() {
        return this.mDeviceManufacturer;
    }

    public String getDeviceName() {
        return this.mDeviceName;
    }

    public int getDevicePort() {
        return this.mDevicePort;
    }

    public boolean getSupportMirror() {
        return this.mSupportMirror;
    }

    public String getUid() {
        return this.mUid;
    }

    @Override // java.lang.Object
    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.mUid, this.mDeviceIp, this.mDeviceName});
    }

    public void setDeviceIp(String str) {
        this.mDeviceIp = str;
    }

    public void setDeviceManufacturer(String str) {
        this.mDeviceManufacturer = str;
    }

    public void setDeviceName(String str) {
        this.mDeviceName = str;
    }

    public void setDevicePort(int i) {
        this.mDevicePort = i;
    }

    public void setSupportMirror(boolean z) {
        this.mSupportMirror = z;
    }

    public void setUid(String str) {
        this.mUid = str;
    }

    @Override // java.lang.Object
    public String toString() {
        return "deviceName = " + this.mDeviceName + ", ip = " + this.mDeviceIp + ", mUid = " + this.mUid + ", mDeviceManufacturer = " + this.mDeviceManufacturer;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mDeviceName);
        parcel.writeString(this.mDeviceIp);
        parcel.writeInt(this.mDevicePort);
        parcel.writeString(this.mDeviceManufacturer);
        parcel.writeByte(this.mSupportMirror ? (byte) 1 : 0);
        parcel.writeString(this.mUid);
    }

    public DeviceInfo(Parcel parcel) {
        this.mDeviceName = null;
        this.mDeviceIp = null;
        this.mDevicePort = -1;
        this.mDeviceManufacturer = null;
        boolean z = false;
        this.mSupportMirror = false;
        this.mUid = null;
        this.mDeviceName = parcel.readString();
        this.mDeviceIp = parcel.readString();
        this.mDevicePort = parcel.readInt();
        this.mDeviceManufacturer = parcel.readString();
        this.mSupportMirror = parcel.readByte() != 0 ? true : z;
        this.mUid = parcel.readString();
    }
}
