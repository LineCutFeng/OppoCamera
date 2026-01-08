package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BrightenCompareComponent.kt */
/* loaded from: classes9.dex */
public final class jd2 extends Lambda implements Function1<Animator, Unit> {
    final /* synthetic */ Function0<Unit> $onEnd;
    final /* synthetic */ View $view;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jd2(View view, Function0<Unit> function0) {
        super(1);
        this.$view = view;
        this.$onEnd = function0;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Animator animator) {
        invoke(animator);
        return Unit.INSTANCE;
    }

    public final void invoke(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "it");
        this.$view.setAlpha(0.0f);
        this.$onEnd.invoke();
    }
}
