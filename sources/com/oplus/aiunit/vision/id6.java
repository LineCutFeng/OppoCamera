package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.animation.PathInterpolator;
import com.oplus.aiunit.vision.od6;

/* compiled from: EditorAnimationUtils.java */
/* loaded from: classes11.dex */
public final class id6 extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ od6.a f5452a;

    public id6(q2i q2i) {
        this.f5452a = q2i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        od6.a aVar = this.f5452a;
        if (aVar != null) {
            PathInterpolator pathInterpolator = te6.y;
            ((te6) ((q2i) aVar).b).getClass();
        }
    }
}
