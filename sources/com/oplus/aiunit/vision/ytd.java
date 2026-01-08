package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OcrEmbeddingScanner.kt */
/* loaded from: classes9.dex */
public final class ytd extends Lambda implements Function0<String> {
    final /* synthetic */ long $dbStartTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ytd(long j) {
        super(0);
        this.$dbStartTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("doScan ocrEmbeddingScan costTime dbCostTime:");
        long j = this.$dbStartTime;
        kg8 kg8 = kg8.f6299a;
        return i3c.a(j, sb, "ms");
    }
}
