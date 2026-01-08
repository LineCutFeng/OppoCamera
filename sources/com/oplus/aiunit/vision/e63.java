package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CardCaseDataOperationApi.kt */
/* loaded from: classes8.dex */
public final class e63 extends Lambda implements Function0<String> {
    final /* synthetic */ long $time;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e63(long j) {
        super(0);
        this.$time = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return lh0.a(System.currentTimeMillis(), this.$time, new StringBuilder("moveToCardCase allBackupEntryList.isEmpty so return cost time = "), "ms");
    }
}
