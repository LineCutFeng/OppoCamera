package com.baidu.mshield.rp.e.a;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.utility.d;
import org.json.JSONObject;

/* compiled from: ReportEngine.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public Context f974a;

    public a(Context context) {
        this.f974a = context;
    }

    public boolean a(String str, String str2, String str3) {
        String str4;
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        com.baidu.mshield.b.c.a.b("report from" + str3);
        com.baidu.mshield.b.c.a.b("sj-trigger report" + str);
        try {
            if (!TextUtils.isEmpty(str2)) {
                str4 = "&topic=" + str2;
            } else {
                str4 = null;
            }
            String str5 = com.baidu.mshield.utility.a.f(this.f974a) + "p/1/r";
            com.baidu.mshield.b.c.a.b("sj-trigger report" + str5);
            String a2 = d.a(this.f974a, str5, str, false, false, str4);
            if (TextUtils.isEmpty(a2)) {
                return false;
            }
            if (new JSONObject(a2).getInt("response") == 1) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return true;
        }
    }

    public void a() {
        try {
            JSONObject jSONObject = new JSONObject(d.a(this.f974a, com.baidu.mshield.utility.a.f(this.f974a) + "p/1/rs", false, true)).getJSONObject("c");
            com.baidu.mshield.sharedpreferences.a a2 = com.baidu.mshield.sharedpreferences.a.a(this.f974a);
            int optInt = jSONObject.optInt("n");
            if (optInt > 0) {
                a2.i(optInt);
            }
            int optInt2 = jSONObject.optInt("i");
            if (optInt2 > 0) {
                a2.m(optInt2);
            }
            int optInt3 = jSONObject.optInt("i2");
            if (optInt3 > 0) {
                a2.l(optInt3);
            }
            int optInt4 = jSONObject.optInt("w");
            if (optInt4 > 0) {
                a2.h(optInt4);
            }
            if (jSONObject.optInt("s1") > 0) {
                a2.j(jSONObject.optInt("s1"));
            }
            int optInt5 = jSONObject.optInt("s2");
            if (optInt5 > 0) {
                a2.f(optInt5);
            }
            int optInt6 = jSONObject.optInt("t");
            if (optInt6 > 0) {
                a2.k(optInt6);
            }
            int optInt7 = jSONObject.optInt("l1");
            if (optInt7 > 0) {
                a2.n(optInt7);
            }
            int optInt8 = jSONObject.optInt("l2");
            if (optInt8 > 0) {
                a2.o(optInt8);
            }
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
        }
    }
}
