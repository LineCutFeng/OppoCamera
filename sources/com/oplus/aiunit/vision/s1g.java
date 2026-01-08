package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSViewModel.kt */
/* loaded from: classes8.dex */
public final class s1g extends Lambda implements Function0<String> {
    final /* synthetic */ String $from;
    final /* synthetic */ float $targetAlpha;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s1g(float f, String str) {
        super(0);
        this.$targetAlpha = f;
        this.$from = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<notifyEffectNeedAlphaAnim> targetAlpha=" + this.$targetAlpha + " from=" + this.$from;
    }
}
