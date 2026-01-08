package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* compiled from: KotlinExt.kt */
/* loaded from: classes8.dex */
public final class yfb extends ObservableProperty<Object> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function2<Object, Object, Unit> f12539a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yfb(Object obj, Function2 function2, boolean z, boolean z2) {
        super(obj);
        this.f12539a = function2;
        this.b = z2;
        if (z) {
            function2.invoke(obj, obj);
        }
    }

    @Override // kotlin.properties.ObservableProperty
    public final void afterChange(KProperty<?> kProperty, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(kProperty, "property");
        if (this.b || !Intrinsics.areEqual(obj, obj2)) {
            this.f12539a.invoke(obj, obj2);
        }
    }
}
