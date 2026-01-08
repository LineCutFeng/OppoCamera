package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiFilterManager.kt */
/* loaded from: classes10.dex */
public final class o20 extends Lambda implements Function0<String> {
    final /* synthetic */ int $label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o20(int i) {
        super(0);
        this.$label = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "applyStyle: label = " + this.$label;
    }
}
