package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SafeBoxProgressDialog.kt */
/* loaded from: classes8.dex */
public final class x9j extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function0<Unit> $onCancel;
    final /* synthetic */ h6i $this_apply;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x9j(Function0<Unit> function0, h6i h6i) {
        super(0);
        this.$onCancel = function0;
        this.$this_apply = h6i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Function0<Unit> function0 = this.$onCancel;
        if (function0 != null) {
            function0.invoke();
        }
        this.$this_apply.b();
    }
}
