package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import com.google.common.net.HttpHeaders;
import com.google.gson.annotations.SerializedName;
import com.oplus.gallery.standard_lib.file.utils.a;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditInfoBRData.kt */
@SuppressLint({HttpHeaders.RANGE})
/* loaded from: classes9.dex */
public final class w16 {
    @SerializedName("_data")

    /* renamed from: a  reason: collision with root package name */
    private String f11519a;
    @SerializedName("_original_data")
    private String b;
    @SerializedName("content_edit_data")
    private String c;
    @SerializedName("invalid")
    private Integer d;
    @SerializedName("origin_res_dir")
    private String e;

    public w16(String str, String str2, String str3, Integer num, String str4) {
        this.f11519a = str;
        this.b = str2;
        this.c = str3;
        this.d = num;
        this.e = str4;
    }

    public final String a() {
        return this.c;
    }

    public final String b() {
        return this.f11519a;
    }

    public final Integer c() {
        return this.d;
    }

    public final String d() {
        return this.e;
    }

    public final String e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w16)) {
            return false;
        }
        w16 w16 = (w16) obj;
        if (Intrinsics.areEqual(this.f11519a, w16.f11519a) && Intrinsics.areEqual(this.b, w16.b) && Intrinsics.areEqual(this.c, w16.c) && Intrinsics.areEqual(this.d, w16.d) && Intrinsics.areEqual(this.e, w16.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        String str = this.f11519a;
        int i5 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i6 = i * 31;
        String str2 = this.b;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int i7 = (i6 + i2) * 31;
        String str3 = this.c;
        if (str3 == null) {
            i3 = 0;
        } else {
            i3 = str3.hashCode();
        }
        int i8 = (i7 + i3) * 31;
        Integer num = this.d;
        if (num == null) {
            i4 = 0;
        } else {
            i4 = num.hashCode();
        }
        int i9 = (i8 + i4) * 31;
        String str4 = this.e;
        if (str4 != null) {
            i5 = str4.hashCode();
        }
        return i9 + i5;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[data=");
        sb.append(a.m(this.f11519a));
        sb.append(",originalData=");
        sb.append(a.m(this.b));
        sb.append(",contentEditData=");
        sb.append(a.m(this.c));
        sb.append(",invalid=");
        sb.append(this.d);
        sb.append(",originResDir=");
        return q15.a(sb, this.e, ']');
    }

    public w16() {
        this(null, null, null, 0, null);
    }
}
