package com.google.common.cache;

import com.google.common.base.Function;
import com.google.common.cache.LocalCache;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class b implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LocalCache.LoadingValueReference f1408a;

    public /* synthetic */ b(LocalCache.LoadingValueReference loadingValueReference) {
        this.f1408a = loadingValueReference;
    }

    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        return this.f1408a.lambda$loadFuture$0(obj);
    }
}
