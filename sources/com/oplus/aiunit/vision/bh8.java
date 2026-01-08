package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GPExpressionOptEngine.kt */
/* loaded from: classes9.dex */
public final class bh8 extends Lambda implements Function0<String> {
    final /* synthetic */ ykh $it;
    final /* synthetic */ long $start;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bh8(long j, ykh ykh) {
        super(0);
        this.$start = j;
        this.$it = ykh;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("<detect> cost time=");
        long j = this.$start;
        kg8 kg8 = kg8.f6299a;
        edo.a(j, sb, ", detect size=");
        return dic.a(this.$it.f12589a, sb);
    }
}
