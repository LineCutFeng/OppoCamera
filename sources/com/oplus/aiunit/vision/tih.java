package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PopoutMenuCalculator.kt */
/* loaded from: classes8.dex */
public final class tih extends Lambda implements Function0<String> {
    final /* synthetic */ Integer $height;
    final /* synthetic */ Integer $width;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tih(Integer num, Integer num2) {
        super(0);
        this.$width = num;
        this.$height = num2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[calculateItemStateForPhoto] disable for photoSizeLimit, width=" + this.$width + ", height=" + this.$height;
    }
}
