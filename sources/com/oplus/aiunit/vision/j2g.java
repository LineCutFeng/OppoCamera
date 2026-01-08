package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.liftandshift.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSViewModel.kt */
/* loaded from: classes8.dex */
public final class j2g extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function1<qpb, Unit> $onStarted;
    final /* synthetic */ qpb $shadowBuilder;
    final /* synthetic */ b this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.qpb, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j2g(b bVar, Function1<? super qpb, Unit> function1, qpb qpb) {
        super(0);
        this.this$0 = bVar;
        this.$onStarted = function1;
        this.$shadowBuilder = qpb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        bd2.f(this.this$0.t, Boolean.TRUE);
        this.$onStarted.invoke(this.$shadowBuilder);
    }
}
