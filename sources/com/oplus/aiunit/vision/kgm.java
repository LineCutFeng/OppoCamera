package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineViewModel.kt */
/* loaded from: classes8.dex */
public final class kgm extends Lambda implements Function0<Unit> {
    final /* synthetic */ TimelineViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kgm(TimelineViewModel timelineViewModel) {
        super(0);
        this.this$0 = timelineViewModel;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.this$0.C.postValue(Boolean.TRUE);
    }
}
