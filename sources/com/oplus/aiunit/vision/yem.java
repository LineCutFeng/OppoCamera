package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.widget.scroller.FastScrollerButtonView;
import com.oplus.gallery.timelinepage.TimelineTabFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineTabFragment.kt */
/* loaded from: classes10.dex */
public final class yem extends Lambda implements Function0<String> {
    final /* synthetic */ TimelineTabFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yem(TimelineTabFragment timelineTabFragment) {
        super(0);
        this.this$0 = timelineTabFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[refreshSlotCarouselView],isPickedSupported=");
        TimelineTabFragment timelineTabFragment = this.this$0;
        int i = TimelineTabFragment.W1;
        sb.append(timelineTabFragment.R4());
        sb.append(",isFastVisible=");
        FastScrollerButtonView fastScrollerButtonView = this.this$0.j0;
        sb.append(fastScrollerButtonView != null ? fastScrollerButtonView.e() : false);
        return sb.toString();
    }
}
