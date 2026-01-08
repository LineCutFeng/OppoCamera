package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.aiunit.vision.kil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SuperTextGuide.kt */
/* loaded from: classes5.dex */
public final class jil extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ kil.a f5914a;

    public jil(kil.a aVar) {
        this.f5914a = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        this.f5914a.getClass();
    }
}
