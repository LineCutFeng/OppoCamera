package com.oplus.aiunit.vision;

/* compiled from: ObservableGroupBy.java */
/* loaded from: classes4.dex */
public final class lsd<K, T> extends jsd<Object> {

    /* renamed from: a  reason: collision with root package name */
    public final Object f6899a;
    public final msd<T, K> b;

    public lsd(K k, msd<T, K> msd) {
        this.f6899a = k;
        this.b = msd;
    }

    @Override // com.oplus.aiunit.vision.jsd
    public final void b(vsd<? super T> vsd) {
        this.b.subscribe(vsd);
    }
}
