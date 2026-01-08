package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MaskContentPass.kt */
/* loaded from: classes8.dex */
public final class dac extends Lambda implements Function0<String> {
    final /* synthetic */ asi $target;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dac(asi asi) {
        super(0);
        this.$target = asi;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        asi asi = this.$target;
        return "[onCheckRenderNecessary] ignore, invalid stencil buffer, target=" + asi;
    }
}
