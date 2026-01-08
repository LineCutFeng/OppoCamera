package com.appaac.haptic.sync;

import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.aiunit.vision.vco;

/* loaded from: classes.dex */
public class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new vco();

    /* renamed from: a  reason: collision with root package name */
    public String f481a;
    public int b;
    public int c;

    public b(Parcel parcel) {
        this.f481a = parcel.readString();
        this.b = parcel.readInt();
        this.c = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Object
    public String toString() {
        return "loop='" + this.b + "',interval='" + this.c + "'," + this.f481a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f481a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
    }

    public b(String str, int i, int i2) {
        this.f481a = str;
        this.b = i;
        this.c = i2;
    }
}
