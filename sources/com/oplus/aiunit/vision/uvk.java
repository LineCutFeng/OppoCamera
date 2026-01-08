package com.oplus.aiunit.vision;

import android.util.LogPrinter;
import com.oplus.gallery.timelinepage.slotcarouse.SlotCarouselView;
import com.oplus.gallery.timelinepage.slotcarouse.SourceType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: SlotCarouselView.kt */
/* loaded from: classes10.dex */
public final class uvk extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ g73 $source;
    final /* synthetic */ SlotCarouselView this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uvk(g73 g73, SlotCarouselView slotCarouselView) {
        super(1);
        this.$source = g73;
        this.this$0 = slotCarouselView;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        if (z && this.$source.e == SourceType.VIDEO) {
            if (rfm.f9454a) {
                this.this$0.getHandler().dump(new LogPrinter(2, "TIMELINE.SlotCarouselView"), "TIMELINE.");
            }
            this.this$0.getHandler().removeCallbacks(this.this$0.h);
            this.this$0.getHandler().post(this.this$0.h);
        }
    }
}
