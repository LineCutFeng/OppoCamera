package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditInfoObserver.kt */
/* loaded from: classes10.dex */
public final class y16 extends Lambda implements Function0<String> {
    final /* synthetic */ Long $oldTagFlags;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y16(Long l) {
        super(0);
        this.$oldTagFlags = l;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "isBecomeParametric, oldTagFlags=" + this.$oldTagFlags + ", oldTagFlags=" + rr4.a(this.$oldTagFlags);
    }
}
