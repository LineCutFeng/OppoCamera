package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.aiunit.vision.kil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SuperTextGuide.kt */
/* loaded from: classes5.dex */
public final class iil extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ kil.a f5514a;

    public iil(kil.a aVar) {
        this.f5514a = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        this.f5514a.getClass();
    }
}
