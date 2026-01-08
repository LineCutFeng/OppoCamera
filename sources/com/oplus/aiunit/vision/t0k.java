package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SessionStack.kt */
/* loaded from: classes10.dex */
public final class t0k extends Lambda implements Function0<String> {
    final /* synthetic */ nzj<?> $session;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t0k(nzj<?> nzj) {
        super(0);
        this.$session = nzj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "bringToFront: " + this.$session;
    }
}
