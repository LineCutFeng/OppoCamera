package com.baidu.mshield.x6.e;

import android.content.Context;
import com.baidu.mshield.b.a.d;
import com.baidu.mshield.b.c.a;
import com.baidu.mshield.x6.b.b;
import com.baidu.mshield.x6.f.f;
import com.baidu.mshield.x6.f.g;
import com.baidu.mshield.x6.f.l;
import org.json.JSONObject;

/* compiled from: HandleOnLineData.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public Context f1019a;
    public g b;
    public b c;
    public int d;

    public c(Context context, int i) {
        this.f1019a = context;
        this.d = i;
        this.b = new g(context, i);
        this.c = new b(this.f1019a);
    }

    public final long a() {
        int i;
        long j = 300000;
        try {
            i = h.d;
        } catch (Throwable th) {
            f.b(th);
        }
        if (!(i == 0 || i == 1 || i == 2)) {
            if ((i < 3 || i >= 10) && i >= 10) {
                j = -1;
            }
            h.d = i + 1;
            return j;
        }
        j = 5000;
        h.d = i + 1;
        return j;
    }

    public void b() {
        JSONObject jSONObject;
        try {
            a.a("report static alive for start");
            JSONObject a2 = this.b.a();
            if (a2 != null) {
                jSONObject = f.a(this.f1019a, a2, g.c, true);
            } else {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("11111", "-1");
                jSONObject = f.a(this.f1019a, jSONObject2, g.c, true);
            }
            a.a("sendJson:" + jSONObject);
        } finally {
            try {
            } finally {
            }
        }
        if (!d.b(this.f1019a)) {
            h.c = false;
            return;
        }
        int a3 = l.a(this.f1019a, jSONObject.toString());
        a.c("result: " + a3);
        if (a3 == 0) {
            this.c.s(f.c());
            this.c.b(true);
            this.c.e(false);
        } else {
            long a4 = a();
            if (d.b(this.f1019a) && a4 > 0) {
                f.b(this.f1019a).a(a4);
            }
        }
    }
}
