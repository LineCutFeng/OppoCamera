package com.oplus.cast.service.sdk;

import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.aiunit.vision.d65;
import com.oplus.aiunit.vision.kj1;
import java.util.Arrays;

/* loaded from: classes7.dex */
public class DeviceInfo implements Parcelable {
    public static final Parcelable.Creator<DeviceInfo> CREATOR = new a();
    private String mDeviceIp;
    private String mDeviceManufacturer;
    private String mDeviceName;
    private int mDevicePort;
    private String mDeviceType;
    private int mDisplayID;
    private int mDpi;
    private String mRemoteIp;
    private boolean mSupportContext;
    private boolean mSupportMirror;
    private String mUid;

    /* loaded from: classes7.dex */
    public class a implements Parcelable.Creator<DeviceInfo> {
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
        this.mRemoteIp = null;
        this.mDevicePort = -1;
        this.mDeviceManufacturer = null;
        this.mSupportMirror = false;
        this.mSupportContext = false;
        this.mUid = null;
        this.mDisplayID = -1;
        this.mDpi = -1;
    }

    public void clear() {
        this.mDeviceName = null;
        this.mDeviceIp = null;
        this.mRemoteIp = null;
        this.mDevicePort = -1;
        this.mDeviceManufacturer = null;
        this.mSupportMirror = false;
        this.mSupportContext = false;
        this.mUid = null;
        this.mDeviceType = null;
        this.mDisplayID = -1;
        this.mDpi = -1;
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
        String str3 = this.mRemoteIp;
        if (str3 != null && !str3.equals(deviceInfo.mRemoteIp)) {
            return false;
        }
        String str4 = this.mDeviceName;
        if (str4 != null && !str4.equals(deviceInfo.mDeviceName)) {
            return false;
        }
        String str5 = this.mDeviceType;
        if (str5 == null || str5.equals(deviceInfo.mDeviceType)) {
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

    public String getDeviceType() {
        return this.mDeviceType;
    }

    public int getDisplayDPI() {
        return this.mDpi;
    }

    public int getDisplayID() {
        return this.mDisplayID;
    }

    public String getRemoteIp() {
        return this.mRemoteIp;
    }

    public String getUid() {
        return this.mUid;
    }

    @Override // java.lang.Object
    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.mUid, this.mDeviceIp, this.mDeviceName, this.mDeviceType});
    }

    public boolean isSupportContext() {
        return this.mSupportContext;
    }

    public boolean isSupportMirror() {
        return this.mSupportMirror;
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

    public void setDeviceType(String str) {
        this.mDeviceType = str;
    }

    public void setDisplayDPI(int i) {
        this.mDpi = i;
    }

    public void setDisplayID(int i) {
        this.mDisplayID = i;
    }

    public void setRemoteIp(String str) {
        this.mRemoteIp = str;
    }

    public void setSupportContext(boolean z) {
        this.mSupportContext = z;
    }

    public void setSupportMirror(boolean z) {
        this.mSupportMirror = z;
    }

    public void setUid(String str) {
        this.mUid = str;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("DeviceInfo{mDeviceName='");
        sb.append(d65.f(this.mDeviceName));
        sb.append("', mDeviceIp='");
        sb.append(d65.f(this.mDeviceIp));
        sb.append("', mRemoteIp='");
        sb.append(d65.f(this.mRemoteIp));
        sb.append("', mDevicePort=");
        sb.append(this.mDevicePort);
        sb.append(", mDeviceManufacturer='");
        sb.append(this.mDeviceManufacturer);
        sb.append("', mSupportMirror=");
        sb.append(this.mSupportMirror);
        sb.append(", mSupportContext=");
        sb.append(this.mSupportContext);
        sb.append(", mUid='");
        sb.append(d65.f(this.mUid));
        sb.append("', mDeviceType='");
        sb.append(this.mDeviceType);
        sb.append("', mDisplayID=");
        sb.append(this.mDisplayID);
        sb.append("', mDpi=");
        return kj1.a(sb, this.mDpi, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mDeviceName);
        parcel.writeString(this.mDeviceIp);
        parcel.writeString(this.mRemoteIp);
        parcel.writeInt(this.mDevicePort);
        parcel.writeString(this.mDeviceManufacturer);
        parcel.writeByte(this.mSupportMirror ? (byte) 1 : 0);
        parcel.writeByte(this.mSupportContext ? (byte) 1 : 0);
        parcel.writeString(this.mUid);
        parcel.writeString(this.mDeviceType);
        parcel.writeInt(this.mDisplayID);
        parcel.writeInt(this.mDpi);
    }

    public DeviceInfo(Parcel parcel) {
        this.mDeviceName = null;
        this.mDeviceIp = null;
        this.mRemoteIp = null;
        this.mDevicePort = -1;
        this.mDeviceManufacturer = null;
        boolean z = false;
        this.mSupportMirror = false;
        this.mSupportContext = false;
        this.mUid = null;
        this.mDisplayID = -1;
        this.mDpi = -1;
        this.mDeviceName = parcel.readString();
        this.mDeviceIp = parcel.readString();
        this.mRemoteIp = parcel.readString();
        this.mDevicePort = parcel.readInt();
        this.mDeviceManufacturer = parcel.readString();
        this.mSupportMirror = parcel.readByte() != 0;
        this.mSupportContext = parcel.readByte() != 0 ? true : z;
        this.mUid = parcel.readString();
        this.mDeviceType = parcel.readString();
        this.mDisplayID = parcel.readInt();
        this.mDpi = parcel.readInt();
    }
}
