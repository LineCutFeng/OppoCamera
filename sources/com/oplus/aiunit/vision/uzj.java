package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SessionNode.kt */
/* loaded from: classes10.dex */
public final class uzj extends Lambda implements Function1<nzj<?>, Unit> {
    final /* synthetic */ Function1<vzj, Unit> $nodeCallback;
    final /* synthetic */ vzj this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.vzj, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uzj(Function1<? super vzj, Unit> function1, vzj vzj) {
        super(1);
        this.$nodeCallback = function1;
        this.this$0 = vzj;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(nzj<?> nzj) {
        invoke(nzj);
        return Unit.INSTANCE;
    }

    public final void invoke(nzj<?> nzj) {
        Intrinsics.checkNotNullParameter(nzj, "it");
        if (nzj.b()) {
            this.$nodeCallback.invoke(this.this$0);
        }
    }
}
