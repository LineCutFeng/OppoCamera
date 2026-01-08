package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineView.kt */
/* loaded from: classes8.dex */
public final class vfm extends Lambda implements Function1<jt1<?>, Unit> {
    final /* synthetic */ TimelineView this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vfm(TimelineView timelineView) {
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
        boolean w = this.this$0.w();
        boolean canShowSelectionMode = this.this$0.getCanShowSelectionMode();
        boolean canShowZoomInMode = this.this$0.getCanShowZoomInMode();
        Lazy lazy = rmn.f9540a;
        int i = ((canShowZoomInMode ? 1 : 0) << 16) | w | ((canShowSelectionMode ? 1 : 0) << 4) | 0;
        jt1.getClass();
        jt1.v.setValue(jt1, jt1.C[0], Integer.valueOf(i));
    }
}
