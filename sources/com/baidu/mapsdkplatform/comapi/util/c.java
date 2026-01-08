package com.baidu.mapsdkplatform.comapi.util;

import android.content.Context;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.heytap.nearx.cloudconfig.stat.Const;
import com.oplus.cast.service.sdk.CastModeFlagInfo;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: MapSDKAdvancedPermission.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private static final ExecutorService f945a = Executors.newSingleThreadExecutor();
    private static int b = -1;
    private static int c = -1;
    private final List<IAdvPermissionUpdateListener> d;
    private int e;
    private int f;
    private Context g;

    /* compiled from: MapSDKAdvancedPermission.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f946a;

        public a(String str) {
            this.f946a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            int unused = c.b = c.this.g.getSharedPreferences("ad_auth", 0).getInt(this.f946a, 0);
        }
    }

    /* compiled from: MapSDKAdvancedPermission.java */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f947a;

        public b(String str) {
            this.f947a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            int unused = c.c = c.this.g.getSharedPreferences("ad_auth", 0).getInt(this.f947a, 0);
        }
    }

    /* compiled from: MapSDKAdvancedPermission.java */
    /* renamed from: com.baidu.mapsdkplatform.comapi.util.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0034c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f948a;
        final /* synthetic */ int b;

        public RunnableC0034c(String str, int i) {
            this.f948a = str;
            this.b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.g.getSharedPreferences("ad_auth", 0).edit().putInt(this.f948a, this.b).apply();
        }
    }

    /* compiled from: MapSDKAdvancedPermission.java */
    /* loaded from: classes.dex */
    public class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f949a;
        final /* synthetic */ int b;

        public d(String str, int i) {
            this.f949a = str;
            this.b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.g.getSharedPreferences("ad_auth", 0).edit().putInt(this.f949a, this.b).apply();
        }
    }

    /* compiled from: MapSDKAdvancedPermission.java */
    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        private static final c f950a = new c(null);
    }

    public /* synthetic */ c(a aVar) {
        this();
    }

    private void k() {
        synchronized (this.d) {
            for (int i = 0; i < this.d.size(); i++) {
                this.d.get(i).onAdvPermissionUpdate(this.e);
            }
        }
    }

    public void c(int i) {
        if (i != -1 || (i = a("ad_key")) != -101) {
            this.e = i;
            a("ad_key", i);
            k();
        }
    }

    public void d(int i) {
        if (i != -1 || (i = b("ad_key_user")) != -101) {
            this.f = i;
            b("ad_key_user", i);
        }
    }

    public boolean e() {
        int i = this.e;
        if (i < 0 || (i & 134217728) != 134217728) {
            return false;
        }
        return true;
    }

    public boolean f() {
        int i = this.e;
        if (i < 0 || (i & 65536) != 65536) {
            return false;
        }
        return true;
    }

    public boolean g() {
        int i = this.e;
        if (i < 0 || (i & 1073741824) != 1073741824) {
            return false;
        }
        return true;
    }

    public boolean h() {
        int i = this.e;
        if (i < 0 || (i & 1) != 1) {
            return false;
        }
        return true;
    }

    public boolean i() {
        int i = this.f;
        if (i < 0 || (i & 268435456) != 268435456) {
            return false;
        }
        return true;
    }

    public boolean j() {
        int i = this.e;
        if (i < 0 || (i & 1024) != 1024) {
            return false;
        }
        return true;
    }

    private c() {
        this.d = new CopyOnWriteArrayList();
        this.e = -1;
    }

    public static c b() {
        return e.f950a;
    }

    private int b(String str) {
        if (this.g == null) {
            return Const.STEP_CHECK_UPDATE_FAILED;
        }
        if (c == -1) {
            f945a.execute(new b(str));
        }
        return c;
    }

    public void a(Context context) {
        this.g = context;
    }

    public int a() {
        return this.e;
    }

    public boolean d() {
        int i = this.e;
        return i >= 0 && (i & AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) == 67108864;
    }

    private int a(String str) {
        if (this.g == null) {
            return Const.STEP_CHECK_UPDATE_FAILED;
        }
        if (b == -1) {
            f945a.execute(new a(str));
        }
        return b;
    }

    public boolean c() {
        int i = this.e;
        return i >= 0 && (i & CastModeFlagInfo.MODE_SINGLE_APP_CAST) == 33554432;
    }

    private void b(String str, int i) {
        if (this.g != null) {
            c = i;
            f945a.execute(new d(str, i));
        }
    }

    private void a(String str, int i) {
        if (this.g != null) {
            b = i;
            f945a.execute(new RunnableC0034c(str, i));
        }
    }
}
