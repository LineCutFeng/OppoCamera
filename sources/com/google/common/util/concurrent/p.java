package com.google.common.util.concurrent;

import com.google.common.util.concurrent.SimpleTimeLimiter;
import java.lang.reflect.Method;
import java.util.concurrent.Callable;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class p implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Method f1478a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object[] c;

    public /* synthetic */ p(Object obj, Method method, Object[] objArr) {
        this.f1478a = method;
        this.b = obj;
        this.c = objArr;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return SimpleTimeLimiter.AnonymousClass1.a(this.b, this.f1478a, this.c);
    }
}
