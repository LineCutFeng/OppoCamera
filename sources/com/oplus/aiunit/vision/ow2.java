package com.oplus.aiunit.vision;

import io.reactivex.exceptions.CompositeException;

/* compiled from: CallExecuteObservable.java */
/* loaded from: classes3.dex */
public final class ow2<T> extends jsd<nyi<T>> {

    /* renamed from: a  reason: collision with root package name */
    public final xv2<T> f8250a;

    /* compiled from: CallExecuteObservable.java */
    /* loaded from: classes3.dex */
    public static final class a implements mm5 {

        /* renamed from: a  reason: collision with root package name */
        public final xv2<?> f8251a;
        public volatile boolean b;

        public a(xv2<?> xv2) {
            this.f8251a = xv2;
        }

        @Override // com.oplus.aiunit.vision.mm5
        public final void dispose() {
            this.b = true;
            this.f8251a.cancel();
        }
    }

    public ow2(pvd pvd) {
        this.f8250a = pvd;
    }

    @Override // com.oplus.aiunit.vision.jsd
    public final void b(vsd<? super nyi<T>> vsd) {
        Throwable th;
        boolean z;
        xv2<T> clone = this.f8250a.mo54clone();
        a aVar = new a(clone);
        vsd.onSubscribe(aVar);
        if (!aVar.b) {
            try {
                nyi<T> execute = clone.execute();
                if (!aVar.b) {
                    vsd.onNext(execute);
                }
                if (!aVar.b) {
                    try {
                        vsd.onComplete();
                    } catch (Throwable th2) {
                        th = th2;
                        z = true;
                        hel.i(th);
                        if (z) {
                            h8j.a(th);
                        } else if (!aVar.b) {
                            try {
                                vsd.onError(th);
                            } catch (Throwable th3) {
                                hel.i(th3);
                                h8j.a(new CompositeException(th, th3));
                            }
                        }
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                z = false;
            }
        }
    }
}
