package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GPExpressionOptEngine.kt */
/* loaded from: classes9.dex */
public final class qg8 extends Lambda implements Function0<String> {
    final /* synthetic */ long $costTime;
    final /* synthetic */ ykh $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qg8(long j, ykh ykh) {
        super(0);
        this.$costTime = j;
        this.$it = ykh;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("<clustering> cost time=");
        sb.append(this.$costTime);
        sb.append(" result size=");
        return dic.a(this.$it.f12589a, sb);
    }
}
