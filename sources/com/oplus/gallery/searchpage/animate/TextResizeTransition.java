package com.oplus.gallery.searchpage.animate;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.transition.Transition;
import android.transition.TransitionValues;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.oplus.aiunit.vision.kg8;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: TextResizeTransition.kt */
/* loaded from: classes10.dex */
public final class TextResizeTransition extends Transition {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f15362a = 0;

    /* compiled from: TextResizeTransition.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/searchpage/animate/TextResizeTransition$Companion;", "", "()V", "PROPERTY_LEFT", "", "PROPERTY_RIGHT", "TAG", "VALUES_FONT_SIZE", "VALUES_LEFT", "VALUES_RIGHT", "searchpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(null);
    }

    public TextResizeTransition() {
        addTarget(TextView.class);
    }

    public static void a(TransitionValues transitionValues) {
        TextView textView;
        if (b(transitionValues)) {
            View view = transitionValues.view;
            if (view instanceof TextView) {
                textView = (TextView) view;
            } else {
                textView = null;
            }
            if (textView != null) {
                Map map = transitionValues.values;
                Intrinsics.checkNotNullExpressionValue(map, "values");
                map.put("TextResize:fontSize", Float.valueOf(textView.getTextSize()));
                Map map2 = transitionValues.values;
                Intrinsics.checkNotNullExpressionValue(map2, "values");
                map2.put("values_left", Integer.valueOf(textView.getLeft()));
                Map map3 = transitionValues.values;
                Intrinsics.checkNotNullExpressionValue(map3, "values");
                map3.put("values_right", Integer.valueOf(textView.getRight()));
            }
        }
    }

    public static boolean b(TransitionValues transitionValues) {
        String str;
        View view;
        if (transitionValues == null || (view = transitionValues.view) == null) {
            str = null;
        } else {
            str = view.getTransitionName();
        }
        return Intrinsics.areEqual("input_text_transition", str);
    }

    @Override // android.transition.Transition
    public final void captureEndValues(TransitionValues transitionValues) {
        Intrinsics.checkNotNullParameter(transitionValues, "transitionValues");
        a(transitionValues);
        kg8.i("TextResizeTransition", new Function0<String>(transitionValues) { // from class: com.oplus.gallery.searchpage.animate.TextResizeTransition$captureEndValues$1
            final /* synthetic */ TransitionValues $transitionValues;

            {
                this.$transitionValues = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "captureEndValues transitionValues:" + this.$transitionValues;
            }
        }, 2);
    }

    @Override // android.transition.Transition
    public final void captureStartValues(TransitionValues transitionValues) {
        Intrinsics.checkNotNullParameter(transitionValues, "transitionValues");
        a(transitionValues);
        kg8.i("TextResizeTransition", new Function0<String>(transitionValues) { // from class: com.oplus.gallery.searchpage.animate.TextResizeTransition$captureStartValues$1
            final /* synthetic */ TransitionValues $transitionValues;

            {
                this.$transitionValues = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "captureStartValues transitionValues:" + this.$transitionValues;
            }
        }, 2);
    }

    @Override // android.transition.Transition
    public final Animator createAnimator(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        Integer num;
        int i;
        Integer num2;
        int i2;
        Integer num3;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(viewGroup, "sceneRoot");
        Integer num4 = null;
        if (transitionValues == null || transitionValues2 == null || !b(transitionValues) || !b(transitionValues2)) {
            return null;
        }
        kg8.i("TextResizeTransition", new Function0<String>(viewGroup, transitionValues, transitionValues2) { // from class: com.oplus.gallery.searchpage.animate.TextResizeTransition$createAnimator$1
            final /* synthetic */ TransitionValues $endValues;
            final /* synthetic */ ViewGroup $sceneRoot;
            final /* synthetic */ TransitionValues $startValues;

            {
                this.$sceneRoot = r1;
                this.$startValues = r2;
                this.$endValues = r3;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "createAnimator sceneRoot:" + this.$sceneRoot + " startValues:" + this.$startValues + " endValues:" + this.$endValues;
            }
        }, 2);
        View view = transitionValues2.view;
        Intrinsics.checkNotNullExpressionValue(view, "view");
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
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofInt("left", i, i3), PropertyValuesHolder.ofInt("right", i2, i4));
        Intrinsics.checkNotNullExpressionValue(ofPropertyValuesHolder, "ofPropertyValuesHolder(...)");
        TextResizeTransition$createAnimator$listener$1 textResizeTransition$createAnimator$listener$1 = new AnimatorListenerAdapter(view, i3, i4, ofPropertyValuesHolder, this, i, i2) { // from class: com.oplus.gallery.searchpage.animate.TextResizeTransition$createAnimator$listener$1
            final /* synthetic */ ObjectAnimator $animator;
            final /* synthetic */ int $endLeft;
            final /* synthetic */ int $endRight;
            final /* synthetic */ View $endView;
            final /* synthetic */ int $startLeft;
            final /* synthetic */ int $startRight;
            final /* synthetic */ TextResizeTransition this$0;

            {
                this.$endView = r1;
                this.$endLeft = r2;
                this.$endRight = r3;
                this.$animator = r4;
                this.this$0 = r5;
                this.$startLeft = r6;
                this.$startRight = r7;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animation");
                this.$endView.setLeft(this.$endLeft);
                this.$endView.setRight(this.$endRight);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
            public void onAnimationPause(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animation");
                float animatedFraction = this.$animator.getAnimatedFraction();
                TextResizeTransition textResizeTransition = this.this$0;
                int i5 = this.$startLeft;
                int i6 = this.$endLeft;
                int i7 = TextResizeTransition.f15362a;
                textResizeTransition.getClass();
                int roundToInt = MathKt.roundToInt((((float) (i6 - i5)) * animatedFraction) + ((float) i5));
                TextResizeTransition textResizeTransition2 = this.this$0;
                int i8 = this.$startRight;
                int i9 = this.$endRight;
                textResizeTransition2.getClass();
                int roundToInt2 = MathKt.roundToInt((animatedFraction * ((float) (i9 - i8))) + ((float) i8));
                this.$endView.setLeft(roundToInt);
                this.$endView.setRight(roundToInt2);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
            public void onAnimationResume(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animation");
                this.$endView.setLeft(this.$endLeft);
                this.$endView.setRight(this.$endRight);
            }
        };
        ofPropertyValuesHolder.addListener(textResizeTransition$createAnimator$listener$1);
        ofPropertyValuesHolder.addPauseListener(textResizeTransition$createAnimator$listener$1);
        return ofPropertyValuesHolder;
    }
}
