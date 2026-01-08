package com.oplus.aiunit.vision;

import com.oplus.gallery.timelinepage.childview.TimelineFrameLayout;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineFrameLayout.kt */
/* loaded from: classes10.dex */
public final class rbm extends Lambda implements Function0<String> {
    final /* synthetic */ int $overY;
    final /* synthetic */ TimelineFrameLayout this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rbm(TimelineFrameLayout timelineFrameLayout, int i) {
        super(0);
        this.this$0 = timelineFrameLayout;
        this.$overY = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[isScrollToHeadHeight]: fixHeadMaxHeight->" + this.this$0.getHeadViewHeight() + ", overY->" + this.$overY + ", needFixHead->" + this.this$0.q + ", headerViewMarginTop->" + this.this$0.getHeaderViewMarginTop() + ' ';
    }
}
