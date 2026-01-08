package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.layout.BaseLayouter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.Job;

/* compiled from: BaseLayouter.kt */
/* loaded from: classes8.dex */
public final class tq1 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $preUpdateVisibleRange;
    final /* synthetic */ BaseLayouter this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tq1(BaseLayouter baseLayouter, boolean z) {
        super(0);
        this.this$0 = baseLayouter;
        this.$preUpdateVisibleRange = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("layoutSync. isActive=");
        Job job = this.this$0.M;
        sb.append(job != null ? Boolean.valueOf(job.isActive()) : null);
        sb.append(" preUpdateVisibleRange:");
        sb.append(this.$preUpdateVisibleRange);
        sb.append(" layoutChange=");
        sb.append(this.this$0.P);
        return sb.toString();
    }
}
