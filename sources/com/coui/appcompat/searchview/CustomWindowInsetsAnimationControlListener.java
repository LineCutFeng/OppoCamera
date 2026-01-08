package com.coui.appcompat.searchview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.graphics.Insets;
import android.view.WindowInsetsAnimationControlListener;
import android.view.WindowInsetsAnimationController;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import androidx.annotation.RequiresApi;
import com.coui.appcompat.searchview.CustomWindowInsetsAnimationControlListener;
import com.oplus.aiunit.vision.s15;
import com.oplus.aiunit.vision.u15;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CustomWindowInsetsAnimationControlListener.kt */
@RequiresApi(api = 30)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0005H\u0016J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0003H\u0002R\u0014\u0010\t\u001a\u00020\u00078BX\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/coui/appcompat/searchview/CustomWindowInsetsAnimationControlListener;", "Landroid/view/WindowInsetsAnimationControlListener;", "mShow", "", "mDuration", "", "mInsetsInterpolator", "Landroid/view/animation/Interpolator;", "(ZILandroid/view/animation/Interpolator;)V", "alphaInterpolator", "getAlphaInterpolator", "()Landroid/view/animation/Interpolator;", "mAnimator", "Landroid/animation/Animator;", "onCancelled", "", "controller", "Landroid/view/WindowInsetsAnimationController;", "onFinished", "onReady", "types", "runTransition", "Landroid/animation/ValueAnimator;", "show", "Companion", "coui-support-toolbar_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CustomWindowInsetsAnimationControlListener implements WindowInsetsAnimationControlListener {
    public static final Companion Companion = new Companion(null);
    private static final Interpolator FAST_OUT_LINEAR_IN_INTERPOLATOR = new PathInterpolator(0.4f, 0.0f, 1.0f, 1.0f);
    private static final TypeEvaluator<Insets> INSETS_EVALUATOR = new u15();
    private Animator mAnimator;
    private final int mDuration;
    private final Interpolator mInsetsInterpolator;
    private final boolean mShow;

    /* compiled from: CustomWindowInsetsAnimationControlListener.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u001f\u0010\u0005\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/coui/appcompat/searchview/CustomWindowInsetsAnimationControlListener$Companion;", "", "()V", "FAST_OUT_LINEAR_IN_INTERPOLATOR", "Landroid/view/animation/Interpolator;", "INSETS_EVALUATOR", "Landroid/animation/TypeEvaluator;", "Landroid/graphics/Insets;", "kotlin.jvm.PlatformType", "getINSETS_EVALUATOR", "()Landroid/animation/TypeEvaluator;", "coui-support-toolbar_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TypeEvaluator<Insets> getINSETS_EVALUATOR() {
            return CustomWindowInsetsAnimationControlListener.INSETS_EVALUATOR;
        }

        private Companion() {
        }
    }

    public CustomWindowInsetsAnimationControlListener(boolean z, int i, Interpolator interpolator) {
        Intrinsics.checkNotNullParameter(interpolator, "mInsetsInterpolator");
        this.mShow = z;
        this.mDuration = i;
        this.mInsetsInterpolator = interpolator;
    }

    /* access modifiers changed from: private */
    public static final Insets INSETS_EVALUATOR$lambda$2(float f, Insets insets, Insets insets2) {
        Intrinsics.checkNotNullParameter(insets, "startValue");
        Intrinsics.checkNotNullParameter(insets2, "endValue");
        int i = insets.left;
        float f2 = (float) i;
        int i2 = insets.top;
        float f3 = (float) i2;
        int i3 = insets.right;
        float f4 = (float) i3;
        int i4 = insets.bottom;
        return Insets.of((int) ((((float) (insets2.left - i)) * f) + f2), (int) ((((float) (insets2.top - i2)) * f) + f3), (int) ((((float) (insets2.right - i3)) * f) + f4), (int) ((f * ((float) (insets2.bottom - i4))) + ((float) i4)));
    }

    /* access modifiers changed from: private */
    public static final float _get_alphaInterpolator_$lambda$1(float f) {
        return Math.min(1.0f, ((float) 2) * f);
    }

    private final Interpolator getAlphaInterpolator() {
        if (this.mShow) {
            return new s15();
        }
        return FAST_OUT_LINEAR_IN_INTERPOLATOR;
    }

    private final ValueAnimator runTransition(WindowInsetsAnimationController windowInsetsAnimationController, boolean z) {
        Insets insets;
        Insets insets2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration((long) this.mDuration);
        ofFloat.setInterpolator(new LinearInterpolator());
        Interpolator interpolator = this.mInsetsInterpolator;
        Interpolator alphaInterpolator = getAlphaInterpolator();
        if (z) {
            insets = windowInsetsAnimationController.getHiddenStateInsets();
        } else {
            insets = windowInsetsAnimationController.getShownStateInsets();
        }
        Intrinsics.checkNotNullExpressionValue(insets, "if (show) controller.hid…ntroller.shownStateInsets");
        if (z) {
            insets2 = windowInsetsAnimationController.getShownStateInsets();
        } else {
            insets2 = windowInsetsAnimationController.getHiddenStateInsets();
        }
        Intrinsics.checkNotNullExpressionValue(insets2, "if (show) controller.sho…troller.hiddenStateInsets");
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(windowInsetsAnimationController, ofFloat, this, interpolator, insets, insets2, alphaInterpolator) { // from class: com.oplus.aiunit.vision.t15

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ WindowInsetsAnimationController f10172a;
            public final /* synthetic */ ValueAnimator b;
            public final /* synthetic */ CustomWindowInsetsAnimationControlListener c;
            public final /* synthetic */ Interpolator d;
            public final /* synthetic */ Insets e;
            public final /* synthetic */ Insets f;
            public final /* synthetic */ Interpolator g;

            {
                this.f10172a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
                this.f = r6;
                this.g = r7;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                CustomWindowInsetsAnimationControlListener.runTransition$lambda$0(this.f10172a, this.b, this.c, this.d, this.e, this.f, this.g, valueAnimator);
            }
        });
        ofFloat.addListener(new AnimatorListenerAdapter(windowInsetsAnimationController, z) { // from class: com.coui.appcompat.searchview.CustomWindowInsetsAnimationControlListener$runTransition$2
            final /* synthetic */ WindowInsetsAnimationController $controller;
            final /* synthetic */ boolean $show;

            {
                this.$controller = r1;
                this.$show = r2;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animation");
                if (!this.$controller.isCancelled()) {
                    this.$controller.finish(this.$show);
                }
            }
        });
        ofFloat.start();
        Intrinsics.checkNotNullExpressionValue(ofFloat, "animator");
        return ofFloat;
    }

    /* access modifiers changed from: private */
    public static final void runTransition$lambda$0(WindowInsetsAnimationController windowInsetsAnimationController, ValueAnimator valueAnimator, CustomWindowInsetsAnimationControlListener customWindowInsetsAnimationControlListener, Interpolator interpolator, Insets insets, Insets insets2, Interpolator interpolator2, ValueAnimator valueAnimator2) {
        float f;
        Intrinsics.checkNotNullParameter(windowInsetsAnimationController, "$controller");
        Intrinsics.checkNotNullParameter(customWindowInsetsAnimationControlListener, "this$0");
        Intrinsics.checkNotNullParameter(interpolator, "$insetsInterpolator");
        Intrinsics.checkNotNullParameter(insets, "$start");
        Intrinsics.checkNotNullParameter(insets2, "$end");
        Intrinsics.checkNotNullParameter(interpolator2, "$alphaInterpolator");
        Intrinsics.checkNotNullParameter(valueAnimator2, "animation");
        if (!windowInsetsAnimationController.isReady()) {
            valueAnimator.cancel();
            return;
        }
        float animatedFraction = valueAnimator2.getAnimatedFraction();
        if (customWindowInsetsAnimationControlListener.mShow) {
            f = animatedFraction;
        } else {
            f = ((float) 1) - animatedFraction;
        }
        windowInsetsAnimationController.setInsetsAndAlpha(INSETS_EVALUATOR.evaluate(interpolator.getInterpolation(animatedFraction), insets, insets2), interpolator2.getInterpolation(f), animatedFraction);
    }

    @Override // android.view.WindowInsetsAnimationControlListener
    public void onCancelled(WindowInsetsAnimationController windowInsetsAnimationController) {
        Animator animator = this.mAnimator;
        if (animator != null) {
            Intrinsics.checkNotNull(animator);
            animator.cancel();
        }
    }

    @Override // android.view.WindowInsetsAnimationControlListener
    public void onFinished(WindowInsetsAnimationController windowInsetsAnimationController) {
        Intrinsics.checkNotNullParameter(windowInsetsAnimationController, "controller");
    }

    @Override // android.view.WindowInsetsAnimationControlListener
    public void onReady(WindowInsetsAnimationController windowInsetsAnimationController, int i) {
        Intrinsics.checkNotNullParameter(windowInsetsAnimationController, "controller");
        this.mAnimator = runTransition(windowInsetsAnimationController, this.mShow);
    }
}
