package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuExecutor.kt */
/* loaded from: classes8.dex */
public final class i9g extends Lambda implements Function0<Unit> {
    final /* synthetic */ int $action;
    final /* synthetic */ Function1<Integer, Unit> $onDone;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i9g(Function1<? super Integer, Unit> function1, int i) {
        super(0);
        this.$onDone = function1;
        this.$action = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$onDone.invoke(Integer.valueOf(this.$action));
    }
}
