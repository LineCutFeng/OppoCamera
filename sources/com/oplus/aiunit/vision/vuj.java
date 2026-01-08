package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.selection.pictures.viewmodel.SelectionTimelineWithSortViewModel;
import com.oplus.gallery.business_lib.timeline.viewmodel.a;
import com.oplus.gallery.business_lib.timeline.viewmodel.e;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SelectionTimelineWithSortViewModel.kt */
/* loaded from: classes8.dex */
public final class vuj extends Lambda implements Function1<a, Unit> {
    final /* synthetic */ int $position;
    final /* synthetic */ e $this_apply;
    final /* synthetic */ SelectionTimelineWithSortViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vuj(int i, e eVar, SelectionTimelineWithSortViewModel selectionTimelineWithSortViewModel) {
        super(1);
        this.$position = i;
        this.$this_apply = eVar;
        this.this$0 = selectionTimelineWithSortViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(a aVar) {
        invoke(aVar);
        return Unit.INSTANCE;
    }

    public final void invoke(a aVar) {
        ExtraMap extraMap;
        Intrinsics.checkNotNullParameter(aVar, "it");
        if (aVar.f13679a.p) {
            vam[] vamArr = aVar.t().d;
            vam vam = vamArr[this.$position % vamArr.length];
            if (!(vam == null || (extraMap = vam.f) == null)) {
                extraMap.putBoolean("isImported", true);
            }
            if (Intrinsics.areEqual(aVar, this.$this_apply.e)) {
                SelectionTimelineWithSortViewModel selectionTimelineWithSortViewModel = this.this$0;
                String str = aVar.f13679a.f12011a;
                int i = SelectionTimelineWithSortViewModel.e0;
                selectionTimelineWithSortViewModel.d0(str);
            }
        }
    }
}
