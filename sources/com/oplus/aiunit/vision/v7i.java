package com.oplus.aiunit.vision;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProviderPool.kt */
/* loaded from: classes10.dex */
public final class v7i {

    /* renamed from: a  reason: collision with root package name */
    public static final ConcurrentHashMap<Class<?>, Object> f11126a = new ConcurrentHashMap<>();

    public static Object a(Class cls, gaa gaa) {
        Intrinsics.checkNotNullParameter(cls, "clazz");
        Intrinsics.checkNotNullParameter(gaa, "factory");
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = f11126a;
        Object obj = concurrentHashMap.get(cls);
        Object obj2 = null;
        if (obj == null) {
            obj = null;
        }
        if (obj != null) {
            return obj;
        }
        synchronized (concurrentHashMap) {
            try {
                Result.Companion companion = Result.Companion;
                Object r1 = Result.m99constructorimpl(concurrentHashMap.get(cls));
                Throwable r3 = Result.m102exceptionOrNullimpl(r1);
                if (r3 != null) {
                    kg8.o("ProviderPool", "get: ", r3);
                }
                if (Result.m105isFailureimpl(r1)) {
                    r1 = null;
                }
                if (r1 == null) {
                    Object create = gaa.create(cls);
                    if (create != null) {
                        f11126a.put(cls, create);
                        obj2 = create;
                    }
                } else {
                    obj2 = r1;
                }
            }
        }
        return obj2;
    }
}
