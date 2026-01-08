package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.aiunit.vision.nd6;

/* compiled from: EditorAnimationUtils.java */
/* loaded from: classes8.dex */
public final class md6 extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ nd6.a f7138a;

    public md6(mok mok) {
        this.f7138a = mok;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        nd6.a aVar = this.f7138a;
        if (aVar != null) {
            aVar.onAnimationEnd();
        }
    }
}
