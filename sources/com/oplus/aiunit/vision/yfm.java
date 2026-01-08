package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineView.kt */
/* loaded from: classes8.dex */
public final class yfm extends Lambda implements Function1<jt1<?>, Unit> {
    final /* synthetic */ TimelineView this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yfm(TimelineView timelineView) {
        super(1);
        this.this$0 = timelineView;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(jt1<?> jt1) {
        invoke(jt1);
        return Unit.INSTANCE;
    }

    public final void invoke(jt1<?> jt1) {
        Intrinsics.checkNotNullParameter(jt1, "it");
        this.this$0.n.d.M();
    }
}
