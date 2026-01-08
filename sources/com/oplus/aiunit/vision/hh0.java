package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import com.oplus.aiunit.vision.pdb;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlbumOrderInfo.kt */
/* loaded from: classes9.dex */
public final class hh0 extends pdb.a {
    @SerializedName("id")

    /* renamed from: a  reason: collision with root package name */
    private int f5062a;
    @SerializedName("name")
    private final String b;
    @SerializedName("version")
    private final int c = 1;
    @SerializedName("revertible")
    private boolean d = true;
    @SerializedName("itemSort")
    private int e;
    @SerializedName("coverItem")
    private String f;
    @SerializedName(RequestParamConstant.PARAM_KEY_FLAG)
    private int g;

    public hh0(int i, String str, int i2, String str2, int i3) {
        this.f5062a = i;
        this.b = str;
        this.e = i2;
        this.f = str2;
        this.g = i3;
    }

    public final String a() {
        return this.f;
    }

    public final int b() {
        return this.g;
    }

    public final int c() {
        return this.f5062a;
    }

    public final int d() {
        return this.e;
    }

    public final String e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hh0)) {
            return false;
        }
        hh0 hh0 = (hh0) obj;
        if (this.f5062a == hh0.f5062a && Intrinsics.areEqual(this.b, hh0.b) && this.c == hh0.c && this.d == hh0.d && this.e == hh0.e && Intrinsics.areEqual(this.f, hh0.f) && this.g == hh0.g) {
            return true;
        }
        return false;
    }

    public final boolean f() {
        return this.d;
    }

    public final void g(String str) {
        this.f = str;
    }

    public final void h(int i) {
        this.g = i;
    }

    public final int hashCode() {
        int i;
        int hashCode = Integer.hashCode(this.f5062a) * 31;
        String str = this.b;
        int i2 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int a2 = l65.a(this.e, rd5.a(this.d, l65.a(this.c, (hashCode + i) * 31, 31), 31), 31);
        String str2 = this.f;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return Integer.hashCode(this.g) + ((a2 + i2) * 31);
    }

    public final void i(int i) {
        this.f5062a = i;
    }

    public final void j(int i) {
        this.e = i;
    }

    public final void k() {
        this.d = true;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AlbumOrderInfo(id=");
        sb.append(this.f5062a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", version=");
        sb.append(this.c);
        sb.append(", revertible=");
        sb.append(this.d);
        sb.append(", itemSortType=");
        sb.append(this.e);
        sb.append(", coverInfo=");
        sb.append(this.f);
        sb.append(", flag=");
        return kj1.a(sb, this.g, ')');
    }
}
