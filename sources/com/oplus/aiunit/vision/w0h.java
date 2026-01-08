package com.oplus.aiunit.vision;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.gallery.photo_page.R$id;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoTipsOverlay.kt */
/* loaded from: classes9.dex */
public final class w0h implements kxg {
    public static final COUIEaseInterpolator d = new COUIEaseInterpolator();
    public static final COUIEaseInterpolator e = new COUIEaseInterpolator();
    public static final COUIEaseInterpolator f = new COUIEaseInterpolator();
    public static final COUIEaseInterpolator g = new COUIEaseInterpolator();

    /* renamed from: a  reason: collision with root package name */
    public final View f11514a;
    public final EffectiveAnimationView b;
    public AnimatorSet c;

    public w0h(View view) {
        Intrinsics.checkNotNullParameter(view, "containerView");
        this.f11514a = view;
        View findViewById = view.findViewById(R$id.av_overlay_loading);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.b = (EffectiveAnimationView) findViewById;
    }

    public final void a() {
        EffectiveAnimationView effectiveAnimationView = this.b;
        if (COUIDarkModeUtil.isNightMode(effectiveAnimationView.getContext())) {
            effectiveAnimationView.setAnimation("anim_view_loading_night.json");
        } else {
            effectiveAnimationView.setAnimation("anim_view_loading.json");
        }
        effectiveAnimationView.playAnimation();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(effectiveAnimationView, View.ALPHA, 0.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(effectiveAnimationView, View.SCALE_X, 0.93f, 1.0f);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(effectiveAnimationView, View.SCALE_Y, 0.93f, 1.0f);
        ofFloat.setInterpolator(d);
        ofFloat2.setInterpolator(e);
        ofFloat3.setInterpolator(f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.c = animatorSet;
        animatorSet.play(ofFloat).with(ofFloat2).with(ofFloat3);
        animatorSet.setDuration(300L);
        animatorSet.start();
    }

    @Override // com.oplus.aiunit.vision.kxg
    public final void c(ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View view = this.f11514a;
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            viewGroup2 = (ViewGroup) parent;
        } else {
            viewGroup2 = null;
        }
        if (viewGroup2 != null) {
            viewGroup2.removeView(view);
        }
        viewGroup.addView(view, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // com.oplus.aiunit.vision.kxg
    public final void d(ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View view = this.f11514a;
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            viewGroup2 = (ViewGroup) parent;
        } else {
            viewGroup2 = null;
        }
        if (viewGroup2 != null) {
            viewGroup2.removeView(view);
        }
    }

    @Override // com.oplus.aiunit.vision.kxg
    public final void e(Matrix matrix) {
        Intrinsics.checkNotNullParameter(matrix, "slotTransform");
    }

    @Override // com.oplus.aiunit.vision.kxg
    public final void b() {
    }
}
