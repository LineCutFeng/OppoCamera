package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageOutlinePass.kt */
/* loaded from: classes8.dex */
public final class pua extends Lambda implements Function0<String> {
    final /* synthetic */ asi $target;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pua(asi asi) {
        super(0);
        this.$target = asi;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        asi asi = this.$target;
        return "[onCheckRenderNecessary] ignore, invalid color buffer, target=" + asi;
    }
}
