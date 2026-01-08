package com.oplus.aiunit.vision;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;

/* compiled from: EditorAnimationUtils.java */
/* loaded from: classes11.dex */
public final class od6 {

    /* compiled from: EditorAnimationUtils.java */
    /* loaded from: classes11.dex */
    public interface a {
    }

    public static ObjectAnimator a(View view, int i, boolean z) {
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
        return objectAnimator;
    }

    public static void b(ArrayList arrayList, int i, q2i q2i) {
        if (!arrayList.isEmpty()) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList);
            animatorSet.addListener(new id6(q2i));
            animatorSet.setDuration((long) i);
            animatorSet.setStartDelay((long) 0);
            animatorSet.start();
        }
    }
}
