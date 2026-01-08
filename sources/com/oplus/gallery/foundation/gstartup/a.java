package com.oplus.gallery.foundation.gstartup;

import android.app.Activity;
import androidx.annotation.MainThread;
import com.oplus.aiunit.vision.gae;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l22;
import com.oplus.aiunit.vision.mtl;
import com.oplus.aiunit.vision.ssl;
import com.oplus.aiunit.vision.xnb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GStartup.kt */
@SourceDebugExtension({"SMAP\nGStartup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GStartup.kt\ncom/oplus/gallery/foundation/gstartup/GStartup\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,336:1\n1855#2,2:337\n1855#2,2:339\n*S KotlinDebug\n*F\n+ 1 GStartup.kt\ncom/oplus/gallery/foundation/gstartup/GStartup\n*L\n279#1:337,2\n299#1:339,2\n*E\n"})
/* loaded from: classes9.dex */
public final class a {
    public static mtl e;
    public static volatile boolean f;
    public static boolean m;
    public static boolean n;
    public static Function1<? super String, Integer> o;

    /* renamed from: a  reason: collision with root package name */
    public static final a f13978a = new a();
    public static final Object b = new Object();
    public static final Object c = new Object();
    public static final Object d = new Object();
    public static final C0767a g = new C0767a();
    public static final ArrayList h = new ArrayList();
    public static final xnb<String, ssl> i = new xnb<>();
    public static final ArrayList j = new ArrayList();
    public static final ArrayList k = new ArrayList();
    public static final ArrayList l = new ArrayList();

    /* compiled from: GStartup.kt */
    /* loaded from: classes9.dex */
    public interface b {
        void a(Activity activity, mtl.b bVar, int i);
    }

    /* compiled from: GStartup.kt */
    /* loaded from: classes9.dex */
    public interface c {
        void a(mtl.b bVar, int i);
    }

    public static final void a(String str) {
        xnb<String, ssl> xnb = i;
        List<ssl> list = xnb.f12200a.get(str);
        Intrinsics.checkNotNull(list);
        List<ssl> list2 = list;
        l22.i(list2);
        for (ssl ssl : list2) {
            ssl.i();
        }
        List<ssl> remove = xnb.f12200a.remove(str);
        if (remove != null) {
            remove.size();
        }
    }

    @JvmStatic
    @MainThread
    public static final void b(c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "listener");
        if (n) {
            kg8.o("GStartup", "doOnCPUIdle. cpu idled! skip.", null);
        }
        ArrayList arrayList = l;
        if (!arrayList.contains(cVar)) {
            arrayList.add(cVar);
        }
    }

    @JvmStatic
    @MainThread
    public static final void c(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "listener");
        if (m) {
            kg8.o("GStartup", "doOnLaunchActivityCreated. activity launched! skip.", null);
        }
        ArrayList arrayList = k;
        if (!arrayList.contains(bVar)) {
            arrayList.add(bVar);
        }
    }

    @JvmOverloads
    public static void d(mtl mtl) {
        Intrinsics.checkNotNullParameter(mtl, "task");
        if (f) {
            mtl.i();
            return;
        }
        synchronized (b) {
            j.add(mtl);
        }
    }

    /* compiled from: GStartup.kt */
    @SourceDebugExtension({"SMAP\nGStartup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GStartup.kt\ncom/oplus/gallery/foundation/gstartup/GStartup$GroupExecuteListener\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,336:1\n1#2:337\n*E\n"})
    /* renamed from: com.oplus.gallery.foundation.gstartup.a$a  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public static final class C0767a implements gae {
        @Override // com.oplus.aiunit.vision.gae
        public final void a(String str) {
            Intrinsics.checkNotNullParameter(str, "taskName");
            synchronized (a.c) {
                a.h.add(str);
                if (a.i.f12200a.containsKey(str)) {
                    a.a(str);
                }
                Unit unit = Unit.INSTANCE;
            }
        }

        @Override // com.oplus.aiunit.vision.gae
        public final void b() {
            synchronized (a.b) {
                ArrayList arrayList = a.j;
                if (!arrayList.isEmpty()) {
                    l22.i(arrayList);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((ssl) it.next()).i();
                    }
                    arrayList.clear();
                }
                Unit unit = Unit.INSTANCE;
            }
            synchronized (a.c) {
                a.h.clear();
            }
        }

        @Override // com.oplus.aiunit.vision.gae
        public final void c() {
        }
    }
}
