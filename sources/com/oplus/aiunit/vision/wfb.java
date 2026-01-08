package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: KotlinExt.kt */
/* loaded from: classes8.dex */
public final class wfb extends Lambda implements Function2<Object, Object, Unit> {
    final /* synthetic */ Function0<Unit> $observer;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wfb(Function0<Unit> function0) {
        super(2);
        this.$observer = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final void invoke(Object obj, Object obj2) {
        this.$observer.invoke();
    }
}
