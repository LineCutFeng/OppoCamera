package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ea4;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: CollageFloatActionBarViewBinder.kt */
/* loaded from: classes8.dex */
public final class ba4 extends Lambda implements Function0<String> {
    final /* synthetic */ ea4.b $floatActionBarState;
    final /* synthetic */ float $translationX;
    final /* synthetic */ Ref.FloatRef $translationY;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ba4(float f, Ref.FloatRef floatRef, ea4.b bVar) {
        super(0);
        this.$translationX = f;
        this.$translationY = floatRef;
        this.$floatActionBarState = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[calculatePosition] " + this.$translationX + ", " + this.$translationY.element + ",  floatActionBarState=" + this.$floatActionBarState;
    }
}
