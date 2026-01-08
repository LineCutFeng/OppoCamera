package com.oplus.contacts.common;

import android.os.Parcel;
import com.oplus.aiunit.vision.z48;
import com.oplus.tblplayer.misc.MediaInfo;

/* loaded from: classes7.dex */
public class CommonInfo implements ItemType {
    private z48 mFormatInformation;
    private int mType;

    public CommonInfo(int i) {
        setType(i);
        setFormatInformation(null);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.oplus.contacts.common.ItemType
    public z48 getFormatInformation() {
        return null;
    }

    @Override // com.oplus.contacts.common.ItemType
    public int getType() {
        return this.mType;
    }

    public Object process(Object obj) {
        getFormatInformation();
        return null;
    }

    public void setType(int i) {
        this.mType = i;
    }

    @Override // com.oplus.contacts.common.ItemType, java.lang.Object
    public String toString() {
        getFormatInformation();
        return MediaInfo.RENDERER_TYPE_UNKNOWN;
    }

    @Override // com.oplus.contacts.common.ItemType
    public void setFormatInformation(z48 z48) {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
    }
}
