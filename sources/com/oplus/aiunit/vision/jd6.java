package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.aiunit.vision.ld6;

/* compiled from: EditorAnimationUtils.java */
/* loaded from: classes10.dex */
public final class jd6 extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ld6.b f5846a;

    public jd6(kp kpVar) {
        this.f5846a = kpVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ld6.b bVar = this.f5846a;
        if (bVar != null) {
            bVar.onAnimationEnd();
        }
    }
}
