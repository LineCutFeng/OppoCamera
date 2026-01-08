package io.reactivex.internal.operators.observable;

import com.oplus.aiunit.vision.hel;
import com.oplus.aiunit.vision.lsd;
import com.oplus.aiunit.vision.mm5;
import com.oplus.aiunit.vision.msd;
import com.oplus.aiunit.vision.vsd;
import com.oplus.aiunit.vision.zc8;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes4.dex */
public final class ObservableGroupBy$GroupByObserver<T, K, V> extends AtomicInteger implements vsd<T>, mm5 {
    static final Object NULL_KEY = new Object();
    private static final long serialVersionUID = -3688291656102519502L;
    final vsd<? super lsd> actual;
    final int bufferSize;
    final boolean delayError;
    final zc8<? super T, ? extends K> keySelector;
    mm5 s;
    final zc8<? super T, ? extends V> valueSelector;
    final AtomicBoolean cancelled = new AtomicBoolean();
    final Map<Object, lsd<K, V>> groups = new ConcurrentHashMap();

    public ObservableGroupBy$GroupByObserver(vsd<? super lsd> vsd, zc8<? super T, ? extends K> zc8, zc8<? super T, ? extends V> zc82, int i, boolean z) {
        this.actual = vsd;
        this.keySelector = zc8;
        this.valueSelector = zc82;
        this.bufferSize = i;
        this.delayError = z;
        lazySet(1);
    }

    public void cancel(K k) {
        if (k == null) {
            k = (K) NULL_KEY;
        }
        this.groups.remove(k);
        if (decrementAndGet() == 0) {
            this.s.dispose();
        }
    }

    @Override // com.oplus.aiunit.vision.mm5
    public void dispose() {
        if (this.cancelled.compareAndSet(false, true) && decrementAndGet() == 0) {
            this.s.dispose();
        }
    }

    public boolean isDisposed() {
        return this.cancelled.get();
    }

    @Override // com.oplus.aiunit.vision.vsd
    public void onComplete() {
        ArrayList arrayList = new ArrayList(this.groups.values());
        this.groups.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((lsd) it.next()).b.onComplete();
        }
        this.actual.onComplete();
    }

    @Override // com.oplus.aiunit.vision.vsd
    public void onError(Throwable th) {
        ArrayList arrayList = new ArrayList(this.groups.values());
        this.groups.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((lsd) it.next()).b.onError(th);
        }
        this.actual.onError(th);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: com.oplus.aiunit.vision.msd<V, K> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.vsd
    public void onNext(T t) {
        Object obj;
        try {
            Object apply = this.keySelector.apply(t);
            if (apply != null) {
                obj = apply;
            } else {
                obj = NULL_KEY;
            }
            lsd<K, V> lsd = this.groups.get(obj);
            if (lsd == null) {
                if (!this.cancelled.get()) {
                    lsd = new lsd<>(apply, new msd(this.bufferSize, this, apply, this.delayError));
                    this.groups.put(obj, lsd);
                    getAndIncrement();
                    this.actual.onNext(lsd);
                } else {
                    return;
                }
            }
            try {
                Object apply2 = this.valueSelector.apply(t);
                if (apply2 != null) {
                    lsd.b.onNext(apply2);
                    return;
                }
                throw new NullPointerException("The value supplied is null");
            } catch (Throwable th) {
                hel.i(th);
                this.s.dispose();
                onError(th);
            }
        } catch (Throwable th2) {
            hel.i(th2);
            this.s.dispose();
            onError(th2);
        }
    }

    @Override // com.oplus.aiunit.vision.vsd
    public void onSubscribe(mm5 mm5) {
        if (DisposableHelper.validate(this.s, mm5)) {
            this.s = mm5;
            this.actual.onSubscribe(this);
        }
    }
}
