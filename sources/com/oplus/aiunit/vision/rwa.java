package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageQualityEnhanceVM.kt */
/* loaded from: classes10.dex */
public final class rwa extends Lambda implements Function0<String> {
    final /* synthetic */ Float $focalLen;
    final /* synthetic */ Float $focalLen35MM;
    final /* synthetic */ fwa this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rwa(Float f, Float f2, fwa fwa) {
        super(0);
        this.$focalLen = f;
        this.$focalLen35MM = f2;
        this.this$0 = fwa;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getFocalLen. " + this.$focalLen + ", " + this.$focalLen35MM + ", needFocal: " + this.this$0.f;
    }
}
