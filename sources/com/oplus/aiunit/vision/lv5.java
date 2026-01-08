package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DraggableListAdapter.kt */
/* loaded from: classes8.dex */
public final class lv5 extends Lambda implements Function0<String> {
    final /* synthetic */ int $offsetTop;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lv5(int i) {
        super(0);
        this.$offsetTop = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "scrollToAvoidingJumping offset=" + this.$offsetTop;
    }
}
