package com.oplus.aiunit.vision;

import android.location.Location;
import androidx.annotation.NonNull;

/* compiled from: WatermarkAddressBean.java */
/* loaded from: classes11.dex */
public final class con {

    /* renamed from: a  reason: collision with root package name */
    public String f2932a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public Location i;

    public con(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Location location) {
        this.b = str;
        this.f2932a = str2;
        this.d = str3;
        this.c = str4;
        this.f = str5;
        this.e = str6;
        this.g = str7;
        this.h = str8;
        this.i = location;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof con) {
            return toString().equals(((con) obj).toString());
        }
        return false;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    @NonNull
    public final String toString() {
        return this.g + "_" + this.f + "_" + this.e + "_" + this.d + "_" + this.c + "_" + this.b + "_" + this.f2932a + "_" + this.h + "_" + this.i + "_";
    }
}
