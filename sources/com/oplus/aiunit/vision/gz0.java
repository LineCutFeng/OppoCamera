package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: AnimatorUtils.kt */
/* loaded from: classes8.dex */
public final class gz0 extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ref.BooleanRef f4858a;
    public final /* synthetic */ Function1<Integer, Unit> b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Function1<Integer, Unit> d;
    public final /* synthetic */ Ref.IntRef e;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public gz0(Ref.BooleanRef booleanRef, Function1<? super Integer, Unit> function1, int i, Function1<? super Integer, Unit> function12, Ref.IntRef intRef) {
        this.f4858a = booleanRef;
        this.b = function1;
        this.c = i;
        this.d = function12;
        this.e = intRef;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        super.onAnimationCancel(animator);
        this.f4858a.element = true;
        this.d.invoke(Integer.valueOf(this.e.element));
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        super.onAnimationEnd(animator);
        if (!this.f4858a.element) {
            this.b.invoke(Integer.valueOf(this.c));
        }
    }
}
