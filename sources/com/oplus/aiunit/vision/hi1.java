package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AvTrackCompositor.kt */
/* loaded from: classes9.dex */
public final class hi1 extends Lambda implements Function0<String> {
    final /* synthetic */ oi1 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hi1(oi1 oi1) {
        super(0);
        this.this$0 = oi1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return vdo.a(new StringBuilder("[addAsset], sessionName = "), this.this$0.d.f8285a, ", addAsset bitmap");
    }
}
