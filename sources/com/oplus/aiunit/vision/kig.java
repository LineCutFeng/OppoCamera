package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoOutputChannelsViewModel.kt */
/* loaded from: classes8.dex */
public final class kig extends Lambda implements Function0<sig> {
    final /* synthetic */ Function1<Integer, qlc> $mediaItemGetter;
    final /* synthetic */ nig this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends com.oplus.aiunit.vision.qlc> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kig(nig nig, Function1<? super Integer, ? extends qlc> function1) {
        super(0);
        this.this$0 = nig;
        this.$mediaItemGetter = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final sig invoke() {
        return new sig(this.this$0.c, this.$mediaItemGetter);
    }
}
