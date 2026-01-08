package com.oplus.aiunit.vision;

import com.oplus.gallery.timelinepage.slotcarouse.SlotCarouselView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SlotCarouselView.kt */
/* loaded from: classes10.dex */
public final class xvk extends Lambda implements Function0<Unit> {
    final /* synthetic */ boolean $next;
    final /* synthetic */ SlotCarouselView this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xvk(boolean z, SlotCarouselView slotCarouselView) {
        super(0);
        this.$next = z;
        this.this$0 = slotCarouselView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        if (this.$next) {
            SlotCarouselView slotCarouselView = this.this$0;
            slotCarouselView.setFocusSourceIndex(slotCarouselView.i + 1);
        }
        SlotCarouselView slotCarouselView2 = this.this$0;
        int i = SlotCarouselView.n;
        slotCarouselView2.i();
    }
}
