package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ProXDRProcessorImpl.kt */
/* loaded from: classes10.dex */
public final class u4i extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $it;
    final /* synthetic */ p4i this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u4i(boolean z, p4i p4i) {
        super(0);
        this.$it = z;
        this.this$0 = p4i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[openLib] isOpenLibSuccess = " + this.$it + ", libPath = " + ((tt7) this.this$0.b.getValue()).f();
    }
}
