package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AdjustRecord.kt */
/* loaded from: classes11.dex */
public final class dv extends Lambda implements Function0<String> {
    final /* synthetic */ Integer $index;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dv(Integer num) {
        super(0);
        this.$index = num;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[collectFxNameByIndex] index: " + this.$index;
    }
}
