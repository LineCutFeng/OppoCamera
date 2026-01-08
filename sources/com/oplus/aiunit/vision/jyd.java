package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveDrawableLoader.kt */
/* loaded from: classes8.dex */
public final class jyd extends Lambda implements Function0<Boolean> {
    final /* synthetic */ boolean $shouldApplyResampleEffect;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jyd(boolean z) {
        super(0);
        this.$shouldApplyResampleEffect = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(this.$shouldApplyResampleEffect);
    }
}
