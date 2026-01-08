package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;
import com.oplus.gallery.business_lib.timeline.viewmodel.e;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* compiled from: TimelineViewModel.kt */
/* loaded from: classes8.dex */
public final class vgm extends Lambda implements Function0<List<? extends fue>> {
    final /* synthetic */ IntRange $range;
    final /* synthetic */ TimelineViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vgm(TimelineViewModel timelineViewModel, IntRange intRange) {
        super(0);
        this.this$0 = timelineViewModel;
        this.$range = intRange;
    }

    /* Return type fixed from 'java.util.List<com.oplus.aiunit.vision.fue>' to match base method */
    @Override // kotlin.jvm.functions.Function0
    public final List<? extends fue> invoke() {
        e eVar = this.this$0.p;
        if (eVar != null) {
            IntRange intRange = this.$range;
            List<fue> paths = eVar.e.p().getPaths(intRange.getFirst(), w65.k(intRange));
            if (paths != null) {
                return paths;
            }
        }
        List<? extends fue> emptyList = Collections.emptyList();
        Intrinsics.checkNotNullExpressionValue(emptyList, "emptyList(...)");
        return emptyList;
    }
}
