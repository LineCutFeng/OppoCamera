package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxExportWorker.kt */
/* loaded from: classes8.dex */
public final class v04 extends Lambda implements Function0<String> {
    final /* synthetic */ int $bitRate;
    final /* synthetic */ long $duration;
    final /* synthetic */ long $fileSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v04(long j, int i, long j2) {
        super(0);
        this.$duration = j;
        this.$bitRate = i;
        this.$fileSize = j2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        long j = this.$duration;
        int i = this.$bitRate;
        long j2 = this.$fileSize;
        StringBuilder sb = new StringBuilder("[estimatedVideoFileSize] duration:");
        sb.append(j);
        sb.append(", bitRate:");
        sb.append(i);
        return lp6.b(sb, ", fileSize:", j2);
    }
}
