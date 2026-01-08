package com.oplus.aiunit.vision;

import android.animation.Animator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageTransition.kt */
/* loaded from: classes8.dex */
public final class qj1 extends Lambda implements Function1<Animator, Unit> {
    final /* synthetic */ Function0<Unit> $onStart;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qj1(Function0<Unit> function0) {
        super(1);
        this.$onStart = function0;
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
        this.$onStart.invoke();
    }
}
