package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PickedDayCarouselMode.kt */
/* loaded from: classes10.dex */
public final class x4h extends f73 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x4h(TimelineView timelineView, TimelineViewModel timelineViewModel) {
        super(timelineView, timelineViewModel);
        Intrinsics.checkNotNullParameter(timelineView, "timelineView");
        Intrinsics.checkNotNullParameter(timelineViewModel, "timelineViewModel");
    }

    @Override // com.oplus.aiunit.vision.f73
    public final List<g73> a(List<Integer> list) {
        List<g73> listOf;
        Intrinsics.checkNotNullParameter(list, "list");
        if (!(!list.isEmpty())) {
            return CollectionsKt.emptyList();
        }
        g73 b = b(((Number) CollectionsKt.first((List<? extends Object>) list)).intValue(), false, true);
        if (b == null || (listOf = CollectionsKt.listOf(b)) == null) {
            return CollectionsKt.emptyList();
        }
        return listOf;
    }

    @Override // com.oplus.aiunit.vision.f73
    public final int e(int i) {
        return i;
    }
}
