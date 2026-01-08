package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: CoBoxExportWorker.kt */
/* loaded from: classes8.dex */
public final class t04 extends Lambda implements Function0<String> {
    final /* synthetic */ long $gainmapSize;
    final /* synthetic */ Ref.LongRef $totalSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t04(long j, Ref.LongRef longRef) {
        super(0);
        this.$gainmapSize = j;
        this.$totalSize = longRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        long j = this.$gainmapSize;
        long j2 = this.$totalSize.element;
        StringBuilder a2 = gq.a("[estimatedSaveFileSize] gainmapSize:", j, " totalSize:");
        a2.append(j2);
        return a2.toString();
    }
}
