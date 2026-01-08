package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DmpSearchSyncHelper.kt */
/* loaded from: classes9.dex */
public final class go5 extends Lambda implements Function0<String> {
    final /* synthetic */ List<Long> $chunk;
    final /* synthetic */ int $index;
    final /* synthetic */ int $type;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public go5(List<Long> list, int i, int i2) {
        super(0);
        this.$chunk = list;
        this.$type = i;
        this.$index = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("run end, size:");
        nd5.a(this.$chunk, sb, ", type:");
        sb.append(this.$type);
        sb.append(", index:");
        sb.append(this.$index);
        return sb.toString();
    }
}
