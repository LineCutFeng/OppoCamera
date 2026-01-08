package com.baidu.xclient.gdid;

import android.content.Context;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.baidu.mshield.b.a.e;
import com.baidu.mshield.b.a.g;
import com.baidu.xclient.gdid.d.a;
import com.baidu.xclient.gdid.d.b;
import com.baidu.xclient.gdid.jni.c;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public static volatile d f1232a = null;
    public static Context b = null;
    public static String c = "";
    public static String d = "";
    public static final HashMap<String, String> e = new HashMap<>();
    public b f;
    public String h;
    public AtomicBoolean g = new AtomicBoolean(false);
    public ConcurrentHashMap<String, String> i = new ConcurrentHashMap<>();

    /* loaded from: classes5.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                d.this.g();
                d.this.a(true, true);
            } catch (Throwable th) {
                com.baidu.xclient.gdid.j.d.a(th);
            }
        }
    }

    /* loaded from: classes5.dex */
    public class b implements Runnable {
        public b(d dVar) {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                h.a().a(d.b);
            } catch (Throwable th) {
                com.baidu.xclient.gdid.j.d.a(th);
            }
        }
    }

    public static d a() {
        if (f1232a == null) {
            synchronized (d.class) {
                if (f1232a == null) {
                    f1232a = new d();
                }
            }
        }
        return f1232a;
    }

    public String b(String str) {
        return c.a(b).d(str);
    }

    public String c(String str) {
        try {
            HashMap<String, String> hashMap = e;
            if (hashMap.size() <= 0) {
                return "";
            }
            synchronized (hashMap) {
                if (!hashMap.containsKey(str)) {
                    return "";
                }
                return hashMap.get(str);
            }
        } catch (Throwable th) {
            com.baidu.xclient.gdid.j.d.a(th);
            return "";
        }
    }

    public synchronized String[] d() {
        String[] strArr = new String[2];
        strArr[0] = "";
        strArr[1] = "";
        String str = this.h;
        if (TextUtils.isEmpty(str)) {
            return strArr;
        }
        strArr[0] = str;
        strArr[1] = this.i.get(str);
        return strArr;
    }

    public String e() {
        return "";
    }

    public final void f() {
        JSONObject c2;
        try {
            if (!com.baidu.xclient.gdid.j.d.a(b) || !com.baidu.mshield.b.e.a.d(b) || (c2 = c()) == null) {
                return;
            }
            if (new com.baidu.xclient.gdid.g.a(b, null).a(com.baidu.xclient.gdid.j.d.a(b, c2, "1072101").toString())) {
                long currentTimeMillis = System.currentTimeMillis();
                e.e().g(currentTimeMillis);
                e.e().c(currentTimeMillis);
                return;
            }
            h.a().a(b);
        } catch (Throwable th) {
            while (true) {
                com.baidu.xclient.gdid.j.d.a(th);
                return;
            }
        }
    }

    public final void g() {
        try {
            this.f = new b();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(b.f1235a);
            b.registerReceiver(this.f, intentFilter, 4);
        } catch (Throwable th) {
            com.baidu.xclient.gdid.j.d.a(th);
        }
    }

    public final void h() {
        try {
            b.unregisterReceiver(this.f);
            this.f = null;
        } catch (Throwable th) {
            com.baidu.xclient.gdid.j.d.a(th);
        }
    }

    public final void i() {
        JSONObject jSONObject;
        String p = e.e().p();
        String u = e.e().u();
        e.e().t();
        if (TextUtils.isEmpty(u)) {
            jSONObject = new JSONObject();
        } else {
            try {
                jSONObject = new JSONObject(u);
            } catch (JSONException unused) {
                jSONObject = new JSONObject();
            }
        }
        if (!TextUtils.isEmpty(p)) {
            this.i.put(p, jSONObject.toString());
            this.h = p;
        }
    }

    public Object a(int i, Object obj, Object obj2, Object obj3) {
        return c.a(b).a(i, obj, obj2, obj3);
    }

    public void b() {
        try {
            h();
            this.g.set(false);
        } catch (Throwable th) {
            com.baidu.xclient.gdid.j.d.a(th);
        }
    }

    public JSONObject c() {
        try {
            JSONObject jSONObject = new JSONObject();
            StringBuilder sb = new StringBuilder();
            a(jSONObject, sb);
            a(jSONObject);
            b(jSONObject, sb);
            b(jSONObject);
            jSONObject.put("15057", sb);
            jSONObject.put("15006", TextUtils.isEmpty(c.a(b).a()) ? 1 : 0);
            return jSONObject;
        } catch (Throwable th) {
            com.baidu.xclient.gdid.j.d.a(th);
            return null;
        }
    }

    public String a(Context context) {
        try {
            String c2 = c("p");
            if (!TextUtils.isEmpty(c2)) {
                return c2;
            }
        } catch (Throwable th) {
            com.baidu.xclient.gdid.j.d.a(th);
        }
        return context.getPackageName();
    }

    public final void b(JSONObject jSONObject) {
        try {
            jSONObject.put("12006", com.baidu.mshield.b.e.a.c(b, "screen_brightness"));
        } catch (Throwable unused) {
            try {
                jSONObject.put("12006", -1);
            } catch (Throwable th) {
                try {
                    com.baidu.xclient.gdid.j.d.a(th);
                } catch (Throwable th2) {
                    com.baidu.xclient.gdid.j.d.a(th2);
                }
            }
        }
    }

    public String a(String str) {
        return c.a(b).a(str);
    }

    public final void b(JSONObject jSONObject, StringBuilder sb) {
        StringBuilder sb2;
        String str;
        try {
            a(jSONObject, "02018", com.baidu.xclient.gdid.j.c.a("02018", c("arid"), sb));
            jSONObject.put("02015", c("arv"));
            jSONObject.put("02016", c("arl"));
            jSONObject.put("02002", c.a(b).f());
            jSONObject.put("02003", c("mod"));
            jSONObject.put("02004", c.a(b).k());
            jSONObject.put("02005", c.a(b).j());
            jSONObject.put("02006", c.a(b).i());
            jSONObject.put("02007", c.a(b).h());
            jSONObject.put("02008", c.a(b).g());
            jSONObject.put("15023", com.baidu.xclient.gdid.i.a.a());
            jSONObject.put("15021", com.baidu.xclient.gdid.i.a.c());
            jSONObject.put("15020", com.baidu.xclient.gdid.i.a.b());
            jSONObject.put("15022", com.baidu.xclient.gdid.i.a.d());
            String b2 = g.b(b);
            String c2 = g.c(b);
            jSONObject.put("15029", b2);
            jSONObject.put("15030", c2);
            a(jSONObject, "15048", com.baidu.xclient.gdid.jni.b.a(b).a());
            a(jSONObject, "p", e.c() ? "1" : "0");
            a(jSONObject, "s", c.a(b).a());
            a(jSONObject, "11005", String.valueOf(e.b()));
            String a2 = e.a();
            if (!TextUtils.isEmpty(a2)) {
                if (!a2.contains("64")) {
                    sb2 = new StringBuilder();
                    str = "32 ";
                } else {
                    sb2 = new StringBuilder();
                    str = "64 ";
                }
                sb2.append(str);
                sb2.append(a2);
                a2 = sb2.toString();
            }
            a(jSONObject, "11003", a2);
            a(jSONObject, "02010", com.baidu.xclient.gdid.i.a.a(b));
            a(jSONObject, "02012", com.baidu.xclient.gdid.i.a.b(b));
            a(jSONObject, "02059", c.a(b).e());
            com.baidu.xclient.gdid.j.e eVar = new com.baidu.xclient.gdid.j.e();
            eVar.a(10, 10);
            String glGetString = eVar.f.glGetString(7937);
            a(jSONObject, "20081", eVar.f.glGetString(7936));
            a(jSONObject, "20082", glGetString);
            eVar.b();
            a(jSONObject, "12001", com.baidu.xclient.gdid.i.a.c(b));
            a(jSONObject, "12007", String.valueOf(com.baidu.xclient.gdid.i.a.d(b)));
            a(jSONObject, "06011", String.valueOf(com.baidu.xclient.gdid.i.a.e(b)));
            a(jSONObject, "06012", String.valueOf(com.baidu.xclient.gdid.i.a.f(b) ? 1 : 0));
        } catch (Throwable th) {
            com.baidu.xclient.gdid.j.d.a(th);
        }
    }

    public void a(Context context, String str, String str2) {
        try {
            if (!this.g.get()) {
                b = context;
                c = str;
                d = str2;
                i();
                this.g.set(true);
                new Thread(new a()).start();
            }
        } catch (Throwable th) {
            com.baidu.xclient.gdid.j.d.a(th);
        }
    }

    public final void b(boolean z) {
        if (z) {
            com.baidu.xclient.gdid.j.b.b().postDelayed(new b(this), 65000);
        } else {
            h.a().a(b);
        }
    }

    public void a(Context context, String str, String str2, HashMap<String, String> hashMap) {
        b = context;
        c = str;
        d = str2;
        if (hashMap != null) {
            HashMap<String, String> hashMap2 = e;
            synchronized (hashMap2) {
                hashMap2.putAll(hashMap);
            }
        }
    }

    public void a(HashMap<String, String> hashMap) {
        if (hashMap != null) {
            try {
                if (hashMap.size() != 0) {
                    synchronized (e) {
                        for (String str : hashMap.keySet()) {
                            e.put(str, hashMap.get(str));
                        }
                    }
                }
            } catch (Throwable th) {
                com.baidu.xclient.gdid.j.d.a(th);
            }
        }
    }

    public final void a(JSONObject jSONObject) {
        try {
            a(jSONObject, "15027", com.baidu.xclient.gdid.b.a.a(b));
            a(jSONObject, "15003", com.baidu.mshield.b.b.a.a(b));
        } catch (Throwable th) {
            com.baidu.xclient.gdid.j.d.a(th);
        }
    }

    public final void a(JSONObject jSONObject, String str, String str2) {
        if (!TextUtils.isEmpty(str) && jSONObject != null) {
            try {
                if (TextUtils.isEmpty(str2)) {
                    str2 = "";
                }
                jSONObject.put(str, str2);
            } catch (Throwable th) {
                com.baidu.xclient.gdid.j.d.a(th);
            }
        }
    }

    public final void a(JSONObject jSONObject, StringBuilder sb) {
        try {
            a(jSONObject, "15200", "C");
            a(jSONObject, "01001", com.baidu.xclient.gdid.j.a.a(b));
            a(jSONObject, "15017", (String) com.baidu.xclient.gdid.j.d.c(b).first);
        } catch (Throwable th) {
            com.baidu.xclient.gdid.j.d.a(th);
        }
    }

    public void a(boolean z) {
        if (!e.e().v()) {
            if (e.e().w()) {
                b(z);
                return;
            }
            long h = e.e().h();
            if (System.currentTimeMillis() - h < e.e().i()) {
                b(z);
            } else {
                f();
            }
        }
    }

    public void a(boolean z, boolean z2) {
        try {
            c.a().a(b);
            a(z);
            if (z2) {
                long l = e.e().l();
                long m = e.e().m();
                long currentTimeMillis = System.currentTimeMillis();
                long j = currentTimeMillis - l;
                if (j >= m) {
                    e.e().e(currentTimeMillis);
                } else {
                    m -= j;
                }
                a.a(b, m);
            }
        } catch (Throwable th) {
            com.baidu.xclient.gdid.j.d.a(th);
        }
    }
}
