package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestrictWatermarkDBHelper.kt */
/* loaded from: classes9.dex */
public final class x0j extends Lambda implements Function0<String> {
    final /* synthetic */ tzi $cornerMark;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x0j(tzi tzi) {
        super(0);
        this.$cornerMark = tzi;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "clearRedundantCornerMarkData, cornerId:" + this.$cornerMark.f10594a;
    }
}
