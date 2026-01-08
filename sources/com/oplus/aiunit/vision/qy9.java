package com.oplus.aiunit.vision;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HeyServiceManager.kt */
/* loaded from: classes6.dex */
public final class qy9 {

    /* renamed from: a  reason: collision with root package name */
    public final ConcurrentHashMap f9212a = new ConcurrentHashMap();

    public final <T> void a(Class<T> cls, T t) {
        Intrinsics.checkNotNullParameter(cls, "clazz");
        if (t == null) {
            return;
        }
        if (cls.isInstance(t)) {
            ConcurrentHashMap concurrentHashMap = this.f9212a;
            String name = cls.getName();
            Intrinsics.checkNotNullExpressionValue(name, "clazz.name");
            concurrentHashMap.put(name, t);
            return;
        }
        throw new IllegalArgumentException("make sure you have correct service, current " + t + " is not instance of " + cls);
    }
}
