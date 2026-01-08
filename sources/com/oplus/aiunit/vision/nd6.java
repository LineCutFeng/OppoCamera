package com.oplus.aiunit.vision;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import java.util.ArrayList;

/* compiled from: EditorAnimationUtils.java */
/* loaded from: classes8.dex */
public final class nd6 {

    /* compiled from: EditorAnimationUtils.java */
    /* loaded from: classes8.dex */
    public interface a {
        void onAnimationEnd();
    }

    public static ObjectAnimator a(View view, boolean z, int i, Interpolator interpolator, int i2) {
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
        objectAnimator.setInterpolator(interpolator);
        objectAnimator.setStartDelay((long) i2);
        return objectAnimator;
    }

    public static ObjectAnimator b(View view, int i, int i2, int i3, PathInterpolator pathInterpolator) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "translationX", (float) i, (float) i2);
        ofFloat.setDuration((long) i3);
        ofFloat.setInterpolator(pathInterpolator);
        return ofFloat;
    }

    public static void c(ObjectAnimator objectAnimator) {
        if (objectAnimator != null) {
            if (objectAnimator.isRunning()) {
                objectAnimator.cancel();
            }
            objectAnimator.removeAllUpdateListeners();
            objectAnimator.removeAllListeners();
        }
    }

    public static ObjectAnimator d(View view, boolean z, int i, int i2, PathInterpolator pathInterpolator, a aVar) {
        ObjectAnimator a2 = a(view, z, i2, pathInterpolator, 0);
        if (a2 != null) {
            a2.addListener(new hd6(aVar));
            a2.setStartDelay((long) i);
            a2.start();
        }
        return a2;
    }

    public static void e(View view, boolean z, int i, a aVar) {
        d(view, z, 0, i, null, aVar);
    }

    public static AnimatorSet f(ArrayList arrayList, mok mok) {
        if (arrayList == null || arrayList.size() <= 0) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.addListener(new md6(mok));
        animatorSet.start();
        return animatorSet;
    }
}
