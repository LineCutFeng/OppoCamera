package com.oplus.gallery.photoeditor.editingvvm.aicomposition.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import com.airbnb.lottie.LottieAnimationView;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CommonRuleLottieView.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aicomposition/ui/CommonRuleLottieView;", "Lcom/airbnb/lottie/LottieAnimationView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class CommonRuleLottieView extends LottieAnimationView {
    public static final /* synthetic */ int B = 0;
    public final ObjectAnimator A;
    public final RectF u;
    public float v;
    public float w;
    public final AnimatorSet x;
    public final ObjectAnimator y;
    public final ObjectAnimator z;

    /* compiled from: CommonRuleLottieView.kt */
    /* loaded from: classes10.dex */
    public static final class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ CommonRuleLottieView f14732a;

        public a(CommonRuleLottieView commonRuleLottieView) {
            this.f14732a = commonRuleLottieView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            this.f14732a.cancelAnimation();
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CommonRuleLottieView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void d() {
        AnimatorSet animatorSet = this.x;
        if (animatorSet.isRunning()) {
            animatorSet.cancel();
        }
        setVisibility(8);
        cancelAnimation();
    }

    public final void e() {
        if (isAnimating()) {
            cancelAnimation();
        }
        setVisibility(0);
        playAnimation();
        AnimatorSet animatorSet = this.x;
        if (animatorSet.isRunning()) {
            animatorSet.cancel();
        }
        ObjectAnimator objectAnimator = this.y;
        objectAnimator.setDuration(500L);
        ObjectAnimator objectAnimator2 = this.A;
        objectAnimator2.setDuration(1000L);
        ObjectAnimator objectAnimator3 = this.z;
        objectAnimator3.setDuration(500L);
        animatorSet.playSequentially(objectAnimator, objectAnimator2, objectAnimator3);
        animatorSet.start();
    }

    public final void f(float f, float f2, RectF rectF) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(rectF, "rect");
        RectF rectF2 = this.u;
        boolean z3 = true;
        if (Intrinsics.areEqual(rectF2, rectF)) {
            if (this.v == f) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (this.w == f2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    z3 = false;
                }
            }
        }
        if (z3) {
            rectF2.set(rectF);
            this.v = f;
            this.w = f2;
            postInvalidate();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    @SuppressLint({"DrawAllocation"})
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.save();
        RectF rectF = this.u;
        if (!rectF.isEmpty()) {
            Path path = new Path();
            float f = rectF.left;
            float f2 = this.w;
            RectF rectF2 = new RectF(f + f2, rectF.top + f2, rectF.right - f2, rectF.bottom - f2);
            float f3 = this.v;
            path.addRoundRect(rectF2, f3, f3, Path.Direction.CW);
            canvas.clipPath(path);
            super.onDraw(canvas);
            canvas.restore();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CommonRuleLottieView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.u = new RectF();
        this.x = new AnimatorSet();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "alpha", 0.0f, 1.0f);
        ofFloat.setInterpolator(new COUIEaseInterpolator());
        this.y = ofFloat;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.0f);
        ofFloat2.setInterpolator(new COUIEaseInterpolator());
        ofFloat2.addListener(new a(this));
        this.z = ofFloat2;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this, "alpha", 1.0f);
        ofFloat3.setInterpolator(new COUIEaseInterpolator());
        this.A = ofFloat3;
    }
}
