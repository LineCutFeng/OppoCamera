package com.oplus.gallery.business_lib.timeline.viewmodel;

import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.cdm;
import com.oplus.aiunit.vision.x8j;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineViewModel.kt */
/* loaded from: classes8.dex */
public final class h extends Lambda implements Function1<a, Unit> {
    final /* synthetic */ TimelineViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h(TimelineViewModel timelineViewModel) {
        super(1);
        this.this$0 = timelineViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(a aVar) {
        invoke(aVar);
        return Unit.INSTANCE;
    }

    public final void invoke(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "it");
        TimelineViewModel.E(this.this$0, aVar);
        TimelineViewModel timelineViewModel = this.this$0;
        x8j x8j = aVar.f13679a;
        cdm U = timelineViewModel.U(x8j.f12011a);
        Intrinsics.checkNotNullParameter(U, "<set-?>");
        aVar.f = U;
        this.this$0.G.put(x8j.f12011a, new MutableLiveData());
    }
}
