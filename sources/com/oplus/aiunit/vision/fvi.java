package com.oplus.aiunit.vision;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.CheckResult;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.bumptech.glide.Priority;
import com.bumptech.glide.c;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.oplus.aiunit.vision.kr4;
import java.io.File;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: RequestManager.java */
/* loaded from: classes5.dex */
public final class fvi implements ComponentCallbacks2, rmb {
    public static final lvi k;
    public static final lvi l;
    public static final lvi m = (lvi) new lvi().e(cl5.b).o(Priority.LOW).u();

    /* renamed from: a  reason: collision with root package name */
    public final com.bumptech.glide.a f4297a;
    public final Context b;
    public final omb c;
    @GuardedBy("this")
    public final nvi d;
    @GuardedBy("this")
    public final ivi e;
    @GuardedBy("this")
    public final qsl f = new qsl();
    public final a g;
    public final kr4 h;
    public final CopyOnWriteArrayList<evi<Object>> i;
    @GuardedBy("this")
    public lvi j;

    /* compiled from: RequestManager.java */
    /* loaded from: classes5.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            fvi fvi = fvi.this;
            fvi.c.b(fvi);
        }
    }

    /* compiled from: RequestManager.java */
    /* loaded from: classes5.dex */
    public class b implements kr4.a {
        @GuardedBy("RequestManager.this")

        /* renamed from: a  reason: collision with root package name */
        public final nvi f4299a;

        public b(@NonNull nvi nvi) {
            this.f4299a = nvi;
        }

        @Override // com.oplus.aiunit.vision.kr4.a
        public final void a(boolean z) {
            if (z) {
                synchronized (fvi.this) {
                    this.f4299a.b();
                }
            }
        }
    }

    static {
        lvi d = new lvi().d(Bitmap.class);
        d.t = true;
        k = d;
        lvi d2 = new lvi().d(GifDrawable.class);
        d2.t = true;
        l = d2;
    }

    public fvi(@NonNull com.bumptech.glide.a aVar, @NonNull omb omb, @NonNull ivi ivi, @NonNull Context context) {
        boolean z;
        kr4 kr4;
        lvi lvi;
        String str;
        nvi nvi = new nvi();
        lr4 lr4 = aVar.f;
        a aVar2 = new a();
        this.g = aVar2;
        this.f4297a = aVar;
        this.c = omb;
        this.e = ivi;
        this.d = nvi;
        this.b = context;
        Context applicationContext = context.getApplicationContext();
        b bVar = new b(nvi);
        ((u95) lr4).getClass();
        boolean z2 = false;
        if (ContextCompat.checkSelfPermission(applicationContext, "android.permission.ACCESS_NETWORK_STATE") == 0) {
            z = true;
        } else {
            z = false;
        }
        if (Log.isLoggable("ConnectivityMonitor", 3)) {
            if (z) {
                str = "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor";
            } else {
                str = "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor";
            }
            Log.d("ConnectivityMonitor", str);
        }
        if (z) {
            kr4 = new t95(applicationContext, bVar);
        } else {
            kr4 = new end();
        }
        this.h = kr4;
        synchronized (aVar.g) {
            if (!aVar.g.contains(this)) {
                aVar.g.add(this);
            } else {
                throw new IllegalStateException("Cannot register already registered manager");
            }
        }
        char[] cArr = l9n.f6675a;
        if (!(Looper.myLooper() == Looper.getMainLooper() ? true : z2)) {
            l9n.e().post(aVar2);
        } else {
            omb.b(this);
        }
        omb.b(kr4);
        this.i = new CopyOnWriteArrayList<>(aVar.c.e);
        c cVar = aVar.c;
        synchronized (cVar) {
            if (cVar.j == null) {
                ((com.bumptech.glide.b) cVar.d).getClass();
                lvi lvi2 = new lvi();
                lvi2.t = true;
                cVar.j = lvi2;
            }
            lvi = cVar.j;
        }
        synchronized (this) {
            lvi b2 = lvi.clone();
            if (b2.t && !b2.v) {
                throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
            }
            b2.v = true;
            b2.t = true;
            this.j = b2;
        }
    }

    public final void d(@Nullable osl<?> osl) {
        boolean z;
        if (osl != null) {
            boolean n = n(osl);
            mui a2 = osl.a();
            if (!n) {
                com.bumptech.glide.a aVar = this.f4297a;
                synchronized (aVar.g) {
                    Iterator it = aVar.g.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((fvi) it.next()).n(osl)) {
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                }
                if (!z && a2 != null) {
                    osl.b(null);
                    a2.clear();
                }
            }
        }
    }

    @NonNull
    @CheckResult
    public final qui<File> e() {
        return new qui(this.f4297a, this, File.class, this.b).A(m);
    }

    @NonNull
    @CheckResult
    public final qui<Drawable> k(@Nullable String str) {
        return new qui(this.f4297a, this, Drawable.class, this.b).F(str);
    }

    public final synchronized void l() {
        nvi nvi = this.d;
        nvi.c = true;
        Iterator it = l9n.d(nvi.f7794a).iterator();
        while (it.hasNext()) {
            mui mui = (mui) it.next();
            if (mui.isRunning()) {
                mui.pause();
                nvi.b.add(mui);
            }
        }
    }

    public final synchronized void m() {
        nvi nvi = this.d;
        nvi.c = false;
        Iterator it = l9n.d(nvi.f7794a).iterator();
        while (it.hasNext()) {
            mui mui = (mui) it.next();
            if (!mui.isComplete() && !mui.isRunning()) {
                mui.i();
            }
        }
        nvi.b.clear();
    }

    public final synchronized boolean n(@NonNull osl<?> osl) {
        mui a2 = osl.a();
        if (a2 == null) {
            return true;
        }
        if (!this.d.a(a2)) {
            return false;
        }
        this.f.f9151a.remove(osl);
        osl.b(null);
        return true;
    }

    @Override // com.oplus.aiunit.vision.rmb
    public final synchronized void onDestroy() {
        this.f.onDestroy();
        synchronized (this) {
            Iterator it = l9n.d(this.f.f9151a).iterator();
            while (it.hasNext()) {
                d((osl) it.next());
            }
            this.f.f9151a.clear();
        }
        nvi nvi = this.d;
        Iterator it2 = l9n.d(nvi.f7794a).iterator();
        while (it2.hasNext()) {
            nvi.a((mui) it2.next());
        }
        nvi.b.clear();
        this.c.c(this);
        this.c.c(this.h);
        l9n.e().removeCallbacks(this.g);
        this.f4297a.d(this);
    }

    @Override // com.oplus.aiunit.vision.rmb
    public final synchronized void onStart() {
        m();
        this.f.onStart();
    }

    @Override // com.oplus.aiunit.vision.rmb
    public final synchronized void onStop() {
        this.f.onStop();
        l();
    }

    @Override // java.lang.Object
    public final synchronized String toString() {
        return super.toString() + "{tracker=" + this.d + ", treeNode=" + this.e + "}";
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
    }
}
