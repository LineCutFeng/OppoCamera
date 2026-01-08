package com.coloros.contacts.common;

import android.os.Parcel;
import com.oplus.aiunit.vision.a58;
import com.oplus.tblplayer.misc.MediaInfo;

/* loaded from: classes5.dex */
public class CommonInfo implements ItemType {
    private a58 mFormatInformation;
    private int mType;

    public CommonInfo(int i) {
        setType(i);
        setFormatInformation(null);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.coloros.contacts.common.ItemType
    public a58 getFormatInformation() {
        return null;
    }

    @Override // com.coloros.contacts.common.ItemType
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

    @Override // com.coloros.contacts.common.ItemType, java.lang.Object
    public String toString() {
        getFormatInformation();
        return MediaInfo.RENDERER_TYPE_UNKNOWN;
    }

    @Override // com.coloros.contacts.common.ItemType
    public void setFormatInformation(a58 a58) {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
    }
}
