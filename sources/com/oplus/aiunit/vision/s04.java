package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: CoBoxExportWorker.kt */
/* loaded from: classes8.dex */
public final class s04 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.LongRef $totalSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s04(Ref.LongRef longRef) {
        super(0);
        this.$totalSize = longRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        long j = this.$totalSize.element;
        StringBuilder a2 = gq.a("[estimatedSaveFileSize] imageSize:", j, " totalSize:");
        a2.append(j);
        return a2.toString();
    }
}
