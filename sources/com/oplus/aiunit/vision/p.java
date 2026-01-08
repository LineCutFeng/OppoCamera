package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import com.oplus.support.dmp.aiask.AIAskContainer;
import com.oplus.support.dmp.aiask.anima.AnimType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIAskContainer.kt */
/* loaded from: classes8.dex */
public final class p extends Lambda implements Function1<Animator, Unit> {
    final /* synthetic */ ObjectAnimator $containerAlpha;
    final /* synthetic */ ObjectAnimator $globalMarginH;
    final /* synthetic */ ObjectAnimator $lightRadius;
    final /* synthetic */ float $toMargin;
    final /* synthetic */ AIAskContainer this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p(ObjectAnimator objectAnimator, AIAskContainer aIAskContainer, ObjectAnimator objectAnimator2, float f, ObjectAnimator objectAnimator3) {
        super(1);
        this.$containerAlpha = objectAnimator;
        this.this$0 = aIAskContainer;
        this.$globalMarginH = objectAnimator2;
        this.$toMargin = f;
        this.$lightRadius = objectAnimator3;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Animator animator) {
        invoke(animator);
        return Unit.INSTANCE;
    }

    public final void invoke(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        if (Intrinsics.areEqual(animator, this.$containerAlpha)) {
            this.this$0.t.remove(AnimType.ALPHA);
        } else if (Intrinsics.areEqual(animator, this.$globalMarginH)) {
            this.this$0.t.remove(AnimType.MARGIN_H);
            this.this$0.setMarginH(this.$toMargin);
        } else if (Intrinsics.areEqual(animator, this.$lightRadius)) {
            this.this$0.t.remove(AnimType.CORNER_RADIUS);
            this.this$0.setCornerRadius(wr4.b(26.0f));
        }
    }
}
