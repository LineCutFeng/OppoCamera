package com.heytap.cloud.sdk.support;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes6.dex */
public class SupportModule implements Parcelable {
    public static final Parcelable.Creator<SupportModule> CREATOR = new a();
    private static final String TAG = "SupportModule";
    private String extraInfo;
    Map<String, Boolean> funtions;
    private String moduleName;
    private String pkgName;
    private boolean support;

    /* loaded from: classes6.dex */
    public static class a implements Parcelable.Creator<SupportModule> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final SupportModule createFromParcel(Parcel parcel) {
            return new SupportModule(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final SupportModule[] newArray(int i) {
            return new SupportModule[i];
        }
    }

    public /* synthetic */ SupportModule(a aVar) {
        this();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getExtraInfo() {
        return this.extraInfo;
    }

    public Map<String, Boolean> getFuntions() {
        return this.funtions;
    }

    public String getModuleName() {
        return this.moduleName;
    }

    public String getPkgName() {
        return this.pkgName;
    }

    public boolean isSupport() {
        return this.support;
    }

    public void setExtraInfo(String str) {
        this.extraInfo = str;
    }

    public void setFuntions(Map<String, Boolean> map) {
        this.funtions = map;
    }

    public void setModuleName(String str) {
        this.moduleName = str;
    }

    public void setPkgName(String str) {
        this.pkgName = str;
    }

    public void setSupport(boolean z) {
        this.support = z;
    }

    @Override // java.lang.Object
    @NonNull
    public String toString() {
        Set<Map.Entry<String, Boolean>> entrySet;
        StringBuffer stringBuffer = new StringBuffer("pkgName:");
        stringBuffer.append(this.pkgName);
        stringBuffer.append("， moduleName:");
        stringBuffer.append(this.moduleName);
        stringBuffer.append("， support:");
        stringBuffer.append(this.support);
        stringBuffer.append("， extraInfo:");
        stringBuffer.append(this.extraInfo);
        Map<String, Boolean> map = this.funtions;
        if (!(map == null || (entrySet = map.entrySet()) == null)) {
            for (Map.Entry<String, Boolean> entry : entrySet) {
                if (entry != null) {
                    stringBuffer.append("，funtion name: ");
                    stringBuffer.append(entry.getKey());
                    stringBuffer.append(" funtion value");
                    stringBuffer.append(entry.getValue());
                }
            }
        }
        return stringBuffer.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.pkgName);
        parcel.writeString(this.moduleName);
        parcel.writeByte(this.support ? (byte) 1 : 0);
        if (this.funtions == null) {
            this.funtions = new HashMap();
        }
        parcel.writeInt(this.funtions.size());
        if (!this.funtions.isEmpty()) {
            for (Map.Entry<String, Boolean> entry : this.funtions.entrySet()) {
                parcel.writeString(entry.getKey());
                parcel.writeValue(entry.getValue());
            }
        }
        parcel.writeString(this.extraInfo);
    }

    private SupportModule() {
    }

    public SupportModule(Parcel parcel) {
        this.pkgName = parcel.readString();
        this.moduleName = parcel.readString();
        this.support = parcel.readByte() != 0;
        int readInt = parcel.readInt();
        this.funtions = new HashMap(readInt);
        for (int i = 0; i < readInt; i++) {
            this.funtions.put(parcel.readString(), (Boolean) parcel.readValue(Boolean.class.getClassLoader()));
        }
        this.extraInfo = parcel.readString();
    }
}
