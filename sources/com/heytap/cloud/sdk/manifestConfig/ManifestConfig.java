package com.heytap.cloud.sdk.manifestConfig;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
public class ManifestConfig implements Parcelable {
    public static final Parcelable.Creator<ManifestConfig> CREATOR = new a();
    private String className;
    private boolean confirm;
    private boolean hasFile;
    private boolean hasSmallBinaryFiles;
    private String mainModule;
    private String moduleName;
    private String packageName;
    private int sdkVersion;

    /* loaded from: classes6.dex */
    public static class a implements Parcelable.Creator<ManifestConfig> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final ManifestConfig createFromParcel(Parcel parcel) {
            return new ManifestConfig(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final ManifestConfig[] newArray(int i) {
            return new ManifestConfig[i];
        }
    }

    public ManifestConfig() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getClassName() {
        return this.className;
    }

    public String getMainModule() {
        return this.mainModule;
    }

    public String getModuleName() {
        return this.moduleName;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public int getSdkVersion() {
        return this.sdkVersion;
    }

    public boolean isConfirm() {
        return this.confirm;
    }

    public boolean isHasFile() {
        return this.hasFile;
    }

    public boolean isHasSmallBinaryFiles() {
        return this.hasSmallBinaryFiles;
    }

    public void setClassName(String str) {
        this.className = str;
    }

    public void setConfirm(boolean z) {
        this.confirm = z;
    }

    public void setHasFile(boolean z) {
        this.hasFile = z;
    }

    public void setHasSmallBinaryFiles(boolean z) {
        this.hasSmallBinaryFiles = z;
    }

    public void setMainModule(String str) {
        this.mainModule = str;
    }

    public void setModuleName(String str) {
        this.moduleName = str;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setSdkVersion(int i) {
        this.sdkVersion = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.moduleName);
        parcel.writeString(this.packageName);
        parcel.writeString(this.className);
        parcel.writeString(this.mainModule);
        parcel.writeByte(this.hasFile ? (byte) 1 : 0);
        parcel.writeByte(this.hasSmallBinaryFiles ? (byte) 1 : 0);
        parcel.writeInt(this.sdkVersion);
        parcel.writeByte(this.confirm ? (byte) 1 : 0);
    }

    public ManifestConfig(Parcel parcel) {
        this.moduleName = parcel.readString();
        this.packageName = parcel.readString();
        this.className = parcel.readString();
        this.mainModule = parcel.readString();
        boolean z = true;
        this.hasFile = parcel.readByte() != 0;
        this.hasSmallBinaryFiles = parcel.readByte() != 0;
        this.sdkVersion = parcel.readInt();
        this.confirm = parcel.readByte() == 0 ? false : z;
    }
}
