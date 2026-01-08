package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* compiled from: SharePreferenceHelper.kt */
/* loaded from: classes11.dex */
public final class l8k {
    public static final boolean c;
    public static final String d;
    public static final Lazy e;
    public static final Lazy f;
    public static final Lazy g;

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ KProperty[] f6662a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(l8k.class), "context", "getContext()Landroid/content/Context;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(l8k.class), "preferenceImpl", "getPreferenceImpl()Lcom/oplus/nearx/track/internal/storage/sp/ISharePrefercence;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(l8k.class), "sharePreferenceProcessImpl", "getSharePreferenceProcessImpl()Lcom/oplus/nearx/track/internal/storage/sp/ISharePrefercence;"))};
    public static final l8k h = new l8k();
    public static final ConcurrentHashMap<Long, ama> b = new ConcurrentHashMap<>();

    /* compiled from: SharePreferenceHelper.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<Context> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Context invoke() {
            return h79.b();
        }
    }

    /* compiled from: SharePreferenceHelper.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<m8k> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final m8k invoke() {
            l8k.h.getClass();
            KProperty kProperty = l8k.f6662a[0];
            return new m8k((Context) l8k.e.getValue(), l8k.d);
        }
    }

    /* compiled from: SharePreferenceHelper.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<f5i> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final f5i invoke() {
            l8k.h.getClass();
            KProperty kProperty = l8k.f6662a[0];
            return new f5i((Context) l8k.e.getValue(), l8k.d);
        }
    }

    static {
        String str;
        boolean z = h79.e;
        c = z;
        h5i.d.getClass();
        if (h5i.c() || !z) {
            str = "track_preference";
        } else {
            str = lda.b("track_preference_", h5i.a());
        }
        d = str;
        e = LazyKt.lazy(a.INSTANCE);
        f = LazyKt.lazy(b.INSTANCE);
        g = LazyKt.lazy(c.INSTANCE);
    }

    public static String a(long j) {
        h5i.d.getClass();
        if (h5i.c() || !c) {
            return aw.a("track_preference_", j);
        }
        String a2 = h5i.a();
        return "track_preference_" + a2 + '_' + j;
    }

    @JvmStatic
    public static final ama b() {
        boolean z = c;
        KProperty[] kPropertyArr = f6662a;
        l8k l8k = h;
        if (z) {
            l8k.getClass();
            KProperty kProperty = kPropertyArr[1];
            return (ama) f.getValue();
        }
        l8k.getClass();
        KProperty kProperty2 = kPropertyArr[2];
        return (ama) g.getValue();
    }

    @JvmStatic
    public static final ama c(long j) {
        ama ama;
        ConcurrentHashMap<Long, ama> concurrentHashMap = b;
        ama ama2 = concurrentHashMap.get(Long.valueOf(j));
        if (ama2 != null) {
            return ama2;
        }
        h.getClass();
        if (concurrentHashMap.get(Long.valueOf(j)) == null) {
            Long valueOf = Long.valueOf(j);
            if (c) {
                ama = new m8k(h79.b(), a(j));
            } else {
                ama = new f5i(h79.b(), a(j));
            }
            concurrentHashMap.putIfAbsent(valueOf, ama);
        }
        ama ama3 = concurrentHashMap.get(Long.valueOf(j));
        if (ama3 == null) {
            Intrinsics.throwNpe();
        }
        return ama3;
    }
}
