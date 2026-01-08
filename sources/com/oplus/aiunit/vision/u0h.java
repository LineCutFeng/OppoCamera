package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoTipsOverlay.kt */
/* loaded from: classes9.dex */
public final class u0h extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function0<Unit> $onHideAnimCompleted;
    final /* synthetic */ w0h this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u0h(Function0<Unit> function0, w0h w0h) {
        super(0);
        this.$onHideAnimCompleted = function0;
        this.this$0 = w0h;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$onHideAnimCompleted.invoke();
        this.this$0.b.pauseAnimation();
    }
}
