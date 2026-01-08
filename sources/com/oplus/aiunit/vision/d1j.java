package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestrictWatermarkDBHelper.kt */
/* loaded from: classes9.dex */
public final class d1j extends Lambda implements Function0<String> {
    final /* synthetic */ f3j $resource;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d1j(f3j f3j) {
        super(0);
        this.$resource = f3j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "clearRedundantResourceData, resId:" + this.$resource.f3952a + ", resType:" + this.$resource.c;
    }
}
