package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: KotlinExt.kt */
/* loaded from: classes8.dex */
public final class xfb extends Lambda implements Function2<Object, Object, Unit> {
    final /* synthetic */ Function1<Object, Unit> $observer;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xfb(Function1<Object, Unit> function1) {
        super(2);
        this.$observer = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final void invoke(Object obj, Object obj2) {
        this.$observer.invoke(obj2);
    }
}
