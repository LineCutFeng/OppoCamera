package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BrightenPreviewTransitionCompatLHDR.kt */
/* loaded from: classes9.dex */
public final class me2 extends Lambda implements Function0<String> {
    final /* synthetic */ je2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public me2(je2 je2) {
        super(0);
        this.this$0 = je2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "initEdrParametersWhenEnterTransitionStart , originalDrawableSize = " + this.this$0.f + ", rotation = " + this.this$0.d().b;
    }
}
