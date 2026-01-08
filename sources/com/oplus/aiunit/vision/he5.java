package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import com.oplus.anim.EffectiveAnimationView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DetailInfoViewWrapper.kt */
/* loaded from: classes9.dex */
public final class he5 extends Lambda implements Function0<String> {
    final /* synthetic */ ValueAnimator $valueAnimator;
    final /* synthetic */ ae5 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public he5(ae5 ae5, ValueAnimator valueAnimator) {
        super(0);
        this.this$0 = ae5;
        this.$valueAnimator = valueAnimator;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("onAnimationUpdate currentFrame=");
        EffectiveAnimationView effectiveAnimationView = this.this$0.f1890a;
        sb.append(effectiveAnimationView != null ? Integer.valueOf(effectiveAnimationView.getFrame()) : null);
        sb.append(",value:");
        sb.append(this.$valueAnimator.getAnimatedValue());
        return sb.toString();
    }
}
