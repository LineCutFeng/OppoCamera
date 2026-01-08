package com.oplus.aiunit.vision;

import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TogetherSpringAnimationSet.kt */
/* loaded from: classes9.dex */
public final class nim extends Lambda implements Function2<String, COUISpringAnimation, Unit> {
    public static final nim INSTANCE = new nim();

    public nim() {
        super(2);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, COUISpringAnimation cOUISpringAnimation) {
        invoke(str, cOUISpringAnimation);
        return Unit.INSTANCE;
    }

    public final void invoke(String str, COUISpringAnimation cOUISpringAnimation) {
        Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(cOUISpringAnimation, "animation");
        cOUISpringAnimation.cancel();
    }
}
