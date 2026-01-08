package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SizeExt.kt */
/* loaded from: classes9.dex */
public final class ysk extends Lambda implements Function0<String> {
    final /* synthetic */ float $ratio;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ysk(float f) {
        super(0);
        this.$ratio = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "extendMinFitSize ratio is invalid :" + this.$ratio;
    }
}
