package com.oplus.linker.api;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.cic;
import java.util.Objects;

/* loaded from: classes11.dex */
public class DisplayDevice implements Parcelable {
    public static final Parcelable.Creator<DisplayDevice> CREATOR = new a();
    private int mAbility;
    private String mBtAddress;
    private int mConnectType;
    private String mDeviceId;
    private String mDeviceType;
    private String mIpAddress;
    private int mIpPort;
    private boolean mIsLastConnected;
    private String mName;
    private String mSsid;
    private String mTag;
    private String mUuid;
    private String mWifiMacAddress;

    /* loaded from: classes11.dex */
    public class a implements Parcelable.Creator<DisplayDevice> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final DisplayDevice createFromParcel(Parcel parcel) {
            return new DisplayDevice(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final DisplayDevice[] newArray(int i) {
            return new DisplayDevice[i];
        }
    }

    public DisplayDevice(Parcel parcel) {
        this.mDeviceId = null;
        boolean z = false;
        this.mIpPort = 0;
        this.mTag = null;
        this.mSsid = null;
        this.mUuid = parcel.readString();
        this.mWifiMacAddress = parcel.readString();
        this.mBtAddress = parcel.readString();
        this.mIpAddress = parcel.readString();
        this.mName = parcel.readString();
        this.mDeviceType = parcel.readString();
        this.mDeviceId = parcel.readString();
        this.mIpPort = parcel.readInt();
        this.mIsLastConnected = parcel.readByte() != 0 ? true : z;
        this.mTag = parcel.readString();
        this.mSsid = parcel.readString();
        this.mAbility = parcel.readInt();
        this.mConnectType = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Object
    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof DisplayDevice) || !TextUtils.equals(((DisplayDevice) obj).getUuid(), getUuid())) {
            return false;
        }
        return true;
    }

    public int getAbility() {
        return this.mAbility;
    }

    public int getConnectType() {
        return this.mConnectType;
    }

    public String getDeviceType() {
        return this.mDeviceType;
    }

    public String getName() {
        return this.mName;
    }

    public String getUuid() {
        return this.mUuid;
    }

    public String getWifiMacAddress() {
        return this.mWifiMacAddress;
    }

    public String getmBtAddress() {
        return this.mBtAddress;
    }

    public String getmDeviceId() {
        return this.mDeviceId;
    }

    public String getmIpAddress() {
        return this.mIpAddress;
    }

    public int getmIpPort() {
        return this.mIpPort;
    }

    public String getmSsid() {
        return this.mSsid;
    }

    public String getmTag() {
        return this.mTag;
    }

    @Override // java.lang.Object
    public int hashCode() {
        return Objects.hash(this.mUuid, this.mWifiMacAddress, this.mName, Boolean.valueOf(this.mIsLastConnected));
    }

    public boolean isLastConnected() {
        return this.mIsLastConnected;
    }

    public void setAbility(int i) {
        this.mAbility = i;
    }

    public void setConnectType(int i) {
        this.mConnectType = i;
    }

    public void setDeviceType(String str) {
        this.mDeviceType = str;
    }

    public void setIsLastConnected(boolean z) {
        this.mIsLastConnected = z;
    }

    public void setName(String str) {
        this.mName = str;
    }

    public void setUuid(String str) {
        this.mUuid = str;
    }

    public void setWifiMacAddress(String str) {
        this.mWifiMacAddress = str;
    }

    public void setmSsid(String str) {
        this.mSsid = str;
    }

    public void setmTag(String str) {
        this.mTag = str;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("DisplayDevice{mUuid='");
        sb.append(this.mUuid);
        sb.append("', mWifiMacAddress='");
        sb.append(this.mWifiMacAddress);
        sb.append("', mBtAddress='");
        sb.append(this.mBtAddress);
        sb.append("', mIpAddress='");
        sb.append(this.mIpAddress);
        sb.append("', mName='");
        sb.append(this.mName);
        sb.append("', mDeviceType='");
        sb.append(this.mDeviceType);
        sb.append("', mDeviceId=");
        sb.append(this.mDeviceId);
        sb.append(", mIpPort=");
        sb.append(this.mIpPort);
        sb.append(", mIsLastConnected=");
        sb.append(this.mIsLastConnected);
        sb.append(", mTag='");
        sb.append(this.mTag);
        sb.append("', mSsid='");
        sb.append(this.mSsid);
        sb.append("', mAbility='");
        sb.append(this.mAbility);
        sb.append("', mConnectType='");
        return cic.a(sb, this.mConnectType, "'}");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mUuid);
        parcel.writeString(this.mWifiMacAddress);
        parcel.writeString(this.mBtAddress);
        parcel.writeString(this.mIpAddress);
        parcel.writeString(this.mName);
        parcel.writeString(this.mDeviceType);
        parcel.writeString(this.mDeviceId);
        parcel.writeInt(this.mIpPort);
        parcel.writeByte(this.mIsLastConnected ? (byte) 1 : 0);
        parcel.writeString(this.mTag);
        parcel.writeString(this.mSsid);
        parcel.writeInt(this.mAbility);
        parcel.writeInt(this.mConnectType);
    }

    public DisplayDevice(String str, String str2, String str3, String str4, String str5, int i, String str6, String str7, Boolean bool, String str8, String str9, int i2, int i3) {
        this.mIpPort = 0;
        this.mTag = null;
        this.mSsid = null;
        this.mUuid = str;
        this.mWifiMacAddress = str2;
        this.mBtAddress = str3;
        this.mIpAddress = str4;
        this.mDeviceId = str5;
        this.mName = str6;
        this.mDeviceType = str7;
        this.mIsLastConnected = bool.booleanValue();
        this.mIpPort = i;
        this.mTag = str8;
        this.mSsid = str9;
        this.mAbility = i2;
        this.mConnectType = i3;
    }
}
