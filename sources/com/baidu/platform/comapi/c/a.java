package com.baidu.platform.comapi.c;

import com.baidu.platform.comapi.logstatistics.LogStatistics;
import com.client.platform.opensdk.pay.PayResponse;
import org.json.JSONObject;

/* compiled from: UserdataCollect.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static JSONObject f1062a;
    public static a b;
    private LogStatistics c = null;

    public static a a() {
        if (b == null) {
            b = new a();
        }
        if (f1062a == null) {
            f1062a = new JSONObject();
        }
        return b;
    }

    private void b() {
        f1062a = null;
        f1062a = new JSONObject();
    }

    public synchronized boolean a(String str) {
        boolean z;
        if (this.c == null) {
            this.c = LogStatistics.getInstance();
        }
        if (this.c != null) {
            JSONObject jSONObject = f1062a;
            if (jSONObject == null || jSONObject.length() <= 0) {
                z = this.c.a(PayResponse.ERROR_PAY_FAIL, 1, str, (String) null);
            } else {
                z = this.c.a(PayResponse.ERROR_PAY_FAIL, 1, str, f1062a.toString());
            }
            b();
        } else {
            z = false;
        }
        return z;
    }
}
