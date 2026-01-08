package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDetailsOverlay.kt */
/* loaded from: classes9.dex */
public final class spf extends Lambda implements Function0<String> {
    final /* synthetic */ lpf this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public spf(lpf lpf) {
        super(0);
        this.this$0 = lpf;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[pageTransitionPresented] slot = " + this.this$0.o();
    }
}
