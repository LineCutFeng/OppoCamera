package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.ViewGroup;
import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.support.dmp.aiask.AIAskContainer;
import com.oplus.support.dmp.aiask.anima.AnimType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIAskContainer.kt */
/* loaded from: classes8.dex */
public final class d0 extends Lambda implements Function1<Animator, Unit> {
    final /* synthetic */ ObjectAnimator $containerAlpha;
    final /* synthetic */ ObjectAnimator $containerScaleX;
    final /* synthetic */ ObjectAnimator $containerScaleY;
    final /* synthetic */ ViewGroup.MarginLayoutParams $contentLayoutParams;
    final /* synthetic */ ObjectAnimator $globalMarginH;
    final /* synthetic */ ObjectAnimator $iconMarginStart;
    final /* synthetic */ ObjectAnimator $iconZoomInX;
    final /* synthetic */ ObjectAnimator $iconZoomInY;
    final /* synthetic */ ObjectAnimator $iconZoomOutX;
    final /* synthetic */ ObjectAnimator $iconZoomOutY;
    final /* synthetic */ ViewGroup.LayoutParams $layoutParams;
    final /* synthetic */ ObjectAnimator $lightRadius;
    final /* synthetic */ int $oldBottomMargin;
    final /* synthetic */ int $oldTopMargin;
    final /* synthetic */ Function0<Unit> $onAnimationEnd;
    final /* synthetic */ ObjectAnimator $titleTvAlpha;
    final /* synthetic */ int $toIconMarginStart;
    final /* synthetic */ float $toMargin;
    final /* synthetic */ AIAskContainer this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d0(ObjectAnimator objectAnimator, AIAskContainer aIAskContainer, ObjectAnimator objectAnimator2, ObjectAnimator objectAnimator3, ObjectAnimator objectAnimator4, ObjectAnimator objectAnimator5, ObjectAnimator objectAnimator6, ObjectAnimator objectAnimator7, ObjectAnimator objectAnimator8, int i, ObjectAnimator objectAnimator9, ViewGroup.LayoutParams layoutParams, float f, ViewGroup.MarginLayoutParams marginLayoutParams, int i2, int i3, Function0<Unit> function0, ObjectAnimator objectAnimator10, ObjectAnimator objectAnimator11) {
        super(1);
        this.$containerAlpha = objectAnimator;
        this.this$0 = aIAskContainer;
        this.$containerScaleX = objectAnimator2;
        this.$containerScaleY = objectAnimator3;
        this.$iconZoomInX = objectAnimator4;
        this.$iconZoomInY = objectAnimator5;
        this.$iconZoomOutX = objectAnimator6;
        this.$iconZoomOutY = objectAnimator7;
        this.$iconMarginStart = objectAnimator8;
        this.$toIconMarginStart = i;
        this.$globalMarginH = objectAnimator9;
        this.$layoutParams = layoutParams;
        this.$toMargin = f;
        this.$contentLayoutParams = marginLayoutParams;
        this.$oldTopMargin = i2;
        this.$oldBottomMargin = i3;
        this.$onAnimationEnd = function0;
        this.$lightRadius = objectAnimator10;
        this.$titleTvAlpha = objectAnimator11;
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
            this.this$0.setAlpha(1.0f);
            return;
        }
        boolean z = true;
        if (Intrinsics.areEqual(animator, this.$containerScaleX) ? true : Intrinsics.areEqual(animator, this.$containerScaleY)) {
            Logger.d("AIAskContainer", "containerScaleXY END", new Object[0]);
            return;
        }
        if (!Intrinsics.areEqual(animator, this.$iconZoomInX)) {
            z = Intrinsics.areEqual(animator, this.$iconZoomInY);
        }
        if (z) {
            Logger.d("AIAskContainer", "iconZoomInXY END", new Object[0]);
        } else if (Intrinsics.areEqual(animator, this.$iconZoomOutX)) {
            this.this$0.setScaleX(1.0f);
        } else if (Intrinsics.areEqual(animator, this.$iconZoomOutY)) {
            this.this$0.setScaleY(1.0f);
        } else if (Intrinsics.areEqual(animator, this.$iconMarginStart)) {
            this.this$0.setIconMarginStart((float) this.$toIconMarginStart);
        } else if (Intrinsics.areEqual(animator, this.$globalMarginH)) {
            this.this$0.t.remove(AnimType.MARGIN_H);
            ViewGroup.LayoutParams layoutParams = this.$layoutParams;
            layoutParams.width = -1;
            this.this$0.setLayoutParams(layoutParams);
            this.this$0.setMarginH(this.$toMargin);
            ViewGroup.MarginLayoutParams marginLayoutParams = this.$contentLayoutParams;
            marginLayoutParams.height = -2;
            marginLayoutParams.topMargin = this.$oldTopMargin;
            marginLayoutParams.bottomMargin = this.$oldBottomMargin;
            this.this$0.getMViewControl().f9531a.g.setAlpha(1.0f);
            this.this$0.getMViewControl().f9531a.i.setAlpha(1.0f);
            this.this$0.getMViewControl().f9531a.h.setAlpha(1.0f);
            this.this$0.getMViewControl().f9531a.j.setLayoutParams(this.$contentLayoutParams);
            this.$onAnimationEnd.invoke();
        } else if (Intrinsics.areEqual(animator, this.$lightRadius)) {
            this.this$0.t.remove(AnimType.CORNER_RADIUS);
            AIAskContainer aIAskContainer = this.this$0;
            aIAskContainer.setCornerRadius(aIAskContainer.c);
        } else if (Intrinsics.areEqual(animator, this.$titleTvAlpha)) {
            this.this$0.getMViewControl().f9531a.e.setAlpha(1.0f);
            this.this$0.s.clear();
        }
    }
}
