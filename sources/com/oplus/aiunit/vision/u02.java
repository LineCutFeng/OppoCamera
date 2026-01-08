package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BeautyVM.kt */
/* loaded from: classes10.dex */
public final class u02 extends Lambda implements Function0<String> {
    final /* synthetic */ Boolean $hasFace;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u02(Boolean bool) {
        super(0);
        this.$hasFace = bool;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "handleResult, hasFace: " + this.$hasFace;
    }
}
