package com.oplus.aiunit.vision;

import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MethodInfo.kt */
/* loaded from: classes8.dex */
public final class g0d {

    /* renamed from: a  reason: collision with root package name */
    public final Method f4359a;
    public final boolean b;
    public final int c;

    public g0d(Method method, boolean z, int i) {
        Intrinsics.checkNotNullParameter(method, "method");
        this.f4359a = method;
        this.b = z;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(g0d.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.bus_lib.beans.MethodInfo");
        g0d g0d = (g0d) obj;
        if (Intrinsics.areEqual(this.f4359a.getName(), g0d.f4359a.getName()) && this.c == g0d.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.f4359a.hashCode() * 31) + this.c;
    }
}
