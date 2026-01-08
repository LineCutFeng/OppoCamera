package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExportVideoOperation.kt */
/* loaded from: classes8.dex */
public final class gk7 extends Lambda implements Function0<String> {
    final /* synthetic */ long $cost;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gk7(long j) {
        super(0);
        this.$cost = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return tmc.a(new StringBuilder("exportVideoFile: cost="), this.$cost, " ms.");
    }
}
