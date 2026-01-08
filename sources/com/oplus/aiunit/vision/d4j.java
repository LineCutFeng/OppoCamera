package com.oplus.aiunit.vision;

import io.reactivex.exceptions.CompositeException;

/* compiled from: ResultObservable.java */
/* loaded from: classes3.dex */
public final class d4j<T> extends jsd<q3j> {

    /* renamed from: a  reason: collision with root package name */
    public final jsd<nyi<T>> f3114a;

    /* compiled from: ResultObservable.java */
    /* loaded from: classes3.dex */
    public static class a<R> implements vsd<nyi<R>> {

        /* renamed from: a  reason: collision with root package name */
        public final vsd<? super q3j> f3115a;

        public a(vsd<? super q3j> vsd) {
            this.f3115a = vsd;
        }

        @Override // com.oplus.aiunit.vision.vsd
        public final void onComplete() {
            this.f3115a.onComplete();
        }

        @Override // com.oplus.aiunit.vision.vsd
        public final void onError(Throwable th) {
            vsd<? super q3j> vsd = this.f3115a;
            try {
                if (th != null) {
                    vsd.onNext(new q3j(null, th));
                    vsd.onComplete();
                    return;
                }
                throw new NullPointerException("error == null");
            } catch (Throwable th2) {
                try {
                    vsd.onError(th2);
                } catch (Throwable th3) {
                    hel.i(th3);
                    h8j.a(new CompositeException(th2, th3));
                }
            }
        }

        @Override // com.oplus.aiunit.vision.vsd
        public final void onNext(Object obj) {
            nyi nyi = (nyi) obj;
            if (nyi != null) {
                this.f3115a.onNext(new q3j(nyi, null));
                return;
            }
            throw new NullPointerException("response == null");
        }

        @Override // com.oplus.aiunit.vision.vsd
        public final void onSubscribe(mm5 mm5) {
            this.f3115a.onSubscribe(mm5);
        }
    }

    public d4j(jsd<nyi<T>> jsd) {
        this.f3114a = jsd;
    }

    @Override // com.oplus.aiunit.vision.jsd
    public final void b(vsd<? super q3j> vsd) {
        this.f3114a.a(new a(vsd));
    }
}
