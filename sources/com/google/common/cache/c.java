package com.google.common.cache;

import com.google.common.cache.LocalCache;
import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LocalCache.Segment f1409a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ LocalCache.LoadingValueReference d;
    public final /* synthetic */ ListenableFuture e;

    public /* synthetic */ c(LocalCache.Segment segment, Object obj, int i, LocalCache.LoadingValueReference loadingValueReference, ListenableFuture listenableFuture) {
        this.f1409a = segment;
        this.b = obj;
        this.c = i;
        this.d = loadingValueReference;
        this.e = listenableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1409a.lambda$loadAsync$0(this.b, this.c, this.d, this.e);
    }
}
