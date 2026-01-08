package com.oplus.aiunit.vision;

import io.reactivex.exceptions.CompositeException;
import retrofit2.adapter.rxjava2.HttpException;

/* compiled from: BodyObservable.java */
/* loaded from: classes3.dex */
public final class d92<T> extends jsd<T> {

    /* renamed from: a  reason: collision with root package name */
    public final jsd<nyi<T>> f3162a;

    /* compiled from: BodyObservable.java */
    /* loaded from: classes3.dex */
    public static class a<R> implements vsd<nyi<R>> {

        /* renamed from: a  reason: collision with root package name */
        public final vsd<? super R> f3163a;
        public boolean b;

        public a(vsd<? super R> vsd) {
            this.f3163a = vsd;
        }

        /* JADX DEBUG: Type inference failed for r4v2. Raw type applied. Possible types: R, ? super R */
        /* renamed from: a */
        public final void onNext(nyi<R> nyi) {
            boolean b = nyi.b();
            vsd<? super R> vsd = this.f3163a;
            if (b) {
                vsd.onNext((R) nyi.b);
                return;
            }
            this.b = true;
            HttpException httpException = new HttpException(nyi);
            try {
                vsd.onError(httpException);
            } catch (Throwable th) {
                hel.i(th);
                h8j.a(new CompositeException(httpException, th));
            }
        }

        @Override // com.oplus.aiunit.vision.vsd
        public final void onComplete() {
            if (!this.b) {
                this.f3163a.onComplete();
            }
        }

        @Override // com.oplus.aiunit.vision.vsd
        public final void onError(Throwable th) {
            if (!this.b) {
                this.f3163a.onError(th);
                return;
            }
            AssertionError assertionError = new AssertionError("This should never happen! Report as a bug with the full stacktrace.");
            assertionError.initCause(th);
            h8j.a(assertionError);
        }

        @Override // com.oplus.aiunit.vision.vsd
        public final void onSubscribe(mm5 mm5) {
            this.f3163a.onSubscribe(mm5);
        }
    }

    public d92(jsd<nyi<T>> jsd) {
        this.f3162a = jsd;
    }

    @Override // com.oplus.aiunit.vision.jsd
    public final void b(vsd<? super T> vsd) {
        this.f3162a.a(new a(vsd));
    }
}
