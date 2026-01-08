package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* compiled from: DelegatesEx.kt */
/* loaded from: classes9.dex */
public final class vnl<T> extends wu8<T> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vnl(Function0<? extends T> function0, Function2<? super T, ? super T, Unit> function2) {
        super(function0, function2);
        Intrinsics.checkNotNullParameter(function0, "initializer");
    }

    @Override // com.oplus.aiunit.vision.wu8, com.oplus.gallery.foundation.util.ext.LazyObservable
    public final T getValue(Object obj, KProperty<?> kProperty) {
        T t;
        Intrinsics.checkNotNullParameter(kProperty, "property");
        synchronized (this) {
            t = (T) super.getValue(obj, kProperty);
        }
        return t;
    }

    @Override // com.oplus.aiunit.vision.wu8, com.oplus.gallery.foundation.util.ext.LazyObservable
    public final void setValue(Object obj, KProperty<?> kProperty, T t) {
        Intrinsics.checkNotNullParameter(kProperty, "property");
        synchronized (this) {
            super.setValue(obj, kProperty, t);
            Unit unit = Unit.INSTANCE;
        }
    }
}
