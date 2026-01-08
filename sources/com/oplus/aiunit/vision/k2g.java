package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSViewModel.kt */
/* loaded from: classes8.dex */
public final class k2g extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function1<qpb, Unit> $onDrop;
    final /* synthetic */ qpb $shadowBuilder;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.qpb, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k2g(Function1<? super qpb, Unit> function1, qpb qpb) {
        super(0);
        this.$onDrop = function1;
        this.$shadowBuilder = qpb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$onDrop.invoke(this.$shadowBuilder);
    }
}
