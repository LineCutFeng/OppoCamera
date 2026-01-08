package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DetailInfoViewWrapper.kt */
/* loaded from: classes9.dex */
public final class ce5 extends Lambda implements Function0<String> {
    final /* synthetic */ int $frame;
    final /* synthetic */ hy0 $state;
    final /* synthetic */ ae5 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ce5(hy0 hy0, ae5 ae5, int i) {
        super(0);
        this.$state = hy0;
        this.this$0 = ae5;
        this.$frame = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "jumpToState state: " + this.$state + ",startFrame:" + this.this$0.k + ",endFrame:" + this.this$0.j + ",frame:" + this.$frame;
    }
}
