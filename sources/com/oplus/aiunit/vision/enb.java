package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LiftShiftProductTracker.kt */
/* loaded from: classes8.dex */
public final class enb extends Lambda implements Function0<String> {
    final /* synthetic */ String $lnsAction;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public enb(String str) {
        super(0);
        this.$lnsAction = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[trackLnSOperationEvent], lnsAction=" + this.$lnsAction;
    }
}
