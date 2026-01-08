package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkCameraSection.kt */
/* loaded from: classes10.dex */
public final class won extends Lambda implements Function0<String> {
    final /* synthetic */ float $letterSpacing;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public won(float f) {
        super(0);
        this.$letterSpacing = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateXPANDescLetterSpacingByLanguage letterSpacing:" + this.$letterSpacing;
    }
}
