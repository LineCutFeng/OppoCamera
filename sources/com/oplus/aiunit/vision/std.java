package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OcrEmbeddingScanner.kt */
/* loaded from: classes9.dex */
public final class std extends Lambda implements Function0<String> {
    final /* synthetic */ long $getThumbTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public std(long j) {
        super(0);
        this.$getThumbTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("convertImageToVector ocrEmbeddingScan costTime getThumbTime:");
        long j = this.$getThumbTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
