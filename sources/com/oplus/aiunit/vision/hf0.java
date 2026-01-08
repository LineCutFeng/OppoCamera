package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumDataOperationProcessor.kt */
/* loaded from: classes9.dex */
public final class hf0 extends Lambda implements Function0<String> {
    final /* synthetic */ long $validMinGenTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hf0(long j) {
        super(0);
        this.$validMinGenTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "filterOutBatchDataIfNeed: modified=" + this.$validMinGenTime;
    }
}
