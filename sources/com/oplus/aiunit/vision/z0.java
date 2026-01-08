package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeCoreViewManager.kt */
/* loaded from: classes10.dex */
public final class z0 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function0<Unit> $endCallback;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z0(Function0<Unit> function0) {
        super(0);
        this.$endCallback = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$endCallback.invoke();
    }
}
