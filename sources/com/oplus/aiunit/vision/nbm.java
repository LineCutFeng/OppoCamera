package com.oplus.aiunit.vision;

import com.oplus.gallery.timelinepage.childview.TimelineFrameLayout;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineFrameLayout.kt */
/* loaded from: classes10.dex */
public final class nbm extends Lambda implements Function0<String> {
    final /* synthetic */ int $fromY;
    final /* synthetic */ TimelineFrameLayout this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nbm(int i, TimelineFrameLayout timelineFrameLayout) {
        super(0);
        this.$fromY = i;
        this.this$0 = timelineFrameLayout;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[hideHeadWithAnim]: overY->" + this.$fromY + " isShowHeaderView->" + this.this$0.s;
    }
}
