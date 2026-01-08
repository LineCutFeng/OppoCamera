package com.oplus.aiunit.vision;

import android.animation.Animator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: InterruptibleAnimator.kt */
/* loaded from: classes9.dex */
public final class r8b extends Lambda implements Function1<Animator, Unit> {
    public static final r8b INSTANCE = new r8b();

    public r8b() {
        super(1);
    }

    public final void invoke(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "it");
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Animator animator) {
        invoke(animator);
        return Unit.INSTANCE;
    }
}
