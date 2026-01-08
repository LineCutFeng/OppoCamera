package com.oplus.aiunit.vision;

import android.location.Address;
import android.location.Location;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.HashSet;

/* compiled from: CameraAddress.java */
/* loaded from: classes11.dex */
public final class ix2 {

    /* renamed from: a  reason: collision with root package name */
    public String f5666a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public final Location i;

    public ix2(Address address) {
        this.f5666a = "";
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = "";
        this.h = "";
        this.i = null;
        if (address == null) {
            m0c.c("CameraAddress", "CameraAddress, address is null");
            return;
        }
        String countryName = address.getCountryName();
        if (TextUtils.isEmpty(countryName) || !a().contains(countryName)) {
            this.g = countryName;
        }
        String adminArea = address.getAdminArea();
        if (TextUtils.isEmpty(adminArea) || !a().contains(adminArea)) {
            this.f = adminArea;
        }
        String subAdminArea = address.getSubAdminArea();
        if (TextUtils.isEmpty(subAdminArea) || !a().contains(subAdminArea)) {
            this.e = subAdminArea;
        }
        String locality = address.getLocality();
        if (TextUtils.isEmpty(locality) || !a().contains(locality)) {
            this.d = locality;
        }
        String subLocality = address.getSubLocality();
        if (TextUtils.isEmpty(subLocality) || !a().contains(subLocality)) {
            this.c = subLocality;
        }
        String thoroughfare = address.getThoroughfare();
        if (TextUtils.isEmpty(thoroughfare) || !a().contains(thoroughfare)) {
            this.b = thoroughfare;
        }
        String subThoroughfare = address.getSubThoroughfare();
        if (TextUtils.isEmpty(subThoroughfare) || !a().contains(subThoroughfare)) {
            this.f5666a = subThoroughfare;
        }
        this.h = address.getCountryCode();
    }

    public final HashSet<String> a() {
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add(this.f);
        hashSet.add(this.e);
        hashSet.add(this.d);
        hashSet.add(this.c);
        return hashSet;
    }

    public final String b() {
        return this.f + "_" + this.e + "_" + this.d + "_" + this.c + "_" + this.b + "_" + this.f5666a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ix2) {
            return toString().equals(((ix2) obj).toString());
        }
        return false;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    @NonNull
    public final String toString() {
        return this.g + "_" + this.f + "_" + this.e + "_" + this.d + "_" + this.c + "_" + this.b + "_" + this.f5666a + "_" + this.h + "_" + this.i + "_";
    }

    public ix2(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Location location) {
        this.i = null;
        this.b = str;
        this.f5666a = str2;
        this.d = str3;
        this.c = str4;
        this.f = str5;
        this.e = str6;
        this.g = str7;
        this.h = str8;
        this.i = location;
    }
}
