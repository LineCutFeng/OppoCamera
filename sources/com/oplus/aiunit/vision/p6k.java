package com.oplus.aiunit.vision;

import android.transition.Transition;
import android.transition.TransitionListenerAdapter;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShareContentTransition.kt */
/* loaded from: classes10.dex */
public final class p6k extends TransitionListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f8361a;

    public p6k(View view) {
        this.f8361a = view;
    }

    @Override // android.transition.TransitionListenerAdapter, android.transition.Transition.TransitionListener
    public final void onTransitionEnd(Transition transition) {
        Intrinsics.checkNotNullParameter(transition, "transition");
        View view = this.f8361a;
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        transition.removeListener(this);
    }
}
