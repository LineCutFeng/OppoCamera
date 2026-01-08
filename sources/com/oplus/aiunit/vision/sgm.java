package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;
import com.oplus.gallery.business_lib.timeline.viewmodel.e;
import com.oplus.gallery.business_lib.timeline.viewmodel.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineViewModel.kt */
/* loaded from: classes8.dex */
public final class sgm extends Lambda implements Function0<String> {
    final /* synthetic */ String $modelType;
    final /* synthetic */ g $task;
    final /* synthetic */ TimelineViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sgm(TimelineViewModel timelineViewModel, String str, g gVar) {
        super(0);
        this.this$0 = timelineViewModel;
        this.$modelType = str;
        this.$task = gVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("refresh. skip for needSkipRefreshData=true. sw:");
        e eVar = this.this$0.p;
        sb.append(eVar != null ? eVar.e : null);
        sb.append(", modelType:");
        sb.append(this.$modelType);
        sb.append(", task:");
        sb.append(this.$task);
        return sb.toString();
    }
}
