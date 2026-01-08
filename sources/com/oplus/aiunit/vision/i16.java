package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorErrorTrackHelper.kt */
/* loaded from: classes10.dex */
public final class i16 {
    @SerializedName("temp")

    /* renamed from: a  reason: collision with root package name */
    private String f5316a;
    @SerializedName("bettary")
    private String b;
    @SerializedName("gmem")
    private String c;
    @SerializedName("availablemem")
    private String d;
    @SerializedName("powermode")
    private String e;

    public i16() {
        this(0);
    }

    public final void a(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.d = str;
    }

    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.b = str;
    }

    public final void c(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.c = str;
    }

    public final void d(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.e = str;
    }

    public final void e(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f5316a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i16)) {
            return false;
        }
        i16 i16 = (i16) obj;
        if (Intrinsics.areEqual(this.f5316a, i16.f5316a) && Intrinsics.areEqual(this.b, i16.b) && Intrinsics.areEqual(this.c, i16.c) && Intrinsics.areEqual(this.d, i16.d) && Intrinsics.areEqual(this.e, i16.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + nl.b(this.d, nl.b(this.c, nl.b(this.b, this.f5316a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EditDeviceInfo(temp=");
        sb.append(this.f5316a);
        sb.append(", bettary=");
        sb.append(this.b);
        sb.append(", gmem=");
        sb.append(this.c);
        sb.append(", availablemem=");
        sb.append(this.d);
        sb.append(", powermode=");
        return q15.a(sb, this.e, ')');
    }

    public i16(int i) {
        Intrinsics.checkNotNullParameter("", "temp");
        Intrinsics.checkNotNullParameter("", "bettary");
        Intrinsics.checkNotNullParameter("", "gmem");
        Intrinsics.checkNotNullParameter("", "availablemem");
        Intrinsics.checkNotNullParameter("", "powermode");
        this.f5316a = "";
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
    }
}
