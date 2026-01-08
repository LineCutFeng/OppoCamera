package com.oplus.aiunit.vision;

import com.airbnb.lottie.LottieAnimationView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BestTakeChoosePopView.kt */
/* loaded from: classes10.dex */
public final class x12 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isLoadComplete;
    final /* synthetic */ LottieAnimationView $loadingView;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x12(boolean z, LottieAnimationView lottieAnimationView) {
        super(0);
        this.$isLoadComplete = z;
        this.$loadingView = lottieAnimationView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "loadingExpressionItem isLoadComplete = " + this.$isLoadComplete + " , isAnimating = " + this.$loadingView.isAnimating() + " , progress = " + this.$loadingView.getProgress();
    }
}
