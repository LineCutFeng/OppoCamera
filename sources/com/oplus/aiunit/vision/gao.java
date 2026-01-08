package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.heytap.addon.zoomwindow.OplusZoomWindowManager;
import com.oplus.aiunit.vision.gao;
import com.oplus.aiunit.vision.qga;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* compiled from: ZoomWindowManager.java */
/* loaded from: classes9.dex */
public final class gao {
    public static final HashMap<String, WeakReference<gao>> k = new HashMap<>();
    public final mge b;
    public final String c;
    public final String d;
    public final oie i;
    public a j;

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f4498a = new ArrayList();
    public boolean e = false;
    public boolean f = false;
    public boolean g = false;
    public int h = -1;

    /* compiled from: ZoomWindowManager.java */
    /* loaded from: classes9.dex */
    public static class a implements qga.a {

        /* renamed from: a  reason: collision with root package name */
        public final WeakReference<gao> f4499a;

        public a(gao gao) {
            this.f4499a = new WeakReference<>(gao);
        }
    }

    /* compiled from: ZoomWindowManager.java */
    /* loaded from: classes9.dex */
    public interface b {
        void E(boolean z);
    }

    public gao(String str, String str2) {
        kg8.b("ZoomWindowManager", 3, k03.b("ZoomWindowManager: activityName = ", str, " ,packageName = ", str2));
        this.d = str;
        this.c = str2;
        try {
            qi8.d("ZoomWindowManager.ZoomWindowManager");
            this.i = new oie();
            this.b = new mge();
        } finally {
            qi8.g();
        }
    }

    public static void a(gao gao) {
        boolean d = gao.d();
        gao.f = d;
        if (gao.h != d) {
            gao.h = d ? 1 : 0;
            BuildersKt.launch(y41.f12395a, tfj.i(Dispatchers.INSTANCE), CoroutineStart.DEFAULT, new Function2() { // from class: com.oplus.aiunit.vision.fao
                /* JADX INFO: finally extract failed */
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    CoroutineScope coroutineScope = (CoroutineScope) obj;
                    Continuation continuation = (Continuation) obj2;
                    gao gao2 = gao.this;
                    boolean z = gao2.f;
                    try {
                        qi8.d("ZoomWindowManager.updateZoomWindowState");
                        Iterator it = gao2.f4498a.iterator();
                        while (it.hasNext()) {
                            ((gao.b) it.next()).E(z);
                        }
                        qi8.g();
                        return null;
                    } catch (Throwable th) {
                        qi8.g();
                        throw th;
                    }
                }
            });
        }
    }

    public static gao c(@NonNull String str, @NonNull String str2) {
        gao gao;
        HashMap<String, WeakReference<gao>> hashMap = k;
        WeakReference<gao> weakReference = hashMap.get(str2);
        gao gao2 = null;
        if (weakReference != null) {
            gao = weakReference.get();
        } else {
            gao = null;
        }
        if (gao == null) {
            synchronized (gao.class) {
                WeakReference<gao> weakReference2 = hashMap.get(str2);
                if (weakReference2 != null) {
                    gao2 = weakReference2.get();
                }
                if (gao2 == null) {
                    gao = new gao(str2, str);
                    hashMap.put(str2, new WeakReference<>(gao));
                } else {
                    gao = gao2;
                }
            }
        }
        return gao;
    }

    public final List<oge> b() {
        try {
            qi8.d("ZoomWindowManager.getAllTopAppInfos");
            long currentTimeMillis = System.currentTimeMillis();
            new ArrayList();
            List<oge> a2 = this.b.a();
            if (a2 != null && !a2.isEmpty()) {
                kg8.b("ZoomWindowManager", 3, "getAllTopAppInfos cost time  =  " + (System.currentTimeMillis() - currentTimeMillis));
                return a2;
            }
            kg8.j(3, "ZoomWindowManager", " getTopPackage failed");
            qi8.g();
            return null;
        } finally {
            qi8.g();
        }
    }

    public final boolean d() {
        ApplicationInfo applicationInfo;
        ComponentName componentName;
        try {
            qi8.d("ZoomWindowManager.isFloatingWindowModeInner");
            List<oge> b2 = b();
            boolean z = false;
            if (b2 != null && !b2.isEmpty()) {
                oge oge = b2.get(0);
                if (!(oge == null || (applicationInfo = oge.b) == null)) {
                    int size = b2.size();
                    oie oie = this.i;
                    if (size > 1) {
                        oge oge2 = b2.get(1);
                        if (!(oge2 == null || (componentName = oge2.c) == null)) {
                            if (TextUtils.equals(componentName.getClassName(), this.d)) {
                                if (oge2.d == oie.b) {
                                    z = true;
                                }
                                this.f = z;
                                return z;
                            }
                        }
                        return false;
                    }
                    if (TextUtils.equals(applicationInfo.packageName, this.c) && oge.d == oie.b) {
                        z = true;
                    }
                    return z;
                }
                return false;
            }
            return false;
        } finally {
            qi8.g();
        }
    }

    public final void e(b bVar) {
        StringBuilder sb = new StringBuilder("registerZoomWindowObserver zoomWindowState:");
        sb.append(bVar);
        sb.append("  mRegisterStatus:");
        al2.b(sb, this.e, "ZoomWindowManager", 3);
        ArrayList arrayList = this.f4498a;
        if (!arrayList.contains(bVar)) {
            arrayList.add(bVar);
        }
        try {
            if (!this.e) {
                a aVar = new a(this);
                this.j = aVar;
                oie oie = this.i;
                oie.getClass();
                Intrinsics.checkNotNullParameter(aVar, "incomingZoomWindowObserver");
                oie.f8981a = aVar;
                Object value = oie.d.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                ((OplusZoomWindowManager) value).registerZoomWindowObserver(oie.c);
                this.e = true;
                kg8.b("ZoomWindowManager", 3, "registerZoomWindowObserver before registerZoomWindowObserver mStateList.size:" + arrayList.size());
            }
        } catch (Throwable th) {
            v83.f("registerZoomWindowObserver, ", th, "ZoomWindowManager", 3, null);
        }
    }

    public final void f(b bVar) {
        oie oie;
        StringBuilder sb = new StringBuilder("unregisterZoomWindowObserver zoomWindowState:");
        sb.append(bVar);
        sb.append("  mRegisterStatus:");
        sb.append(this.e);
        sb.append("  mStateList.size:");
        ArrayList arrayList = this.f4498a;
        sb.append(arrayList.size());
        kg8.b("ZoomWindowManager", 3, sb.toString());
        arrayList.remove(bVar);
        try {
            if (this.e && arrayList.isEmpty() && (oie = this.i) != null) {
                kg8.b("ZoomWindowManager", 3, "unregisterZoomWindowObserver before registerZoomWindowObserver mStateList.size:" + arrayList.size());
                a aVar = this.j;
                Intrinsics.checkNotNullParameter(aVar, "incomingZoomWindowObserver");
                oie.f8981a = aVar;
                Object value = oie.d.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                ((OplusZoomWindowManager) value).unregisterZoomWindowObserver(oie.c);
                this.e = false;
            }
        } catch (Throwable th) {
            v83.f("unregisterZoomWindowObserver, ", th, "ZoomWindowManager", 3, null);
        }
    }
}
