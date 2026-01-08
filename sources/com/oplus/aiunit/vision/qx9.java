package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import okhttp3.httpdns.IpInfo;

/* compiled from: HeyCenter.kt */
/* loaded from: classes6.dex */
public final class qx9 {
    public final rl5 b;
    public final Context g;
    public final j0c h;
    public static final c k = new c();
    public static final Lazy i = LazyKt.lazy(a.INSTANCE);
    public static final Lazy j = LazyKt.lazy(b.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f9202a = LazyKt.lazy(d.INSTANCE);
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final LinkedHashSet e = new LinkedHashSet();
    public final LinkedHashSet f = new LinkedHashSet();

    /* compiled from: HeyCenter.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<ThreadPoolExecutor> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ThreadPoolExecutor invoke() {
            return new ThreadPoolExecutor(2, 10, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
        }
    }

    /* compiled from: HeyCenter.kt */
    /* loaded from: classes6.dex */
    public static final class b extends Lambda implements Function0<qy9> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final qy9 invoke() {
            return new qy9();
        }
    }

    /* compiled from: HeyCenter.kt */
    /* loaded from: classes6.dex */
    public static final class c {
        public static void a(Class cls, Object obj) {
            Intrinsics.checkNotNullParameter(cls, "clazz");
            ((qy9) qx9.j.getValue()).a(cls, obj);
        }

        public static Object b(Class cls) {
            Intrinsics.checkNotNullParameter(cls, "clazz");
            qy9 qy9 = (qy9) qx9.j.getValue();
            qy9.getClass();
            Intrinsics.checkNotNullParameter(cls, "clazz");
            return qy9.f9212a.get(cls.getName());
        }
    }

    /* compiled from: HeyCenter.kt */
    /* loaded from: classes6.dex */
    public static final class d extends Lambda implements Function0<qy9> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final qy9 invoke() {
            return new qy9();
        }
    }

    public qx9(Context context, j0c j0c) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(j0c, "logger");
        this.g = context;
        this.h = j0c;
        rl5 rl5 = new rl5(j0c);
        this.b = rl5;
        d(fea.class, rl5);
    }

    public final void a(e7a e7a) {
        Intrinsics.checkNotNullParameter(e7a, "interceptor");
        ArrayList arrayList = this.d;
        if (!arrayList.contains(e7a)) {
            arrayList.add(e7a);
        }
    }

    public final <T> T b(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "clazz");
        qy9 qy9 = (qy9) this.f9202a.getValue();
        qy9.getClass();
        Intrinsics.checkNotNullParameter(cls, "clazz");
        return (T) qy9.f9212a.get(cls.getName());
    }

    public final List<IpInfo> c(String str, Integer num, boolean z, String str2, Function1<? super String, ? extends List<IpInfo>> function1) {
        Intrinsics.checkNotNullParameter(str, "hostName");
        Intrinsics.checkNotNullParameter(function1, "localDns");
        ArrayList arrayList = new ArrayList();
        CollectionsKt__MutableCollectionsKt.addAll(arrayList, this.c);
        rl5 rl5 = this.b;
        rl5.getClass();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(rl5);
        Iterator it = rl5.f9525a.iterator();
        while (it.hasNext()) {
            fea fea = (fea) it.next();
            if (fea instanceof e7a) {
                arrayList2.add((e7a) fea);
            }
        }
        CollectionsKt__MutableCollectionsKt.addAll(arrayList, arrayList2);
        j0c j0c = this.h;
        arrayList.add(new a6o(j0c));
        CollectionsKt__MutableCollectionsKt.addAll(arrayList, this.d);
        arrayList.add(new wfi(function1, j0c));
        kp5 kp5 = new kp5(str, num);
        if (str2 == null) {
            str2 = "";
        }
        np5 np5 = new np5(kp5, str2);
        np5.e = z;
        return new vfi(arrayList, np5, 0).a(np5).a();
    }

    public final <T> void d(Class<T> cls, T t) {
        Intrinsics.checkNotNullParameter(cls, "clazz");
        ((qy9) this.f9202a.getValue()).a(cls, t);
    }
}
