package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIEliminateDebug.kt */
/* loaded from: classes10.dex */
public final class aa extends Lambda implements Function0<String> {
    final /* synthetic */ Function0<String> $log;
    final /* synthetic */ long $start;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public aa(Function0<String> function0, long j) {
        super(0);
        this.$log = function0;
        this.$start = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("debugAfterCircleSelection, msg: ");
        Function0<String> function0 = this.$log;
        sb.append(function0 != null ? function0.invoke() : null);
        sb.append(" cost time:");
        long j = this.$start;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
