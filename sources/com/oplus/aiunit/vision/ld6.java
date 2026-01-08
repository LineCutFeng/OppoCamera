package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.ArrayList;
import java.util.List;

/* compiled from: EditorAnimationUtils.java */
/* loaded from: classes10.dex */
public final class ld6 {

    /* compiled from: EditorAnimationUtils.java */
    /* loaded from: classes10.dex */
    public class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ b f6715a;

        public a(b bVar) {
            this.f6715a = bVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            b bVar = this.f6715a;
            if (bVar != null) {
                bVar.onAnimationEnd();
            }
        }
    }

    /* compiled from: EditorAnimationUtils.java */
    /* loaded from: classes10.dex */
    public interface b {
        void onAnimationEnd();
    }

    public static ObjectAnimator a(View view, float f, int i, PathInterpolator pathInterpolator) {
        if (view == null) {
            return null;
        }
        view.setAlpha(f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", f, 1.0f);
        ofFloat.setDuration((long) i);
        ofFloat.setInterpolator(pathInterpolator);
        return ofFloat;
    }

    public static ObjectAnimator b(View view, boolean z, int i, PathInterpolator pathInterpolator, int i2) {
        ObjectAnimator objectAnimator;
        if (view == null) {
            return null;
        }
        if (z) {
            view.setAlpha(0.0f);
        }
        if (z) {
            objectAnimator = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        } else {
            objectAnimator = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        }
        objectAnimator.setDuration((long) i);
        objectAnimator.setInterpolator(pathInterpolator);
        objectAnimator.setStartDelay((long) i2);
        return objectAnimator;
    }

    public static ObjectAnimator c(View view, boolean z, int i, int i2, PathInterpolator pathInterpolator, b bVar) {
        ObjectAnimator b2 = b(view, z, i2, pathInterpolator, 0);
        if (b2 != null) {
            b2.addListener(new gd6(bVar));
            b2.setStartDelay((long) i);
            b2.start();
        }
        return b2;
    }

    public static void d(View view, boolean z, int i, b bVar) {
        c(view, z, 0, i, null, bVar);
    }

    public static AnimatorSet e(ArrayList<Animator> arrayList, b bVar) {
        if (arrayList.size() <= 0) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.addListener(new a(bVar));
        animatorSet.start();
        return animatorSet;
    }

    public static void f(List list, int i, int i2, b bVar) {
        if (list != null && list.size() > 0) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(list);
            animatorSet.addListener(new kd6(bVar));
            animatorSet.setDuration((long) i);
            animatorSet.setStartDelay((long) i2);
            animatorSet.start();
        }
    }
}
