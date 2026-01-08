package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.google.android.material.chip.ChipGroup;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SimpleAnimaScene.kt */
@SourceDebugExtension({"SMAP\nSimpleAnimaScene.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimpleAnimaScene.kt\ncom/oplus/support/dmp/aiask/anima/ResultToTvAnimaScene\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,560:1\n1#2:561\n350#3:562\n368#3:563\n*S KotlinDebug\n*F\n+ 1 SimpleAnimaScene.kt\ncom/oplus/support/dmp/aiask/anima/ResultToTvAnimaScene\n*L\n419#1:562\n420#1:563\n*E\n"})
/* loaded from: classes8.dex */
public final class m4j extends hnk {
    public final View i;
    public final View j;
    public final View k;

    /* compiled from: SimpleAnimaScene.kt */
    /* loaded from: classes8.dex */
    public static final class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ View f7035a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;

        public a(View view, int i, int i2) {
            this.f7035a = view;
            this.b = i;
            this.c = i2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            super.onAnimationCancel(animator);
            View view = this.f7035a;
            view.setVisibility(8);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = -2;
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = this.b;
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = this.c;
            view.setLayoutParams(layoutParams2);
            view.setAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            View view = this.f7035a;
            view.setVisibility(8);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = -2;
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = this.b;
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = this.c;
            view.setLayoutParams(layoutParams2);
            view.setAlpha(1.0f);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m4j(ChipGroup chipGroup, LinearLayout linearLayout, TextView textView) {
        super("ResultToTvAnimaScene", null);
        Intrinsics.checkNotNullParameter(chipGroup, "mSuggestChipGroup");
        Intrinsics.checkNotNullParameter(linearLayout, "mResultRv");
        Intrinsics.checkNotNullParameter(textView, "mDisclaimerTv");
        this.i = chipGroup;
        this.j = linearLayout;
        this.k = textView;
    }

    public static AnimatorSet d(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = null;
        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            i = marginLayoutParams.topMargin;
        } else {
            i = 0;
        }
        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
        if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
        }
        if (marginLayoutParams3 != null) {
            i2 = marginLayoutParams3.bottomMargin;
        } else {
            i2 = 0;
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(view.getMeasuredHeight(), 0);
        ofInt.setDuration(400L);
        ofInt.setInterpolator(new COUIMoveEaseInterpolator());
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(marginLayoutParams2, view) { // from class: com.oplus.aiunit.vision.k4j

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ ViewGroup.MarginLayoutParams f6149a;
            public final /* synthetic */ View b;

            {
                this.f6149a = r1;
                this.b = r2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = this.f6149a;
                Intrinsics.checkNotNullParameter(marginLayoutParams4, "$params");
                View view2 = this.b;
                Intrinsics.checkNotNullParameter(view2, "$view");
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                marginLayoutParams4.height = ((Integer) animatedValue).intValue();
                view2.setLayoutParams(marginLayoutParams4);
            }
        });
        ValueAnimator ofInt2 = ValueAnimator.ofInt(i, 0);
        ofInt2.setDuration(150L);
        ofInt2.setInterpolator(new COUIMoveEaseInterpolator());
        ofInt2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(i2, i, marginLayoutParams2, view) { // from class: com.oplus.aiunit.vision.l4j

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ int f6614a;
            public final /* synthetic */ int b;
            public final /* synthetic */ ViewGroup.MarginLayoutParams c;
            public final /* synthetic */ View d;

            {
                this.f6614a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = this.c;
                Intrinsics.checkNotNullParameter(marginLayoutParams4, "$params");
                View view2 = this.d;
                Intrinsics.checkNotNullParameter(view2, "$view");
                Intrinsics.checkNotNullParameter(valueAnimator, "animation");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                int intValue = ((Integer) animatedValue).intValue();
                marginLayoutParams4.topMargin = intValue;
                marginLayoutParams4.bottomMargin = (int) ((((float) intValue) * ((float) this.f6614a)) / ((float) this.b));
                view2.setLayoutParams(marginLayoutParams4);
            }
        });
        ObjectAnimator a2 = fz0.a(view, "alpha", view.getAlpha(), 0.0f, 0, 100, new COUIMoveEaseInterpolator());
        a2.addUpdateListener(new b5c(view, 1));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ofInt, a2, ofInt2);
        animatorSet.addListener(new a(view, i, i2));
        return animatorSet;
    }

    @Override // com.oplus.aiunit.vision.hnk
    public final void b(ink ink) {
        Intrinsics.checkNotNullParameter(ink, "onCompleted");
        ArrayList arrayList = new ArrayList();
        View view = this.j;
        if (view.getVisibility() == 0) {
            arrayList.add(d(view));
        }
        View view2 = this.i;
        if (view2.getVisibility() == 0) {
            arrayList.add(d(view2));
        }
        View view3 = this.k;
        if (view3.getVisibility() == 0) {
            arrayList.add(d(view3));
        }
        if (!arrayList.isEmpty()) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList);
            ink.invoke((ink) animatorSet);
            return;
        }
        ink.invoke((ink) null);
    }
}
