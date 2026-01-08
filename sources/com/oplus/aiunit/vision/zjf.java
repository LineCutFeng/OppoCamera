package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContentLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class zjf extends Lambda implements Function0<Float> {
    final /* synthetic */ tjf this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zjf(tjf tjf) {
        super(0);
        this.this$0 = tjf;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Float invoke() {
        Float value = this.this$0.c.C().F.getValue();
        return Float.valueOf(value == null ? 1.0f : value.floatValue());
    }
}
