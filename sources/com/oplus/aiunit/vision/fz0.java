package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.BaseInterpolator;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: AnimatorUtils.kt */
/* loaded from: classes8.dex */
public final class fz0 {

    /* compiled from: AnimatorUtils.kt */
    /* loaded from: classes8.dex */
    public static final class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Map<Animator, Boolean> f4347a;
        public final /* synthetic */ Animator b;
        public final /* synthetic */ Function1<Animator, Unit> c;
        public final /* synthetic */ Function1<Animator, Unit> d;

        public a(LinkedHashMap linkedHashMap, Animator animator, Function1 function1, Function1 function12) {
            this.f4347a = linkedHashMap;
            this.b = animator;
            this.c = function1;
            this.d = function12;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            super.onAnimationCancel(animator);
            this.f4347a.put(this.b, Boolean.TRUE);
            this.d.invoke(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            super.onAnimationEnd(animator);
            Boolean bool = Boolean.FALSE;
            Map<Animator, Boolean> map = this.f4347a;
            Animator animator2 = this.b;
            if (!map.getOrDefault(animator2, bool).booleanValue()) {
                this.c.invoke(animator2);
            }
        }
    }

    @JvmStatic
    public static final ObjectAnimator a(View view, String str, float f, float f2, long j, long j2, BaseInterpolator baseInterpolator) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(str, "propertyName");
        Intrinsics.checkNotNullParameter(baseInterpolator, "interpolator");
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, str, f, f2);
        ofFloat.setStartDelay(j);
        ofFloat.setDuration(j2);
        ofFloat.setInterpolator(baseInterpolator);
        Intrinsics.checkNotNullExpressionValue(ofFloat, "apply(...)");
        return ofFloat;
    }

    @JvmStatic
    public static final ObjectAnimator b(View view, String str, float f, float f2, long j, long j2, BaseInterpolator baseInterpolator, Function1 function1) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(str, "propertyName");
        Intrinsics.checkNotNullParameter(baseInterpolator, "interpolator");
        Intrinsics.checkNotNullParameter(function1, "onAnimationCancel");
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, str, f, f2);
        Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = f;
        ofFloat.setStartDelay(j);
        ofFloat.setDuration(j2);
        ofFloat.setInterpolator(baseInterpolator);
        ofFloat.addUpdateListener(new qj2(floatRef, 2));
        ofFloat.addListener(new dz0(function1, floatRef));
        Intrinsics.checkNotNullExpressionValue(ofFloat, "apply(...)");
        return ofFloat;
    }

    @JvmStatic
    public static final AnimatorSet c(Animator[] animatorArr, Function1<? super Animator, Unit> function1, Function1<? super Animator, Unit> function12) {
        Intrinsics.checkNotNullParameter(animatorArr, "items");
        Intrinsics.checkNotNullParameter(function1, "animationCancel");
        Intrinsics.checkNotNullParameter(function12, "animationEnd");
        AnimatorSet animatorSet = new AnimatorSet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<Animator> filterNotNull = ArraysKt.filterNotNull(animatorArr);
        animatorSet.playTogether(filterNotNull);
        for (Animator animator : filterNotNull) {
            linkedHashMap.put(animator, Boolean.FALSE);
            animator.addListener(new a(linkedHashMap, animator, function12, function1));
        }
        animatorSet.start();
        return animatorSet;
    }

    @JvmStatic
    public static final ValueAnimator d(View view, int i, int i2, long j, COUIMoveEaseInterpolator cOUIMoveEaseInterpolator, Function1 function1, Function1 function12) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(cOUIMoveEaseInterpolator, "interpolator");
        Intrinsics.checkNotNullParameter(function1, "onAnimationCancel");
        Intrinsics.checkNotNullParameter(function12, "onAnimationEnd");
        ValueAnimator ofInt = ValueAnimator.ofInt(i, i2);
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = i;
        ofInt.setInterpolator(cOUIMoveEaseInterpolator);
        ofInt.setDuration(400L);
        ofInt.setStartDelay(j);
        ofInt.addUpdateListener(new ud3(intRef, view, 1));
        ofInt.addListener(new gz0(booleanRef, function12, i2, function1, intRef));
        ofInt.start();
        Intrinsics.checkNotNullExpressionValue(ofInt, "apply(...)");
        return ofInt;
    }
}
