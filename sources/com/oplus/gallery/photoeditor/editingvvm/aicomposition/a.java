package com.oplus.gallery.photoeditor.editingvvm.aicomposition;

import com.oplus.aiunit.vision.cz;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.s58;
import com.oplus.aiunit.vision.wr3;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.AiCompositionSection;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.AiCompositionMaskView;
import com.oplus.gallery.photoeditor.widget.layout.AIWatermarkView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionSection.kt */
/* loaded from: classes10.dex */
public final class a extends Lambda implements Function0<Unit> {
    final /* synthetic */ long $endAnimationStart;
    final /* synthetic */ cz $result;
    final /* synthetic */ AiCompositionSection this$0;

    /* compiled from: AiCompositionSection.kt */
    /* renamed from: com.oplus.gallery.photoeditor.editingvvm.aicomposition.a$a  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public static final class C0911a extends Lambda implements Function0<String> {
        final /* synthetic */ long $endAnimationStart;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C0911a(long j) {
            super(0);
            this.$endAnimationStart = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("AiCompositionTimeline. EndAnimation finished. AnimationCostTime=");
            long j = this.$endAnimationStart;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(AiCompositionSection aiCompositionSection, cz czVar, long j) {
        super(0);
        this.this$0 = aiCompositionSection;
        this.$result = czVar;
        this.$endAnimationStart = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        kg8.c("AiCompositionSection", 3, new C0911a(this.$endAnimationStart));
        this.this$0.A = true;
        if (s58.G(this.$result)) {
            this.this$0.E.f();
            AiCompositionMaskView aiCompositionMaskView = this.this$0.v;
            if (aiCompositionMaskView != null) {
                aiCompositionMaskView.setHollowEnable(true);
            }
            AiCompositionSection aiCompositionSection = this.this$0;
            AiCompositionMaskView aiCompositionMaskView2 = aiCompositionSection.v;
            if (aiCompositionMaskView2 != null) {
                aiCompositionMaskView2.setSimpleGestureListener(new AiCompositionSection.a());
            }
            this.this$0.E.g(true);
            this.this$0.D.k();
            AIWatermarkView aIWatermarkView = this.this$0.w;
            if (aIWatermarkView != null) {
                aIWatermarkView.setVisibility(0);
            }
            han.e(this.this$0.j, "AiCompositionVM/EffectEnd", Unit.INSTANCE);
        }
    }
}
