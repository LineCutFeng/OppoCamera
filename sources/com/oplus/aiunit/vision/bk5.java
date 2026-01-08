package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DirectionAnimationElement.kt */
/* loaded from: classes9.dex */
public final class bk5 extends Lambda implements Function0<String> {
    final /* synthetic */ a7i<Boolean> $progressValue;
    final /* synthetic */ dk5 $this_runCatching;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bk5(a7i<Boolean> a7i, dk5 dk5) {
        super(0);
        this.$progressValue = a7i;
        this.$this_runCatching = dk5;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "observer progressValue:" + this.$progressValue + " isSupportAnimation:" + this.$this_runCatching.c() + " in:" + this.$this_runCatching;
    }
}
