package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: SimpleEditTextDialog.java */
/* loaded from: classes10.dex */
public final class gqk extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ hqk f4707a;

    public gqk(hqk hqk) {
        this.f4707a = hqk;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f4707a.c.dismiss();
    }
}
