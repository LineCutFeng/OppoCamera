package com.oplus.aiunit.vision;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.dynamicanimation.animation.DynamicAnimation;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplus.gallery.basebiz.widget.BackgroundBlurView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BlurViewHelper.kt */
@SourceDebugExtension({"SMAP\nBlurViewHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlurViewHelper.kt\ncom/oplus/gallery/albumsetpage/shortcutalbum/BlurViewHelper\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,311:1\n283#2,2:312\n283#2,2:315\n1#3:314\n*S KotlinDebug\n*F\n+ 1 BlurViewHelper.kt\ncom/oplus/gallery/albumsetpage/shortcutalbum/BlurViewHelper\n*L\n173#1:312,2\n265#1:315,2\n*E\n"})
/* loaded from: classes8.dex */
public final class a92 {

    /* renamed from: a  reason: collision with root package name */
    public final View f1832a;
    public final ViewGroup b;
    public final r38 c;
    public final Context d;
    public final BackgroundBlurView e;
    public ImageView f;

    public a92(View view, ViewGroup viewGroup, r38 r38) {
        Intrinsics.checkNotNullParameter(view, "originalView");
        Intrinsics.checkNotNullParameter(viewGroup, "parentView");
        Intrinsics.checkNotNullParameter(r38, "floatingViewParams");
        this.f1832a = view;
        this.b = viewGroup;
        this.c = r38;
        Context context = view.getContext();
        this.d = context;
        BackgroundBlurView backgroundBlurView = new BackgroundBlurView(context);
        backgroundBlurView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.e = backgroundBlurView;
    }

    public static ValueAnimator a(float f, float f2, Function1 function1) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        ofFloat.setDuration(200L);
        ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat.addUpdateListener(new t82(function1, 0));
        ofFloat.start();
        Intrinsics.checkNotNullExpressionValue(ofFloat, "apply(...)");
        return ofFloat;
    }

    public final AnimatorSet b(float f, float f2) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(new COUIEaseInterpolator());
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.e, "alpha", f, f2));
        animatorSet.setStartDelay(0);
        animatorSet.start();
        return animatorSet;
    }

    public final void c() {
        ImageView imageView;
        if (this.c.c && (imageView = this.f) != null) {
            COUISpringForce cOUISpringForce = new COUISpringForce(1.0f);
            cOUISpringForce.setBounce(0.2f);
            cOUISpringForce.setResponse(0.4f);
            COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(imageView, DynamicAnimation.SCALE_X);
            cOUISpringAnimation.setSpring(cOUISpringForce);
            cOUISpringAnimation.setStartVelocity(0.0f);
            COUISpringAnimation cOUISpringAnimation2 = new COUISpringAnimation(imageView, DynamicAnimation.SCALE_Y);
            cOUISpringAnimation2.setSpring(cOUISpringForce);
            cOUISpringAnimation2.setStartVelocity(0.0f);
            cOUISpringAnimation.start();
            cOUISpringAnimation2.start();
        }
    }
}
