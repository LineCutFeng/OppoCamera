package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EliminateSheet.kt */
/* loaded from: classes10.dex */
public final class c37 extends Lambda implements Function0<String> {
    final /* synthetic */ long $start;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c37(long j) {
        super(0);
        this.$start = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("parseLayerInfo cost time:");
        long j = this.$start;
        kg8 kg8 = kg8.f6299a;
        return i3c.a(j, sb, "ms");
    }
}
