package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DraggableListAdapter.kt */
/* loaded from: classes8.dex */
public final class ov5 extends Lambda implements Function0<String> {
    final /* synthetic */ int $firstPos;
    final /* synthetic */ int $from;
    final /* synthetic */ int $to;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ov5(int i, int i2, int i3) {
        super(0);
        this.$from = i;
        this.$to = i2;
        this.$firstPos = i3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "scrollToAvoidingJumping from=" + this.$from + " to=" + this.$to + " firstPos=" + this.$firstPos;
    }
}
