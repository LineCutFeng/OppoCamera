package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.util.ext.LazyObservable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* compiled from: DelegatesEx.kt */
/* loaded from: classes9.dex */
public class wu8<T> implements LazyObservable<T> {

    /* renamed from: a  reason: collision with root package name */
    public final Function0<T> f11862a;
    public final Function2<T, T, Unit> b;
    public T c;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function0<? extends T> */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function2<? super T, ? super T, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public wu8(Function0<? extends T> function0, Function2<? super T, ? super T, Unit> function2) {
        Intrinsics.checkNotNullParameter(function0, "initializer");
        this.f11862a = function0;
        this.b = function2;
    }

    @Override // com.oplus.gallery.foundation.util.ext.LazyObservable
    public T getValue(Object obj, KProperty<?> kProperty) {
        Intrinsics.checkNotNullParameter(kProperty, "property");
        if (this.c == null) {
            this.c = this.f11862a.invoke();
        }
        return this.c;
    }

    @Override // com.oplus.gallery.foundation.util.ext.LazyObservable
    public void setValue(Object obj, KProperty<?> kProperty, T t) {
        Intrinsics.checkNotNullParameter(kProperty, "property");
        T t2 = this.c;
        if (!Intrinsics.areEqual(t, t2)) {
            this.c = t;
            Function2<T, T, Unit> function2 = this.b;
            if (function2 != null) {
                function2.invoke(t, t2);
            }
        }
    }
}
