package com.oplus.aiunit.vision;

import android.animation.Animator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlphaAnimator.kt */
/* loaded from: classes9.dex */
public final /* synthetic */ class eq0 extends FunctionReferenceImpl implements Function1<Animator, Unit> {
    public eq0(Object obj) {
        super(1, obj, fq0.class, "notifyAnimationEnd", "notifyAnimationEnd(Landroid/animation/Animator;)V", 0);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Animator animator) {
        invoke(animator);
        return Unit.INSTANCE;
    }

    public final void invoke(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "p0");
        fq0 fq0 = (fq0) this.receiver;
        Function1<? super Float, Unit> function1 = fq0.e;
        if (function1 != null) {
            function1.invoke(Float.valueOf(fq0.b ? 1.0f : 0.0f));
        }
        fq0.h = false;
    }
}
