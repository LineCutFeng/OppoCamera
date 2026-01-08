package com.baidu.mapapi.model;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class ParcelItem implements Parcelable {
    public static final Parcelable.Creator<ParcelItem> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private Bundle f765a;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Bundle getBundle() {
        return this.f765a;
    }

    public void setBundle(Bundle bundle) {
        this.f765a = bundle;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(this.f765a);
    }

    /* loaded from: classes.dex */
    public static class a implements Parcelable.Creator<ParcelItem> {
        /* renamed from: a */
        public ParcelItem createFromParcel(Parcel parcel) {
            ParcelItem parcelItem = new ParcelItem();
            parcelItem.setBundle(parcel.readBundle());
            return parcelItem;
        }

        /* renamed from: a */
        public ParcelItem[] newArray(int i) {
            return new ParcelItem[i];
        }
    }
}
