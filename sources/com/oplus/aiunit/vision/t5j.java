package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.gallery.foundation.ui.rotateclip2.RotateClipFrameView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RotateClipFrameView.kt */
/* loaded from: classes9.dex */
public final class t5j extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RotateClipFrameView f10220a;
    public final /* synthetic */ Function0<Unit> b;

    public t5j(RotateClipFrameView rotateClipFrameView, Function0<Unit> function0) {
        this.f10220a = rotateClipFrameView;
        this.b = function0;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        this.f10220a.A = null;
        this.b.invoke();
    }
}
