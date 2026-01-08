package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BorderVM.kt */
/* loaded from: classes10.dex */
public final class t92 extends Lambda implements Function0<String> {
    final /* synthetic */ r92 $arg;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t92(r92 r92) {
        super(0);
        this.$arg = r92;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "borderUiBeanReq onSingleReply " + this.$arg;
    }
}
