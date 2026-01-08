package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeSection.kt */
/* loaded from: classes10.dex */
public final class b6 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isReachingHorizontalBorder;
    final /* synthetic */ boolean $isReachingTwoBorder;
    final /* synthetic */ boolean $shouldScroll;
    final /* synthetic */ boolean $shouldZoomIn;
    final /* synthetic */ float $translateX;
    final /* synthetic */ float $translateY;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b6(float f, float f2, boolean z, boolean z2, boolean z3, boolean z4) {
        super(0);
        this.$translateX = f;
        this.$translateY = f2;
        this.$shouldScroll = z;
        this.$shouldZoomIn = z2;
        this.$isReachingHorizontalBorder = z3;
        this.$isReachingTwoBorder = z4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "zoomIn: translateX = " + this.$translateX + " , translateY = " + this.$translateY + " , shouldScroll = " + this.$shouldScroll + " , shouldZoomIn = " + this.$shouldZoomIn + " , isReachingHorizontalBorder = " + this.$isReachingHorizontalBorder + " , isReachingTwoBorder = " + this.$isReachingTwoBorder;
    }
}
