package com.oplus.aiunit.vision;

import com.oplus.gallery.timelinepage.slotcarouse.SlotCarouselView;
import com.oplus.gallery.timelinepage.slotcarouse.SourceType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: SlotCarouselView.kt */
/* loaded from: classes10.dex */
public final class wvk extends Lambda implements Function1<ub5, Unit> {
    final /* synthetic */ g73 $source;
    final /* synthetic */ SlotCarouselView this$0;

    /* compiled from: SlotCarouselView.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ bp $player;
        final /* synthetic */ g73 $source;
        final /* synthetic */ SlotCarouselView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(g73 g73, SlotCarouselView slotCarouselView, bp bpVar) {
            super(1);
            this.$source = g73;
            this.this$0 = slotCarouselView;
            this.$player = bpVar;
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
                this.this$0.getHandler().removeCallbacks(this.this$0.h);
                this.this$0.getHandler().post(this.this$0.h);
                if (this.this$0.j) {
                    this.$player.a();
                }
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wvk(SlotCarouselView slotCarouselView, g73 g73) {
        super(1);
        this.this$0 = slotCarouselView;
        this.$source = g73;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ub5 ub5) {
        invoke(ub5);
        return Unit.INSTANCE;
    }

    public final void invoke(ub5 ub5) {
        if (ub5 != null) {
            kbe kbe = this.this$0.f;
            if (kbe != null) {
                kbe.a(this.$source);
            }
            int i = this.$source.d;
            bp bpVar = (bp) this.this$0.getPlayerMap().get(this.$source.e);
            if (bpVar != null) {
                bpVar.f();
            }
            this.this$0.getImageView().setVisibility(0);
            this.this$0.e.b(i, ub5);
            this.this$0.l();
            bp bpVar2 = (bp) this.this$0.getPlayerMap().get(this.$source.e);
            if (bpVar2 != null) {
                SlotCarouselView slotCarouselView = this.this$0;
                g73 g73 = this.$source;
                bpVar2.e(slotCarouselView.getLooping());
                bpVar2.b(g73, new a(g73, slotCarouselView, bpVar2));
            }
        }
    }
}
