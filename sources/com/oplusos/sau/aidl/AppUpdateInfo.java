package com.oplusos.sau.aidl;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes4.dex */
public class AppUpdateInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = new a();
    private static final int n = 2;
    private static final int o = 4;
    private static final int p = 8;

    /* renamed from: a  reason: collision with root package name */
    public int f16237a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public long h;
    public long i;
    public long j;
    public String k;
    public String l;
    public String m;

    /* loaded from: classes4.dex */
    public class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return new AppUpdateInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new AppUpdateInfo[i];
        }
    }

    public AppUpdateInfo() {
        this.e = -1;
    }

    public boolean a() {
        if ((this.f & 2) != 0) {
            return true;
        }
        return false;
    }

    public boolean b() {
        if ((this.f & 8) != 0) {
            return true;
        }
        return false;
    }

    public boolean c() {
        if ((this.f & 4) != 0) {
            return true;
        }
        return false;
    }

    public void d() {
        this.f |= 8;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void e() {
        this.f |= 2;
    }

    public void f() {
        this.f |= 4;
    }

    @Override // java.lang.Object
    public String toString() {
        return "pkg=" + this.k + ",newVersion=" + this.f16237a + ",verName=" + this.l + ",currentSize=" + this.h + ",totalSize=" + this.i + ",downloadSpeed=" + this.j + ",downloadState=" + this.e + ",stateFlag=" + this.f + ",isAutoDownload=" + this.b + ",isAutoInstall=" + this.c + ",canUseOld=" + this.d + ",description=" + this.m;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.k);
        parcel.writeInt(this.f16237a);
        parcel.writeString(this.l);
        parcel.writeString(this.m);
        parcel.writeLong(this.h);
        parcel.writeLong(this.i);
        parcel.writeLong(this.j);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        parcel.writeInt(this.g);
    }

    public AppUpdateInfo(AppUpdateInfo appUpdateInfo) {
        this.e = -1;
        this.k = appUpdateInfo.k;
        this.f16237a = appUpdateInfo.f16237a;
        this.l = appUpdateInfo.l;
        this.m = appUpdateInfo.m;
        this.h = appUpdateInfo.h;
        this.i = appUpdateInfo.i;
        this.j = appUpdateInfo.j;
        this.b = appUpdateInfo.b;
        this.c = appUpdateInfo.c;
        this.d = appUpdateInfo.d;
        this.e = appUpdateInfo.e;
        this.f = appUpdateInfo.f;
        this.g = appUpdateInfo.g;
    }

    public AppUpdateInfo(Parcel parcel) {
        this.e = -1;
        this.k = parcel.readString();
        this.f16237a = parcel.readInt();
        this.l = parcel.readString();
        this.m = parcel.readString();
        this.h = parcel.readLong();
        this.i = parcel.readLong();
        this.j = parcel.readLong();
        this.b = parcel.readInt();
        this.c = parcel.readInt();
        this.d = parcel.readInt();
        this.e = parcel.readInt();
        this.f = parcel.readInt();
        this.g = parcel.readInt();
    }
}
