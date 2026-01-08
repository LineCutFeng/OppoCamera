package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: SearchImpl.kt */
/* loaded from: classes9.dex */
public final class rjj extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.IntRef $sleepTimes;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rjj(Ref.IntRef intRef) {
        super(0);
        this.$sleepTimes = intRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[checkSearchCondition] wait kit init " + (((long) this.$sleepTimes.element) * 25);
    }
}
