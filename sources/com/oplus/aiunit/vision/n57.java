package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EliminateVM.kt */
/* loaded from: classes10.dex */
public final class n57 extends Lambda implements Function0<String> {
    final /* synthetic */ w37 $value;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n57(w37 w37) {
        super(0);
        this.$value = w37;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[currentEliminateStatus] status:" + this.$value;
    }
}
