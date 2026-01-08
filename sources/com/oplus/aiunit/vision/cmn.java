package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.transition.Transition;
import android.transition.TransitionValues;
import android.view.View;
import android.view.ViewGroup;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;

/* compiled from: ViewGroupResizeTransition.kt */
/* loaded from: classes10.dex */
public final class cmn extends Transition {

    /* compiled from: ViewGroupResizeTransition.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ TransitionValues $transitionValues;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(TransitionValues transitionValues) {
            super(0);
            this.$transitionValues = transitionValues;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "captureEndValues transitionValues:" + this.$transitionValues;
        }
    }

    /* compiled from: ViewGroupResizeTransition.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ TransitionValues $transitionValues;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(TransitionValues transitionValues) {
            super(0);
            this.$transitionValues = transitionValues;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "captureStartValues transitionValues:" + this.$transitionValues;
        }
    }

    /* compiled from: ViewGroupResizeTransition.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ TransitionValues $endValues;
        final /* synthetic */ ViewGroup $sceneRoot;
        final /* synthetic */ TransitionValues $startValues;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
            super(0);
            this.$sceneRoot = viewGroup;
            this.$startValues = transitionValues;
            this.$endValues = transitionValues2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "createAnimator sceneRoot:" + this.$sceneRoot + " startValues:" + this.$startValues + " endValues:" + this.$endValues;
        }
    }

    /* compiled from: ViewGroupResizeTransition.kt */
    /* loaded from: classes10.dex */
    public static final class d extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ View f2904a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;
        public final /* synthetic */ ObjectAnimator d;
        public final /* synthetic */ cmn e;
        public final /* synthetic */ int f;
        public final /* synthetic */ int g;

        public d(View view, int i, int i2, ObjectAnimator objectAnimator, cmn cmn, int i3, int i4) {
            this.f2904a = view;
            this.b = i;
            this.c = i2;
            this.d = objectAnimator;
            this.e = cmn;
            this.f = i3;
            this.g = i4;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            int i = this.b;
            View view = this.f2904a;
            view.setLeft(i);
            view.setRight(this.c);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public final void onAnimationPause(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            float animatedFraction = this.d.getAnimatedFraction();
            this.e.getClass();
            int i = this.f;
            int roundToInt = MathKt.roundToInt((((float) (this.b - i)) * animatedFraction) + ((float) i));
            int i2 = this.g;
            int roundToInt2 = MathKt.roundToInt((animatedFraction * ((float) (this.c - i2))) + ((float) i2));
            View view = this.f2904a;
            view.setLeft(roundToInt);
            view.setRight(roundToInt2);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public final void onAnimationResume(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            int i = this.b;
            View view = this.f2904a;
            view.setLeft(i);
            view.setRight(this.c);
        }
    }

    public cmn() {
        addTarget(ViewGroup.class);
    }

    public static void a(TransitionValues transitionValues) {
        ViewGroup viewGroup;
        View view = transitionValues.view;
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            Map map = transitionValues.values;
            Intrinsics.checkNotNullExpressionValue(map, "values");
            map.put("values_left", Integer.valueOf(viewGroup.getLeft()));
            Map map2 = transitionValues.values;
            Intrinsics.checkNotNullExpressionValue(map2, "values");
            map2.put("values_right", Integer.valueOf(viewGroup.getRight()));
        }
    }

    @Override // android.transition.Transition
    public final void captureEndValues(TransitionValues transitionValues) {
        Intrinsics.checkNotNullParameter(transitionValues, "transitionValues");
        a(transitionValues);
        kg8.i("ViewGroupResizeTransition", new a(transitionValues), 2);
    }

    @Override // android.transition.Transition
    public final void captureStartValues(TransitionValues transitionValues) {
        Intrinsics.checkNotNullParameter(transitionValues, "transitionValues");
        a(transitionValues);
        kg8.i("ViewGroupResizeTransition", new b(transitionValues), 2);
    }

    @Override // android.transition.Transition
    public final Animator createAnimator(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        View view;
        View view2;
        Integer num;
        int i;
        Integer num2;
        int i2;
        Integer num3;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(viewGroup, "sceneRoot");
        Integer num4 = null;
        if (transitionValues != null) {
            view = transitionValues.view;
        } else {
            view = null;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (transitionValues2 != null) {
            view2 = transitionValues2.view;
        } else {
            view2 = null;
        }
        if (!(view2 instanceof ViewGroup)) {
            return null;
        }
        kg8.i("ViewGroupResizeTransition", new c(viewGroup, transitionValues, transitionValues2), 2);
        View view3 = transitionValues2.view;
        Intrinsics.checkNotNullExpressionValue(view3, "view");
        Object obj = transitionValues.values.get("values_left");
        if (obj instanceof Integer) {
            num = (Integer) obj;
        } else {
            num = null;
        }
        if (num != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        Object obj2 = transitionValues.values.get("values_right");
        if (obj2 instanceof Integer) {
            num2 = (Integer) obj2;
        } else {
            num2 = null;
        }
        if (num2 != null) {
            i2 = num2.intValue();
        } else {
            i2 = transitionValues.view.getWidth();
        }
        Object obj3 = transitionValues2.values.get("values_left");
        if (obj3 instanceof Integer) {
            num3 = (Integer) obj3;
        } else {
            num3 = null;
        }
        if (num3 != null) {
            i3 = num3.intValue();
        } else {
            i3 = 0;
        }
        Object obj4 = transitionValues2.values.get("values_right");
        if (obj4 instanceof Integer) {
            num4 = (Integer) obj4;
        }
        if (num4 != null) {
            i4 = num4.intValue();
        } else {
            i4 = transitionValues2.view.getWidth();
        }
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view3, PropertyValuesHolder.ofInt("left", i, i3), PropertyValuesHolder.ofInt("right", i2, i4));
        Intrinsics.checkNotNullExpressionValue(ofPropertyValuesHolder, "ofPropertyValuesHolder(...)");
        d dVar = new d(view3, i3, i4, ofPropertyValuesHolder, this, i, i2);
        ofPropertyValuesHolder.addListener(dVar);
        ofPropertyValuesHolder.addPauseListener(dVar);
        return ofPropertyValuesHolder;
    }
}
