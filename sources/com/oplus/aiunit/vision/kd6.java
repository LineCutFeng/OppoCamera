package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.aiunit.vision.ld6;

/* compiled from: EditorAnimationUtils.java */
/* loaded from: classes10.dex */
public final class kd6 extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ld6.b f6267a;

    public kd6(ld6.b bVar) {
        this.f6267a = bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ld6.b bVar = this.f6267a;
        if (bVar != null) {
            bVar.onAnimationEnd();
        }
    }
}
