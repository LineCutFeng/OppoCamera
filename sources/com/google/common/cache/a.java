package com.google.common.cache;

import com.google.common.cache.CacheLoader;
import java.util.concurrent.Callable;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class a implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CacheLoader f1407a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a(CacheLoader cacheLoader, Object obj, Object obj2) {
        this.f1407a = cacheLoader;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return CacheLoader.AnonymousClass1.lambda$reload$0(this.f1407a, this.b, this.c);
    }
}
