package com.baidu.xclient.gdid;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.b.a.e;
import com.baidu.mshield.b.a.g;
import com.baidu.mshield.b.b.a;
import com.baidu.xclient.gdid.j.c;
import com.baidu.xclient.gdid.j.d;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    public static volatile h f1240a;
    public AtomicBoolean b = new AtomicBoolean(false);

    public static h a() {
        if (f1240a == null) {
            synchronized (h.class) {
                if (f1240a == null) {
                    f1240a = new h();
                }
            }
        }
        return f1240a;
    }

    public final JSONObject a(Context context, StringBuilder sb) {
        try {
            JSONObject jSONObject = new JSONObject();
            String str = d.a().d()[0];
            String str2 = "";
            if (TextUtils.isEmpty(str)) {
                str = str2;
            }
            jSONObject.put("15028", str);
            String a2 = c.a("02018", d.a().c("arid"), sb);
            if (!TextUtils.isEmpty(a2)) {
                str2 = a2;
            }
            jSONObject.put("02018", str2);
            jSONObject.put("15003", a.a(context));
            jSONObject.put("02003", d.a().c("mod"));
            jSONObject.put("02002", com.baidu.xclient.gdid.jni.c.a(context).f());
            String b = g.b(context);
            String c = g.c(context);
            jSONObject.put("15029", b);
            jSONObject.put("15030", c);
            jSONObject.put("p", e.c() ? "1" : "0");
            jSONObject.put("02020", d.b());
            jSONObject.put("02015", d.a().c("arv"));
            jSONObject.put("s", com.baidu.xclient.gdid.jni.c.a(context).a());
            return jSONObject;
        } catch (Throwable th) {
            d.a(th);
            return null;
        }
    }

    public void a(Context context) {
        if (!this.b.get()) {
            try {
                this.b.set(true);
                if (!e.e().x() && d.a(context) && com.baidu.mshield.b.e.a.d(context)) {
                    long n = e.e().n();
                    long o = e.e().o();
                    long currentTimeMillis = System.currentTimeMillis();
                    if (currentTimeMillis - n >= o) {
                        StringBuilder sb = new StringBuilder();
                        JSONObject a2 = a(context, sb);
                        a2.put("15057", sb);
                        JSONObject a3 = d.a(context, a2, "1072102");
                        if (!(a3 == null || new com.baidu.xclient.gdid.g.a(context, null).a(a3) == null)) {
                            e.e().d();
                            e.e().g(currentTimeMillis);
                        }
                    }
                }
            } finally {
                try {
                } finally {
                }
            }
        }
    }
}
