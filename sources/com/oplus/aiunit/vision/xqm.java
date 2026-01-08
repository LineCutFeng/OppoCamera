package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformRemember.kt */
/* loaded from: classes10.dex */
public final class xqm extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function1<Boolean, Unit> $onRestored;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xqm(Function1<? super Boolean, Unit> function1) {
        super(0);
        this.$onRestored = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$onRestored.invoke(Boolean.TRUE);
    }
}
