package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;
import com.oplus.gallery.business_lib.timeline.viewmodel.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineViewModel.kt */
/* loaded from: classes8.dex */
public final class zgm extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function0<Unit> $onComplete;
    final /* synthetic */ TimelineViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zgm(TimelineViewModel timelineViewModel, Function0<Unit> function0) {
        super(0);
        this.this$0 = timelineViewModel;
        this.$onComplete = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        TimelineViewModel timelineViewModel = this.this$0;
        e eVar = timelineViewModel.p;
        if (eVar != null) {
            eVar.a(new a(eVar, this.$onComplete, timelineViewModel));
        }
    }

    /* compiled from: TimelineViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<com.oplus.gallery.business_lib.timeline.viewmodel.a, Unit> {
        final /* synthetic */ Function0<Unit> $onComplete;
        final /* synthetic */ e $this_apply;
        final /* synthetic */ TimelineViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(e eVar, Function0<Unit> function0, TimelineViewModel timelineViewModel) {
            super(1);
            this.$this_apply = eVar;
            this.$onComplete = function0;
            this.this$0 = timelineViewModel;
        }

        public final void invoke(com.oplus.gallery.business_lib.timeline.viewmodel.a aVar) {
            Function0<Unit> function0;
            Intrinsics.checkNotNullParameter(aVar, "it");
            if (aVar.f13679a.p) {
                vam[] vamArr = aVar.t().d;
                for (vam vam : vamArr) {
                    if (vam != null) {
                        sla<fue> selectionModel = this.this$0.getSelectionModel();
                        fue b = fue.b(vam.getId());
                        Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
                        vam.f.putBoolean("isSelected", selectionModel.i(b));
                    }
                }
                if (Intrinsics.areEqual(aVar, this.$this_apply.e) && (function0 = this.$onComplete) != null) {
                    function0.invoke();
                }
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.oplus.gallery.business_lib.timeline.viewmodel.a aVar) {
            invoke(aVar);
            return Unit.INSTANCE;
        }
    }
}
