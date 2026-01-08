package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CaptionScanner.kt */
/* loaded from: classes9.dex */
public final class j43 extends Lambda implements Function0<String> {
    final /* synthetic */ int $size;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j43(int i, long j) {
        super(0);
        this.$size = i;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("updateLocalMediaTableId, size:");
        sb.append(this.$size);
        sb.append(", cost time:");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
