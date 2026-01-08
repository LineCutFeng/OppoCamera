package com.oplus.aiunit.vision;

import com.oplus.gallery.timelinepage.childview.TimelineFrameLayout;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineFrameLayout.kt */
/* loaded from: classes10.dex */
public final class sbm extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $canScrollHead;
    final /* synthetic */ int $dy;
    final /* synthetic */ int $lastScrollY;
    final /* synthetic */ TimelineFrameLayout this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sbm(int i, int i2, TimelineFrameLayout timelineFrameLayout, boolean z) {
        super(0);
        this.$dy = i;
        this.$lastScrollY = i2;
        this.this$0 = timelineFrameLayout;
        this.$canScrollHead = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[overScrollHeadBy]:dy->" + this.$dy + ", lastY->" + this.$lastScrollY + ",state->" + this.this$0.getHeaderView().getShowSyncState() + ", isUpdateScroll->" + this.this$0.u + ", canScrollH->" + this.$canScrollHead + ", Fling->" + this.this$0.getTimelineView().h.f13668a + ", needH->" + this.this$0.q + ", headH->" + this.this$0.getHeadViewHeight() + ", Status->" + this.this$0.t;
    }
}
