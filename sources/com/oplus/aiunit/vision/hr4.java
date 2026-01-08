package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: ConnRetry.kt */
/* loaded from: classes6.dex */
public final class hr4 {

    /* renamed from: a  reason: collision with root package name */
    public long f5184a;
    public boolean b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;

    public hr4() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hr4)) {
            return false;
        }
        hr4 hr4 = (hr4) obj;
        if (this.f5184a != hr4.f5184a || this.b != hr4.b || !Intrinsics.areEqual(this.c, hr4.c) || !Intrinsics.areEqual(this.d, hr4.d) || !Intrinsics.areEqual(this.e, hr4.e) || !Intrinsics.areEqual(this.f, hr4.f) || !Intrinsics.areEqual(this.g, hr4.g)) {
            return false;
        }
        hr4.getClass();
        if (Intrinsics.areEqual((Object) null, (Object) null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int hashCode = Long.hashCode(this.f5184a) * 31;
        boolean z = this.b;
        if (z) {
            z = true;
        }
        int i6 = z ? 1 : 0;
        int i7 = z ? 1 : 0;
        int i8 = z ? 1 : 0;
        int i9 = (hashCode + i6) * 31;
        String str = this.c;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i10 = (i9 + i) * 31;
        String str2 = this.d;
        if (str2 != null) {
            i2 = str2.hashCode();
        } else {
            i2 = 0;
        }
        int i11 = (i10 + i2) * 31;
        String str3 = this.e;
        if (str3 != null) {
            i3 = str3.hashCode();
        } else {
            i3 = 0;
        }
        int i12 = (i11 + i3) * 31;
        String str4 = this.f;
        if (str4 != null) {
            i4 = str4.hashCode();
        } else {
            i4 = 0;
        }
        int i13 = (i12 + i4) * 31;
        String str5 = this.g;
        if (str5 != null) {
            i5 = str5.hashCode();
        } else {
            i5 = 0;
        }
        return ((i13 + i5) * 31) + 0;
    }

    public final String toString() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.accumulate("conn_retry_time", String.valueOf(this.f5184a));
        if (!this.b) {
            jSONObject.accumulate("conn_retry_ex_name", this.c);
            jSONObject.accumulate("conn_retry_ex_message", this.d);
            jSONObject.accumulate("conn_retry_ex_cause_name", this.e);
            jSONObject.accumulate("conn_retry_ex_cause_message", this.f);
            jSONObject.accumulate("conn_retry_ex_stage", this.g);
        }
        jSONObject.accumulate("conn_retry_success", String.valueOf(this.b));
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "ob.toString()");
        return jSONObject2;
    }

    public hr4(int i) {
        this.f5184a = 0;
        this.b = true;
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = "";
    }
}
