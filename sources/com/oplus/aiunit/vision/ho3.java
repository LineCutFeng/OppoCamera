package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudPageHelper.kt */
/* loaded from: classes9.dex */
public final class ho3 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function0<Unit> $isSuccessCallback;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ho3(Function0<Unit> function0) {
        super(0);
        this.$isSuccessCallback = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Function0<Unit> function0 = this.$isSuccessCallback;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
