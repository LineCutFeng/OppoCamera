package com.oplus.aiunit.vision;

import com.heytap.okhttp.extension.hubble.HubbleEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: ConnInfo.kt */
/* loaded from: classes6.dex */
public final class gr4 {

    /* renamed from: a  reason: collision with root package name */
    public String f4712a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public int f;
    public long g;
    public String h;
    public boolean i;
    public boolean j;
    public final List<hr4> k;
    public boolean l;

    public gr4() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gr4)) {
            return false;
        }
        gr4 gr4 = (gr4) obj;
        if (!Intrinsics.areEqual(this.f4712a, gr4.f4712a) || !Intrinsics.areEqual(this.b, gr4.b) || !Intrinsics.areEqual(this.c, gr4.c) || !Intrinsics.areEqual(this.d, gr4.d) || !Intrinsics.areEqual(this.e, gr4.e) || this.f != gr4.f || this.g != gr4.g || !Intrinsics.areEqual(this.h, gr4.h) || this.i != gr4.i || this.j != gr4.j || !Intrinsics.areEqual(this.k, gr4.k) || this.l != gr4.l) {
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
        int i6;
        String str = this.f4712a;
        int i7 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i8 = i * 31;
        String str2 = this.b;
        if (str2 != null) {
            i2 = str2.hashCode();
        } else {
            i2 = 0;
        }
        int i9 = (i8 + i2) * 31;
        String str3 = this.c;
        if (str3 != null) {
            i3 = str3.hashCode();
        } else {
            i3 = 0;
        }
        int i10 = (i9 + i3) * 31;
        String str4 = this.d;
        if (str4 != null) {
            i4 = str4.hashCode();
        } else {
            i4 = 0;
        }
        int i11 = (i10 + i4) * 31;
        String str5 = this.e;
        if (str5 != null) {
            i5 = str5.hashCode();
        } else {
            i5 = 0;
        }
        int a2 = u8b.a(this.g, l65.a(this.f, (i11 + i5) * 31, 31), 31);
        String str6 = this.h;
        if (str6 != null) {
            i6 = str6.hashCode();
        } else {
            i6 = 0;
        }
        int i12 = (a2 + i6) * 31;
        boolean z = this.i;
        int i13 = 1;
        if (z) {
            z = true;
        }
        int i14 = z ? 1 : 0;
        int i15 = z ? 1 : 0;
        int i16 = z ? 1 : 0;
        int i17 = (i12 + i14) * 31;
        boolean z2 = this.j;
        if (z2) {
            z2 = true;
        }
        int i18 = z2 ? 1 : 0;
        int i19 = z2 ? 1 : 0;
        int i20 = z2 ? 1 : 0;
        int i21 = (i17 + i18) * 31;
        List<hr4> list = this.k;
        if (list != null) {
            i7 = list.hashCode();
        }
        int i22 = (i21 + i7) * 31;
        boolean z3 = this.l;
        if (!z3) {
            i13 = z3 ? 1 : 0;
        }
        return i22 + i13;
    }

    public final String toString() {
        JSONArray jSONArray = new JSONArray();
        List<hr4> list = this.k;
        for (hr4 hr4 : list) {
            hr4.getClass();
            JSONObject jSONObject = new JSONObject();
            jSONObject.accumulate("conn_retry_time", String.valueOf(hr4.f5184a));
            if (!hr4.b) {
                jSONObject.accumulate("conn_retry_ex_name", hr4.c);
                jSONObject.accumulate("conn_retry_ex_message", hr4.d);
                jSONObject.accumulate("conn_retry_ex_cause_name", hr4.e);
                jSONObject.accumulate("conn_retry_ex_cause_message", hr4.f);
                jSONObject.accumulate("conn_retry_ex_stage", hr4.g);
            }
            jSONObject.accumulate("conn_retry_success", String.valueOf(hr4.b));
            hr4.getClass();
            jSONArray.put(jSONObject);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.accumulate(HubbleEntity.COLUMN_DEST_IP, this.f4712a);
        if (!this.l) {
            jSONObject2.accumulate("conn_ex_name", this.b);
            jSONObject2.accumulate("conn_ex_message", this.c);
            jSONObject2.accumulate("conn_ex_cause_name", this.d);
            jSONObject2.accumulate("conn_ex_cause_message", this.e);
        }
        jSONObject2.accumulate("failed_ip_count", String.valueOf(this.f));
        jSONObject2.accumulate("conn_time", String.valueOf(this.g));
        jSONObject2.accumulate("carrier", this.h);
        jSONObject2.accumulate("is_race", String.valueOf(this.i));
        jSONObject2.accumulate("is_reuse", String.valueOf(this.j));
        if (list.size() > 0) {
            jSONObject2.accumulate("conn_retry_list", jSONArray);
        }
        jSONObject2.accumulate("conn_success", String.valueOf(this.l));
        String jSONObject3 = jSONObject2.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject3, "ob.toString()");
        return jSONObject3;
    }

    public gr4(Object obj) {
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNullParameter(arrayList, "conn_retry_list");
        this.f4712a = "";
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = 0;
        this.g = 0;
        this.h = "";
        this.i = false;
        this.j = true;
        this.k = arrayList;
        this.l = false;
    }
}
