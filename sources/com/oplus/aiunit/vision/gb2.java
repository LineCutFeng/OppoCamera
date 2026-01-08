package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.helper.f0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class gb2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function0<Unit> $confirmedCallback;
    final /* synthetic */ f0 $dialogDelegate;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gb2(f0 f0Var, Function0<Unit> function0) {
        super(0);
        this.$dialogDelegate = f0Var;
        this.$confirmedCallback = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Function0<Unit> function0 = this.$dialogDelegate.f13569a;
        if (function0 != null) {
            function0.invoke();
        }
        Function0<Unit> function02 = this.$confirmedCallback;
        if (function02 != null) {
            function02.invoke();
        }
    }
}
