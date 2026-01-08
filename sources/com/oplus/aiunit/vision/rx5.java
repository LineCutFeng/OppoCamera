package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DropPresenter.kt */
/* loaded from: classes8.dex */
public final class rx5 extends Lambda implements Function0<String> {
    final /* synthetic */ Integer $successSyncCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rx5(Integer num) {
        super(0);
        this.$successSyncCount = num;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "dropBatchFile successSyncCount=" + this.$successSyncCount;
    }
}
