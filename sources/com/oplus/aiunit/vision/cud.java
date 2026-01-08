package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OcrEmbeddingScanner.kt */
/* loaded from: classes9.dex */
public final class cud extends Lambda implements Function0<String> {
    final /* synthetic */ List<jtd> $ocrPageList;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cud(List<jtd> list, long j) {
        super(0);
        this.$ocrPageList = list;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("getAllOcrPageList size:");
        nd5.a(this.$ocrPageList, sb, ", costTime:");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return i3c.a(j, sb, " ms");
    }
}
