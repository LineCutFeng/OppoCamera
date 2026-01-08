package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LiftShiftProductTracker.kt */
/* loaded from: classes8.dex */
public final class bnb extends Lambda implements Function0<String> {
    final /* synthetic */ String $lnsResult;
    final /* synthetic */ long $longPressTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bnb(long j, String str) {
        super(0);
        this.$longPressTime = j;
        this.$lnsResult = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[trackEnterLnSResultViewEvent], longPressTime=" + this.$longPressTime + ",lnsAction=" + this.$lnsResult;
    }
}
