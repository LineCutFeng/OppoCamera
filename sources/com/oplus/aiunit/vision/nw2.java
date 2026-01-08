package com.oplus.aiunit.vision;

import io.reactivex.exceptions.CompositeException;

/* compiled from: CallEnqueueObservable.java */
/* loaded from: classes3.dex */
public final class nw2<T> extends jsd<nyi<T>> {

    /* renamed from: a  reason: collision with root package name */
    public final xv2<T> f7799a;

    /* compiled from: CallEnqueueObservable.java */
    /* loaded from: classes3.dex */
    public static final class a<T> implements mm5, ax2<T> {

        /* renamed from: a  reason: collision with root package name */
        public final xv2<?> f7800a;
        public final vsd<? super nyi<T>> b;
        public volatile boolean c;
        public boolean d = false;

        public a(xv2<?> xv2, vsd<? super nyi<T>> vsd) {
            this.f7800a = xv2;
            this.b = vsd;
        }

        @Override // com.oplus.aiunit.vision.mm5
        public final void dispose() {
            this.c = true;
            this.f7800a.cancel();
        }

        @Override // com.oplus.aiunit.vision.ax2
        public final void onFailure(xv2<T> xv2, Throwable th) {
            if (!xv2.isCanceled()) {
                try {
                    this.b.onError(th);
                } catch (Throwable th2) {
                    hel.i(th2);
                    h8j.a(new CompositeException(th, th2));
                }
            }
        }

        @Override // com.oplus.aiunit.vision.ax2
        public final void onResponse(xv2<T> xv2, nyi<T> nyi) {
            if (!this.c) {
                try {
                    this.b.onNext(nyi);
                    if (!this.c) {
                        this.d = true;
                        this.b.onComplete();
                    }
                } catch (Throwable th) {
                    hel.i(th);
                    if (this.d) {
                        h8j.a(th);
                    } else if (!this.c) {
                        try {
                            this.b.onError(th);
                        } catch (Throwable th2) {
                            hel.i(th2);
                            h8j.a(new CompositeException(th, th2));
                        }
                    }
                }
            }
        }
    }

    public nw2(pvd pvd) {
        this.f7799a = pvd;
    }

    @Override // com.oplus.aiunit.vision.jsd
    public final void b(vsd<? super nyi<T>> vsd) {
        xv2<T> clone = this.f7799a.mo54clone();
        a aVar = new a(clone, vsd);
        vsd.onSubscribe(aVar);
        if (!aVar.c) {
            clone.W7(aVar);
        }
    }
}
