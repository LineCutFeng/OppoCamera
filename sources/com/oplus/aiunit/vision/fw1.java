package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.draw.BaseSlotDrawer;
import com.oplus.gallery.business_lib.timeline.layout.BaseLayouter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseSlotPresentation.kt */
/* loaded from: classes8.dex */
public final class fw1 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ cw1<BaseLayouter, BaseSlotDrawer> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fw1(cw1<BaseLayouter, BaseSlotDrawer> cw1) {
        super(1);
        this.this$0 = cw1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        if (!this.this$0.i().p.contains(0)) {
            this.this$0.U().l = true;
            this.this$0.T().l = true;
            int Q = BaseLayouter.Q(this.this$0.i(), i);
            this.this$0.U().t(Q);
            this.this$0.T().t(Q);
            this.this$0.U().l = false;
            this.this$0.T().l = false;
        }
    }
}
