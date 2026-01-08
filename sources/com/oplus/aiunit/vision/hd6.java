package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.aiunit.vision.nd6;

/* compiled from: EditorAnimationUtils.java */
/* loaded from: classes8.dex */
public final class hd6 extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ nd6.a f5025a;

    public hd6(nd6.a aVar) {
        this.f5025a = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        nd6.a aVar = this.f5025a;
        if (aVar != null) {
            aVar.onAnimationEnd();
        }
    }
}
