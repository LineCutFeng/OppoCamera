package com.oplus.gallery.business_lib.timeline.viewmodel;

import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseSlidingWindow.kt */
/* loaded from: classes8.dex */
public final class b extends Lambda implements Function1<a, Unit> {
    final /* synthetic */ TimelineViewModel.e $updateViewCallback;
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(TimelineViewModel.e eVar, a aVar) {
        super(1);
        this.$updateViewCallback = eVar;
        this.this$0 = aVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(a aVar) {
        invoke(aVar);
        return Unit.INSTANCE;
    }

    public final void invoke(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<anonymous parameter 0>");
        TimelineViewModel.e eVar = this.$updateViewCallback;
        if (eVar != null) {
            eVar.a(this.this$0.f13679a.f12011a);
        }
    }
}
