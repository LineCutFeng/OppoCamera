package com.oplus.gallery.business_lib.timeline.viewmodel;

import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.sla;
import com.oplus.aiunit.vision.vam;
import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineViewModel.kt */
/* loaded from: classes8.dex */
public final class j extends Lambda implements Function1<a, Unit> {
    final /* synthetic */ TimelineViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j(TimelineViewModel timelineViewModel) {
        super(1);
        this.this$0 = timelineViewModel;
    }

    public final void invoke(a aVar) {
        TimelineViewModel.c cVar;
        Intrinsics.checkNotNullParameter(aVar, "it");
        if (aVar.f13679a.p) {
            vam[] vamArr = aVar.t().d;
            for (vam vam : vamArr) {
                if (!(vam == null || (cVar = this.this$0.T) == null)) {
                    int position = vam.getPosition();
                    sla<fue> selectionModel = this.this$0.getSelectionModel();
                    fue b = fue.b(vam.getId());
                    Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
                    cVar.a(position, selectionModel.i(b));
                }
            }
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(a aVar) {
        invoke(aVar);
        return Unit.INSTANCE;
    }
}
