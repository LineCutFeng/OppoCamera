package com.oplus.aiunit.vision;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: Invocation.java */
/* loaded from: classes3.dex */
public final class g9b {

    /* renamed from: a  reason: collision with root package name */
    public final Method f4478a;
    public final List<?> b;

    public g9b(Method method, ArrayList arrayList) {
        this.f4478a = method;
        this.b = Collections.unmodifiableList(arrayList);
    }

    public final String toString() {
        Method method = this.f4478a;
        return String.format("%s.%s() %s", method.getDeclaringClass().getName(), method.getName(), this.b);
    }
}
