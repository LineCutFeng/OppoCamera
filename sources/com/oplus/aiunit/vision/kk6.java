package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.jk6;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorImageTransitionManager.kt */
/* loaded from: classes10.dex */
public final class kk6 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function0<Unit> $onStart;
    final /* synthetic */ jk6 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kk6(jk6 jk6, Function0<Unit> function0) {
        super(0);
        this.this$0 = jk6;
        this.$onStart = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.this$0.h = jk6.a.ENTER_RUNNING;
        Function0<Unit> function0 = this.$onStart;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
