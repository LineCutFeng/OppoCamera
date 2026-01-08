package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: RetryRquest.kt */
/* loaded from: classes6.dex */
public final class y4j {

    /* renamed from: a  reason: collision with root package name */
    public String f12403a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public long g;
    public int h;
    public final boolean i;

    public y4j() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y4j)) {
            return false;
        }
        y4j y4j = (y4j) obj;
        if (!Intrinsics.areEqual(this.f12403a, y4j.f12403a) || !Intrinsics.areEqual(this.b, y4j.b) || !Intrinsics.areEqual(this.c, y4j.c) || !Intrinsics.areEqual(this.d, y4j.d) || !Intrinsics.areEqual(this.e, y4j.e) || !Intrinsics.areEqual(this.f, y4j.f) || this.g != y4j.g || this.h != y4j.h || this.i != y4j.i) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String str = this.f12403a;
        int i6 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i7 = i * 31;
        String str2 = this.b;
        if (str2 != null) {
            i2 = str2.hashCode();
        } else {
            i2 = 0;
        }
        int i8 = (i7 + i2) * 31;
        String str3 = this.c;
        if (str3 != null) {
            i3 = str3.hashCode();
        } else {
            i3 = 0;
        }
        int i9 = (i8 + i3) * 31;
        String str4 = this.d;
        if (str4 != null) {
            i4 = str4.hashCode();
        } else {
            i4 = 0;
        }
        int i10 = (i9 + i4) * 31;
        String str5 = this.e;
        if (str5 != null) {
            i5 = str5.hashCode();
        } else {
            i5 = 0;
        }
        int i11 = (i10 + i5) * 31;
        String str6 = this.f;
        if (str6 != null) {
            i6 = str6.hashCode();
        }
        int a2 = l65.a(this.h, u8b.a(this.g, (i11 + i6) * 31, 31), 31);
        boolean z = this.i;
        if (z) {
            z = true;
        }
        int i12 = z ? 1 : 0;
        int i13 = z ? 1 : 0;
        int i14 = z ? 1 : 0;
        return a2 + i12;
    }

    public final String toString() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.accumulate("retry_dest_ip", this.f12403a);
        boolean z = this.i;
        if (!z) {
            jSONObject.accumulate("retry_ex_name", this.b);
            jSONObject.accumulate("retry_ex_message", this.c);
            jSONObject.accumulate("retry_ex_cause_name", this.d);
            jSONObject.accumulate("retry_ex_cause_message", this.e);
            jSONObject.accumulate("retry_ex_stage", this.f);
        }
        jSONObject.accumulate("retry_time", String.valueOf(this.g));
        jSONObject.accumulate("conn_count", String.valueOf(this.h));
        jSONObject.accumulate("request_success", String.valueOf(z));
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "ob.toString()");
        return jSONObject2;
    }

    public y4j(int i) {
        this.f12403a = "";
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = 0;
        this.h = 0;
        this.i = true;
    }
}
