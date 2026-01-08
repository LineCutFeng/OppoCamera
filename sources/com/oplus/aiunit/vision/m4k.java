package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SfVideoRenderer.kt */
/* loaded from: classes10.dex */
public final class m4k extends Lambda implements Function0<String> {
    final /* synthetic */ float $alpha;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m4k(float f) {
        super(0);
        this.$alpha = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[setPresentationAlpha] update alpha=" + this.$alpha;
    }
}
