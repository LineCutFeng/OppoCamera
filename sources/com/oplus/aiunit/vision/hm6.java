package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.function.Consumer;

/* compiled from: EditorMosaicUIController.java */
/* loaded from: classes10.dex */
public final class hm6 extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Consumer f5136a;
    public final /* synthetic */ fm6 b;

    public hm6(fm6 fm6, am6 am6) {
        this.b = fm6;
        this.f5136a = am6;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        fm6 fm6 = this.b;
        fm6.F.setClickable(true);
        fm6.G.setClickable(true);
        Consumer consumer = this.f5136a;
        if (consumer != null) {
            consumer.accept(animator);
        }
    }
}
