package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PortraitBlurVM.kt */
/* loaded from: classes10.dex */
public final class ckh extends Lambda implements Function0<String> {
    final /* synthetic */ bkh this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ckh(bkh bkh) {
        super(0);
        this.this$0 = bkh;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[initPortraitBlurUI] currentAperture: " + this.this$0.m + ", currentBlurStrength: " + this.this$0.n + "  initPortraitBlurRecord: " + this.this$0.p + "  portraitBlurDepthData: " + this.this$0.l;
    }
}
