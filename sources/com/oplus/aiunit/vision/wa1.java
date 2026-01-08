package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.util.ext.LazyObservable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.UnaryOperator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* compiled from: DelegatesEx.kt */
/* loaded from: classes9.dex */
public final class wa1<T> implements LazyObservable<T> {

    /* renamed from: a  reason: collision with root package name */
    public final Function0<T> f11614a;
    public final Function2<T, T, Unit> b;
    public final AtomicReference<T> c = new AtomicReference<>(null);

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function0<? extends T> */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function2<? super T, ? super T, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public wa1(Function0<? extends T> function0, Function2<? super T, ? super T, Unit> function2) {
        Intrinsics.checkNotNullParameter(function0, "initializer");
        this.f11614a = function0;
        this.b = function2;
    }

    @Override // com.oplus.gallery.foundation.util.ext.LazyObservable
    public final T getValue(Object obj, KProperty<?> kProperty) {
        Intrinsics.checkNotNullParameter(kProperty, "property");
        AtomicReference<T> atomicReference = this.c;
        T t = atomicReference.get();
        if (t == null) {
            return atomicReference.updateAndGet(new UnaryOperator() { // from class: com.oplus.aiunit.vision.va1
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    wa1 wa1 = wa1.this;
                    Intrinsics.checkNotNullParameter(wa1, "this$0");
                    if (obj2 == null) {
                        return wa1.f11614a.invoke();
                    }
                    return obj2;
                }
            });
        }
        return t;
    }

    @Override // com.oplus.gallery.foundation.util.ext.LazyObservable
    public final void setValue(Object obj, KProperty<?> kProperty, T t) {
        Intrinsics.checkNotNullParameter(kProperty, "property");
        AtomicReference<T> atomicReference = this.c;
        T t2 = atomicReference.get();
        if (!Intrinsics.areEqual(t, t2)) {
            atomicReference.set(t);
            Function2<T, T, Unit> function2 = this.b;
            if (function2 != null) {
                function2.invoke(t, t2);
            }
        }
    }
}
