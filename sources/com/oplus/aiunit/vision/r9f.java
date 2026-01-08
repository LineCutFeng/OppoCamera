package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBrightenViewModel.kt */
/* loaded from: classes7.dex */
public final class r9f extends Lambda implements Function0<Boolean> {
    final /* synthetic */ i9f this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r9f(i9f i9f) {
        super(0);
        this.this$0 = i9f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(((Boolean) this.this$0.j.getValue()).booleanValue() || ((Boolean) this.this$0.k.getValue()).booleanValue());
    }
}
