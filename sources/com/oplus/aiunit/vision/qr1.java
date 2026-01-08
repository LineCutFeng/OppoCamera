package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseLocalSyncDataVisitor.kt */
/* loaded from: classes9.dex */
public final class qr1 extends Lambda implements Function0<String> {
    final /* synthetic */ oz1 $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qr1(oz1 oz1) {
        super(0);
        this.$it = oz1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[applyBatchUpdate] uri:" + this.$it.f8278a + ", count=" + this.$it.b;
    }
}
