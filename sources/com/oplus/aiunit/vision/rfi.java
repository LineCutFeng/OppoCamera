package com.oplus.aiunit.vision;

import androidx.annotation.VisibleForTesting;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RealBus.kt */
@VisibleForTesting(otherwise = 3)
@SourceDebugExtension({"SMAP\nRealBus.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealBus.kt\ncom/oplus/gallery/bus_lib/RealBus\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,129:1\n1855#2:130\n1856#2:138\n1855#2,2:139\n1855#2:141\n1856#2:144\n372#3,7:131\n215#4,2:142\n*S KotlinDebug\n*F\n+ 1 RealBus.kt\ncom/oplus/gallery/bus_lib/RealBus\n*L\n52#1:130\n52#1:138\n71#1:139,2\n94#1:141\n94#1:144\n53#1:131,7\n95#1:142,2\n*E\n"})
/* loaded from: classes8.dex */
public final class rfi {
    public static final Map<Integer, oda> f = MapsKt.mapOf(TuplesKt.to(0, new xb3()), TuplesKt.to(1, new vb3()));

    /* renamed from: a  reason: collision with root package name */
    public final ReentrantReadWriteLock f9452a = new ReentrantReadWriteLock();
    public final HashMap<Class<?>, Set<g0d>> b = new HashMap<>();
    public final HashMap<Object, Set<g0d>> c = new HashMap<>();
    public final HashMap<Class<?>, Object> d = new HashMap<>();
    public final HashMap<g0d, WeakHashMap<Object, Object>> e = new HashMap<>();

    public static void a(g0d g0d, Object obj, Object obj2) {
        g0d.getClass();
        Intrinsics.checkNotNullParameter(obj, "subscriber");
        Intrinsics.checkNotNullParameter(obj2, "param");
        int i = g0d.c;
        if (i == 1) {
            gh2.f4583a.post(new Runnable(obj, obj2) { // from class: com.oplus.aiunit.vision.f0d
                public final /* synthetic */ Object b;
                public final /* synthetic */ Object c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    g0d g0d2 = g0d.this;
                    Intrinsics.checkNotNullParameter(g0d2, "this$0");
                    Object obj3 = this.b;
                    Intrinsics.checkNotNullParameter(obj3, "$subscriber");
                    Object obj4 = this.c;
                    Intrinsics.checkNotNullParameter(obj4, "$param");
                    g0d2.f4359a.invoke(obj3, obj4);
                }
            });
        } else if (i != 2) {
            g0d.f4359a.invoke(obj, obj2);
        } else {
            gh2.b.post(new b68(1, g0d, obj, obj2));
        }
    }

    public final void b(Object obj) {
        ReentrantReadWriteLock.ReadLock readLock = this.f9452a.readLock();
        readLock.lock();
        try {
            Set<g0d> set = this.b.get(obj.getClass());
            if (set != null) {
                Intrinsics.checkNotNull(set);
                for (g0d g0d : set) {
                    WeakHashMap<Object, Object> weakHashMap = this.e.get(g0d);
                    if (weakHashMap != null) {
                        Intrinsics.checkNotNull(weakHashMap);
                        for (Map.Entry<Object, Object> entry : weakHashMap.entrySet()) {
                            Object value = entry.getValue();
                            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                            a(g0d, value, obj);
                        }
                    }
                }
                Unit unit = Unit.INSTANCE;
            }
        } finally {
            readLock.unlock();
        }
    }

    public final void c(int i, Object obj) {
        int i2;
        HashSet<g0d> a2;
        Intrinsics.checkNotNullParameter(obj, "subscriber");
        ReentrantReadWriteLock reentrantReadWriteLock = this.f9452a;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i3 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i2 = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i2 = 0;
        }
        for (int i4 = 0; i4 < i2; i4++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            oda oda = f.get(Integer.valueOf(i));
            if (oda == null || (a2 = oda.a(obj)) == null) {
                kg8.o("RealPipeline", "register: no found method @Subscribe", null);
            } else {
                d(obj);
                this.c.put(obj, a2);
                for (g0d g0d : a2) {
                    HashMap<Class<?>, Set<g0d>> hashMap = this.b;
                    Class<?> cls = g0d.f4359a.getParameterTypes()[0];
                    Intrinsics.checkNotNullExpressionValue(cls, "get(...)");
                    Set<g0d> set = hashMap.get(cls);
                    if (set == null) {
                        set = new LinkedHashSet<>();
                        hashMap.put(cls, set);
                    }
                    set.add(g0d);
                    if (g0d.b) {
                        ReentrantReadWriteLock.ReadLock readLock2 = reentrantReadWriteLock.readLock();
                        readLock2.lock();
                        HashMap<Class<?>, Object> hashMap2 = this.d;
                        Class<?> cls2 = g0d.f4359a.getParameterTypes()[0];
                        Intrinsics.checkNotNullExpressionValue(cls2, "get(...)");
                        Object obj2 = hashMap2.get(cls2);
                        if (obj2 != null) {
                            Intrinsics.checkNotNull(obj2);
                            a(g0d, obj, obj2);
                        }
                        readLock2.unlock();
                    }
                    this.e.computeIfAbsent(g0d, new pfi(qfi.INSTANCE, 0)).put(obj, obj);
                }
                Unit unit = Unit.INSTANCE;
            }
            while (i3 < i2) {
                readLock.lock();
                i3++;
            }
            writeLock.unlock();
        } catch (Throwable th) {
            while (i3 < i2) {
                readLock.lock();
                i3++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    public final void d(Object obj) {
        int i;
        Intrinsics.checkNotNullParameter(obj, "subscriber");
        ReentrantReadWriteLock reentrantReadWriteLock = this.f9452a;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            Set<g0d> remove = this.c.remove(obj);
            if (remove != null) {
                Intrinsics.checkNotNull(remove);
                for (g0d g0d : remove) {
                    WeakHashMap<Object, Object> weakHashMap = this.e.get(g0d);
                    if (!(weakHashMap == null || weakHashMap.remove(obj) == null)) {
                        kg8.K("RealPipeline", "unregister: subscriber class: " + obj.getClass() + ". obj is " + obj, null);
                    }
                }
                Unit unit = Unit.INSTANCE;
            }
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
        } catch (Throwable th) {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
            throw th;
        }
    }
}
