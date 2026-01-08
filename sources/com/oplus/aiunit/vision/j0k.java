package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SessionProxy.kt */
/* loaded from: classes10.dex */
public final class j0k extends Lambda implements Function1<a0k, Unit> {
    final /* synthetic */ a4a $clip;
    final /* synthetic */ b4a $editor;
    final /* synthetic */ int $index;
    final /* synthetic */ yde $record;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j0k(yde yde, b4a b4a, a4a a4a, int i) {
        super(1);
        this.$record = yde;
        this.$editor = b4a;
        this.$clip = a4a;
        this.$index = i;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(a0k a0k) {
        invoke(a0k);
        return Unit.INSTANCE;
    }

    public final void invoke(a0k a0k) {
        Intrinsics.checkNotNullParameter(a0k, "$this$renderOnce");
        a0k.g(this.$record, this.$editor, this.$clip, this.$index, true);
    }
}
