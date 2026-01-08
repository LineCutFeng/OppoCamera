package com.oplus.cast.service.sdk;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.aiunit.vision.vdo;

/* loaded from: classes7.dex */
public class CastModeFlagInfo implements Parcelable {
    public static final Parcelable.Creator<CastModeFlagInfo> CREATOR = new a();
    public static final int FLAG_MASK = 65535;
    public static final int FLAG_POWER_SAVE = 1;
    public static final int FLAG_PRIVACY_PROTECTION = 16;
    public static final int MODE_MASK = -65536;
    public static final int MODE_MIRROR_CAST = 16777216;
    public static final int MODE_SINGLE_APP_CAST = 33554432;
    public String callbackMethod;
    public int castFlag;
    public int castMode;
    public ComponentName cpnName;
    public Bundle extension;
    public int height;
    public String pkgName;
    public int stackId;
    public int taskId;
    public int width;
    public boolean windowShown;

    /* loaded from: classes7.dex */
    public class a implements Parcelable.Creator<CastModeFlagInfo> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final CastModeFlagInfo createFromParcel(Parcel parcel) {
            return new CastModeFlagInfo(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final CastModeFlagInfo[] newArray(int i) {
            return new CastModeFlagInfo[i];
        }
    }

    public CastModeFlagInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCallbackMethod() {
        return this.callbackMethod;
    }

    public int getCastFlag() {
        return this.castFlag;
    }

    public int getCastMode() {
        return this.castMode;
    }

    public ComponentName getCpnName() {
        return this.cpnName;
    }

    public Bundle getExtension() {
        return this.extension;
    }

    public int getHeight() {
        return this.height;
    }

    public String getPkgName() {
        return this.pkgName;
    }

    public int getStackId() {
        return this.stackId;
    }

    public int getTaskId() {
        return this.taskId;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isWindowShown() {
        return this.windowShown;
    }

    public void setCallbackMethod(String str) {
        this.callbackMethod = str;
    }

    public void setCastFlag(int i) {
        this.castFlag = i;
    }

    public void setCastMode(int i) {
        this.castMode = i;
    }

    public void setCpnName(ComponentName componentName) {
        this.cpnName = componentName;
    }

    public void setExtension(Bundle bundle) {
        this.extension = bundle;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setPkgName(String str) {
        this.pkgName = str;
    }

    public void setStackId(int i) {
        this.stackId = i;
    }

    public void setTaskId(int i) {
        this.taskId = i;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public void setWindowShown(boolean z) {
        this.windowShown = z;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("CastModeFlagInfo{pkgName='");
        sb.append(this.pkgName);
        sb.append("', cpnName=");
        sb.append(this.cpnName);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", taskId=");
        sb.append(this.taskId);
        sb.append(", stackId=");
        sb.append(this.stackId);
        sb.append(", extension=");
        sb.append(this.extension);
        sb.append(", windowShown=");
        sb.append(this.windowShown);
        sb.append(", castMode=");
        sb.append(this.castMode);
        sb.append(", castFlag=");
        sb.append(this.castFlag);
        sb.append(", callbackMethod='");
        return vdo.a(sb, this.callbackMethod, "'}");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.pkgName);
        parcel.writeParcelable(this.cpnName, i);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeInt(this.taskId);
        parcel.writeInt(this.stackId);
        parcel.writeBundle(this.extension);
        parcel.writeBoolean(this.windowShown);
        parcel.writeInt(this.castMode);
        parcel.writeInt(this.castFlag);
        parcel.writeString(this.callbackMethod);
    }

    public CastModeFlagInfo(Parcel parcel) {
        this.pkgName = parcel.readString();
        this.cpnName = (ComponentName) parcel.readParcelable(ComponentName.class.getClassLoader());
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        this.taskId = parcel.readInt();
        this.stackId = parcel.readInt();
        this.extension = parcel.readBundle(Bundle.class.getClassLoader());
        this.windowShown = parcel.readBoolean();
        this.castMode = parcel.readInt();
        this.castFlag = parcel.readInt();
        this.callbackMethod = parcel.readString();
    }
}
