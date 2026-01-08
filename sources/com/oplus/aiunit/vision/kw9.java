package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HealthScanner.kt */
/* loaded from: classes9.dex */
public final class kw9 extends Lambda implements Function0<String> {
    final /* synthetic */ qlc $item;
    final /* synthetic */ long $processStartTime;
    final /* synthetic */ boolean $this_apply;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kw9(long j, boolean z, qlc qlc) {
        super(0);
        this.$processStartTime = j;
        this.$this_apply = z;
        this.$item = qlc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[getHealthImageInfoByOcrItem],  process image cost:");
        long j = this.$processStartTime;
        kg8 kg8 = kg8.f6299a;
        edo.a(j, sb, "ms, isHealth:");
        sb.append(this.$this_apply);
        sb.append(", data:");
        sb.append(hma.l(this.$item.w()));
        return sb.toString();
    }
}
