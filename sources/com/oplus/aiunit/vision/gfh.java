package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PoiConfigFileParser.kt */
/* loaded from: classes8.dex */
public final class gfh extends Lambda implements Function0<String> {
    final /* synthetic */ long $startTime;
    final /* synthetic */ ifh this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gfh(long j, ifh ifh) {
        super(0);
        this.$startTime = j;
        this.this$0 = ifh;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[PoiConfigFileParser] cost ");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        edo.a(j, sb, " ms, size = ");
        sb.append(this.this$0.b.size());
        return sb.toString();
    }
}
