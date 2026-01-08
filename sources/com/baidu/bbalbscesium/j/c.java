package com.baidu.bbalbscesium.j;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.system.Os;
import android.text.TextUtils;
import com.baidu.bbalbscesium.h;
import com.baidu.bbalbscesium.j.a;
import com.baidu.bbalbscesium.n.a;
import java.io.File;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class c extends a {
    private static final String i = "isc";
    private static final int j = 448;
    private static final int k = 256;
    private static final int l = 128;
    private static final int m = 64;
    private static final int n = 56;
    private static final int o = 32;
    private static final int p = 16;
    private static final int q = 8;
    private static final int r = 7;
    private static final int s = 4;
    private static final int t = 2;
    private static final int u = 1;
    private static final int v = -100;
    a.C0014a g;
    private b h = new b();

    /* loaded from: classes.dex */
    public static class a {
        public static boolean a(a.C0014a aVar, com.baidu.bbalbscesium.n.a aVar2) {
            while (aVar != null) {
                if (!a(aVar.b())) {
                    return false;
                }
                aVar = aVar.d();
            }
            return a(aVar2.a());
        }

        private static boolean a(File file) {
            try {
                int i = Os.stat(file.getAbsolutePath()).st_mode;
                if ((i & 1) == 0) {
                    Os.chmod(file.getAbsolutePath(), i | 1);
                }
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }
    }

    /* loaded from: classes.dex */
    public class b {
        private static final String h = "pub.dat";
        private static final String i = "pub_lst_ts";
        private static final String j = "pub_info";
        public static final int k = 0;
        public static final int l = 1;
        public static final int m = 2;
        public static final int n = 3;
        private static final String o = "d_form_ver";
        private static final int p = 1;
        private long b;
        private h.a c;
        private boolean d;
        private int f;

        /* renamed from: a  reason: collision with root package name */
        private com.baidu.bbalbscesium.o.b f512a = new com.baidu.bbalbscesium.o.b();
        private boolean e = true;

        public b() {
        }

        public long a(long j2) {
            return this.f512a.a(j2);
        }

        public long b() {
            return this.b;
        }

        public boolean c() {
            return c.b(c.this.g.a(h), true);
        }

        public boolean d() {
            if (this.e) {
                if (this.d) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(j, this.c.f());
                        jSONObject.put(i, this.b);
                        jSONObject.put(o, 1);
                        c.this.g.a(h, jSONObject.toString(), true);
                        this.d = false;
                        return true;
                    } catch (Exception unused) {
                    }
                }
                return false;
            }
            throw new IllegalStateException();
        }

        public boolean e() {
            return a(c.this.g.a(h, true));
        }

        public h.a a() {
            return this.c;
        }

        public void b(long j2) {
            if (this.b != j2) {
                this.b = j2;
                this.d = true;
            }
        }

        public void a(long j2, long j3) {
            if (this.f512a.a(j2, j3)) {
                this.d = true;
            }
        }

        public void a(h.a aVar) {
            if (!aVar.equals(this.c)) {
                this.c = aVar;
                this.d = true;
            }
        }

        public boolean a(PackageInfo packageInfo) {
            String a2 = c.this.g.a(new File(packageInfo.applicationInfo.dataDir)).a(h, true);
            this.e = false;
            return a(a2);
        }

        private boolean a(String str) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    this.b = jSONObject.getLong(i);
                    this.c = h.b(jSONObject.getString(j));
                    this.f = jSONObject.getInt(o);
                    this.d = false;
                    return true;
                } catch (Exception unused) {
                }
            }
            return false;
        }
    }

    /* renamed from: com.baidu.bbalbscesium.j.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0012c extends a.c {
        private static final String n = "pkg";
        private static final String o = "last_fe_ts";
        private static final String p = "tar_pkg_lst_pub_ts";
        private static final String q = "tar_pkg_lst_up_ts";
        private static final String r = "info";
        private static final String s = "d_form_ver";
        private static final int t = 1;
        private int g;
        private String h;
        private long i;
        private long j;
        private long k;
        private h.a l;

        public C0012c(String str) {
            super(c.this.g, str);
        }

        public void a(b bVar) {
            a(bVar.a());
            b(bVar.b());
        }

        @Override // com.baidu.bbalbscesium.j.a.c
        public void b(JSONObject jSONObject) {
            jSONObject.put("pkg", this.h);
            jSONObject.put(o, this.i);
            jSONObject.put(p, this.j);
            jSONObject.put(r, this.l.f());
            jSONObject.put(q, this.k);
            jSONObject.put(s, 1);
        }

        public h.a c() {
            return this.l;
        }

        public long d() {
            return this.k;
        }

        public String e() {
            return this.h;
        }

        @Override // com.baidu.bbalbscesium.j.a.c
        public void a(JSONObject jSONObject) {
            this.h = jSONObject.getString("pkg");
            this.j = (long) jSONObject.getInt(p);
            this.i = jSONObject.getLong(o);
            this.l = h.b(jSONObject.getString(r));
            this.k = jSONObject.getLong(q);
            this.g = jSONObject.getInt(s);
        }

        public boolean b(long j) {
            if (this.j == j) {
                return false;
            }
            this.j = j;
            a(true);
            return true;
        }

        public boolean c(long j) {
            if (this.k == j) {
                return false;
            }
            this.k = j;
            a(true);
            return true;
        }

        public boolean a(long j) {
            if (this.i == j) {
                return false;
            }
            this.i = j;
            a(true);
            return true;
        }

        public boolean a(h.a aVar) {
            if (aVar.equals(this.l)) {
                return false;
            }
            this.l = aVar;
            a(true);
            return true;
        }

        public boolean a(String str) {
            if (str.equals(this.h)) {
                return false;
            }
            this.h = str;
            a(true);
            return true;
        }
    }

    public c() {
        super("isc", b.f);
    }

    private a.f b(a.e eVar, h.a aVar) {
        this.h.e();
        this.g.a();
        if (aVar.equals(this.h.a())) {
            return a.f.d();
        }
        this.h.a(aVar);
        this.h.b(System.currentTimeMillis());
        return a.f.d();
    }

    private void c() {
        int i2;
        if (a.a(this.g, this.f504a.b)) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        this.h.a((long) i2, 3);
    }

    @Override // com.baidu.bbalbscesium.j.a
    public a.f a(a.e eVar, h.a aVar) {
        return a.f.d();
    }

    /* access modifiers changed from: private */
    public static boolean b(File file, boolean z) {
        try {
            Os.chmod(file.getAbsolutePath(), z ? 436 : 432);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.baidu.bbalbscesium.j.a
    public a.h a(String str, a.g gVar) {
        PackageInfo packageInfo;
        h.a a2;
        C0012c cVar = null;
        try {
            packageInfo = this.f504a.f505a.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            packageInfo = null;
        }
        if (packageInfo == null) {
            return a.h.a(-2);
        }
        if (gVar.f509a) {
            cVar = new C0012c(str);
            cVar.b();
            if (str.equals(cVar.e()) && packageInfo.lastUpdateTime == cVar.d()) {
                a2 = cVar.c();
                return a.h.a(a2);
            }
        }
        b bVar = new b();
        if (!bVar.a(packageInfo)) {
            return a.h.a(-2);
        }
        if (gVar.f509a && cVar != null) {
            cVar.a(bVar);
            cVar.a(System.currentTimeMillis());
            cVar.c(packageInfo.lastUpdateTime);
            cVar.a(str);
            cVar.a();
        }
        a2 = bVar.a();
        return a.h.a(a2);
    }

    @Override // com.baidu.bbalbscesium.j.a
    public void a(a.d dVar) {
        this.g = this.b.b("isc");
    }
}
