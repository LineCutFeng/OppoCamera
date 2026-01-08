package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import com.coui.appcompat.animation.COUILinearInterpolator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PopoutProgressMocker.kt */
/* loaded from: classes8.dex */
public final class xih extends Lambda implements Function0<Unit> {
    final /* synthetic */ zih this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xih(zih zih) {
        super(0);
        this.this$0 = zih;
    }

    public static final void invoke$lambda$2$lambda$1(zih zih, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(zih, "this$0");
        Intrinsics.checkNotNullParameter(valueAnimator, "anim");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float floatValue = ((Float) animatedValue).floatValue() * 100.0f;
        zih.e = floatValue;
        Function1<? super Float, Unit> function1 = zih.d;
        if (function1 != null) {
            function1.invoke(Float.valueOf(zih.a(floatValue)));
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        zih zih = this.this$0;
        if (zih.f == null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, zih.b);
            zih zih2 = this.this$0;
            ofFloat.setDuration(6000L);
            ofFloat.setRepeatCount(0);
            ofFloat.setInterpolator(new COUILinearInterpolator());
            ofFloat.addUpdateListener(new wih(zih2, 0));
            zih.f = ofFloat;
            ValueAnimator valueAnimator = this.this$0.f;
            if (valueAnimator != null) {
                valueAnimator.start();
            }
        }
    }
}
