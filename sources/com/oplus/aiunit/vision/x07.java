package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EliminateHelper.kt */
/* loaded from: classes10.dex */
public final class x07 extends Lambda implements Function0<String> {
    final /* synthetic */ m7a $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x07(m7a m7a) {
        super(0);
        this.$it = m7a;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return this.$it.R6("cpu_info_part_number", null);
    }
}
