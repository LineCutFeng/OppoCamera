package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoCloudSyncViewModel.kt */
/* loaded from: classes7.dex */
public final class tcf extends Lambda implements Function0<t6n> {
    final /* synthetic */ Function1<Integer, qlc> $mediaItemGetter;
    final /* synthetic */ CoroutineScope $queueWorkScope;
    final /* synthetic */ mcf this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends com.oplus.aiunit.vision.qlc> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tcf(mcf mcf, Function1<? super Integer, ? extends qlc> function1, CoroutineScope coroutineScope) {
        super(0);
        this.this$0 = mcf;
        this.$mediaItemGetter = function1;
        this.$queueWorkScope = coroutineScope;
    }

    @Override // kotlin.jvm.functions.Function0
    public final t6n invoke() {
        if (((Boolean) this.this$0.e.getValue()).booleanValue()) {
            return new t6n(this.this$0.c.getContext(), this.$mediaItemGetter, this.$queueWorkScope);
        }
        return null;
    }
}
