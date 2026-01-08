package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestrictWatermarkDBHelper.kt */
/* loaded from: classes9.dex */
public final class f1j extends Lambda implements Function0<String> {
    final /* synthetic */ p2j $style;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f1j(p2j p2j) {
        super(0);
        this.$style = p2j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "clearRedundantStyleData, styleId:" + this.$style.f8324a;
    }
}
