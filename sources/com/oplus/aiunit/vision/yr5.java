package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DoodleVM.kt */
/* loaded from: classes10.dex */
public final class yr5 extends Lambda implements Function0<String> {
    final /* synthetic */ tr5 $arg;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yr5(tr5 tr5) {
        super(0);
        this.$arg = tr5;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[update change ui config] arg: isFirstConfigChanged = " + this.$arg.i + ", isConfigChanged = " + this.$arg.j;
    }
}
