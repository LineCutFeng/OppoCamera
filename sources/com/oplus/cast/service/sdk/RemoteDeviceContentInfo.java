package com.oplus.cast.service.sdk;

import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.aiunit.vision.c21;
import java.util.Objects;

/* loaded from: classes7.dex */
public class RemoteDeviceContentInfo implements Parcelable {
    public static final Parcelable.Creator<RemoteDeviceContentInfo> CREATOR = new a();
    private boolean mCanInstallCustomizedVer;
    private String mDeviceName;
    private String mHwVersion;
    private String mLocalAddress;
    private String mManufacturer;
    private String mModel;
    private boolean mSupportProprietary;
    private String mSwVersion;
    private String mUuid;

    /* loaded from: classes7.dex */
    public class a implements Parcelable.Creator<RemoteDeviceContentInfo> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final RemoteDeviceContentInfo createFromParcel(Parcel parcel) {
            return new RemoteDeviceContentInfo(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final RemoteDeviceContentInfo[] newArray(int i) {
            return new RemoteDeviceContentInfo[i];
        }
    }

    public RemoteDeviceContentInfo() {
        this.mManufacturer = null;
        this.mModel = null;
        this.mHwVersion = null;
        this.mSwVersion = null;
        this.mUuid = null;
        this.mLocalAddress = null;
        this.mDeviceName = null;
        this.mSupportProprietary = false;
        this.mCanInstallCustomizedVer = false;
    }

    public void clear() {
        this.mManufacturer = null;
        this.mModel = null;
        this.mHwVersion = null;
        this.mSwVersion = null;
        this.mUuid = null;
        this.mLocalAddress = null;
        this.mDeviceName = null;
        this.mSupportProprietary = false;
        this.mCanInstallCustomizedVer = false;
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
        RemoteDeviceContentInfo remoteDeviceContentInfo = (RemoteDeviceContentInfo) obj;
        String str = this.mManufacturer;
        if (str != null && !str.equals(remoteDeviceContentInfo.mManufacturer)) {
            return false;
        }
        String str2 = this.mModel;
        if (str2 != null && !str2.equals(remoteDeviceContentInfo.mModel)) {
            return false;
        }
        String str3 = this.mHwVersion;
        if (str3 != null && !str3.equals(remoteDeviceContentInfo.mHwVersion)) {
            return false;
        }
        String str4 = this.mSwVersion;
        if (str4 != null && !str4.equals(remoteDeviceContentInfo.mSwVersion)) {
            return false;
        }
        String str5 = this.mUuid;
        if (str5 != null && !str5.equals(remoteDeviceContentInfo.mUuid)) {
            return false;
        }
        String str6 = this.mLocalAddress;
        if (str6 != null && !str6.equals(remoteDeviceContentInfo.mLocalAddress)) {
            return false;
        }
        String str7 = this.mDeviceName;
        if ((str7 == null || str7.equals(remoteDeviceContentInfo.mDeviceName)) && this.mSupportProprietary == remoteDeviceContentInfo.mSupportProprietary && this.mCanInstallCustomizedVer == remoteDeviceContentInfo.mCanInstallCustomizedVer) {
            return true;
        }
        return false;
    }

    public boolean getCanInstallCustomizedVer() {
        return this.mCanInstallCustomizedVer;
    }

    public String getDeviceName() {
        return this.mDeviceName;
    }

    public String getHwVersion() {
        return this.mHwVersion;
    }

    public String getLocalAddress() {
        return this.mLocalAddress;
    }

    public String getManufacturer() {
        return this.mManufacturer;
    }

    public String getModel() {
        return this.mModel;
    }

    public boolean getSupportProprietary() {
        return this.mSupportProprietary;
    }

    public String getSwVersion() {
        return this.mSwVersion;
    }

    public String getUuid() {
        return this.mUuid;
    }

    @Override // java.lang.Object
    public int hashCode() {
        return Objects.hash(this.mManufacturer, this.mModel, this.mHwVersion, this.mSwVersion, this.mUuid, this.mLocalAddress, this.mDeviceName, Boolean.valueOf(this.mSupportProprietary), Boolean.valueOf(this.mCanInstallCustomizedVer));
    }

    public void setCanInstallCustomizedVer(boolean z) {
        this.mCanInstallCustomizedVer = z;
    }

    public void setDeviceName(String str) {
        this.mDeviceName = str;
    }

    public void setHwVersion(String str) {
        this.mHwVersion = str;
    }

    public void setLocalAddress(String str) {
        this.mLocalAddress = str;
    }

    public void setManufacturer(String str) {
        this.mManufacturer = str;
    }

    public void setModel(String str) {
        this.mModel = str;
    }

    public void setSupportProprietary(boolean z) {
        this.mSupportProprietary = z;
    }

    public void setSwVersion(String str) {
        this.mSwVersion = str;
    }

    public void setUuid(String str) {
        this.mUuid = str;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("DeviceContentInfo {mManufacturer='");
        sb.append(this.mManufacturer);
        sb.append("', mModel='");
        sb.append(this.mModel);
        sb.append("', mHwVersion='");
        sb.append(this.mHwVersion);
        sb.append("', mSwVersion='");
        sb.append(this.mSwVersion);
        sb.append("', mUuid='");
        sb.append(this.mUuid);
        sb.append("', mLocalAddress='");
        sb.append(this.mLocalAddress);
        sb.append("', mDeviceName='");
        sb.append(this.mDeviceName);
        sb.append("', mSupportProprietary='");
        sb.append(this.mSupportProprietary);
        sb.append("', mCanInstallCustomizedVer='");
        return c21.b(sb, this.mCanInstallCustomizedVer, "'}");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mManufacturer);
        parcel.writeString(this.mModel);
        parcel.writeString(this.mHwVersion);
        parcel.writeString(this.mSwVersion);
        parcel.writeString(this.mUuid);
        parcel.writeString(this.mLocalAddress);
        parcel.writeString(this.mDeviceName);
        parcel.writeByte(this.mSupportProprietary ? (byte) 1 : 0);
        parcel.writeByte(this.mCanInstallCustomizedVer ? (byte) 1 : 0);
    }

    public RemoteDeviceContentInfo(Parcel parcel) {
        this.mManufacturer = null;
        this.mModel = null;
        this.mHwVersion = null;
        this.mSwVersion = null;
        this.mUuid = null;
        this.mLocalAddress = null;
        this.mDeviceName = null;
        boolean z = false;
        this.mSupportProprietary = false;
        this.mCanInstallCustomizedVer = false;
        this.mManufacturer = parcel.readString();
        this.mModel = parcel.readString();
        this.mHwVersion = parcel.readString();
        this.mSwVersion = parcel.readString();
        this.mUuid = parcel.readString();
        this.mLocalAddress = parcel.readString();
        this.mDeviceName = parcel.readString();
        this.mSupportProprietary = parcel.readByte() != 0;
        this.mCanInstallCustomizedVer = parcel.readByte() != 0 ? true : z;
    }
}
