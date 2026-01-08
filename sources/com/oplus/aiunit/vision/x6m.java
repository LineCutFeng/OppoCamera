package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbnailTransitionDrawable.kt */
/* loaded from: classes9.dex */
public final class x6m extends Lambda implements Function0<String> {
    final /* synthetic */ ValueAnimator $anim;
    final /* synthetic */ boolean $idQuickAnimationShort;
    final /* synthetic */ boolean $isQuickAnimDurationShot;
    final /* synthetic */ boolean $useAnim;
    final /* synthetic */ o6m this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x6m(o6m o6m, boolean z, boolean z2, boolean z3, ValueAnimator valueAnimator) {
        super(0);
        this.this$0 = o6m;
        this.$useAnim = z;
        this.$isQuickAnimDurationShot = z2;
        this.$idQuickAnimationShort = z3;
        this.$anim = valueAnimator;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[startAnimator]id:" + this.this$0.h + " , useAnim:" + this.$useAnim + " , isQuickAnimDurationShot: " + this.$isQuickAnimDurationShot + " , idQuickAnimationShort: " + this.$idQuickAnimationShort + " , dur: " + this.$anim.getDuration();
    }
}
