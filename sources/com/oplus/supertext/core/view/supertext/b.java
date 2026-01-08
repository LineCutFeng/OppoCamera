package com.oplus.supertext.core.view.supertext;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.supertext.core.view.supertext.SuperTextView;
import com.oplus.supertext.core.view.supertext.a;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SuperTextRender.kt */
/* loaded from: classes5.dex */
public final class b extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f16025a;
    public final /* synthetic */ a.AbstractC1058a b;

    public b(a aVar, SuperTextView.e eVar, boolean z) {
        this.f16025a = aVar;
        this.b = eVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        this.f16025a.m = null;
        a.AbstractC1058a aVar = this.b;
        if (aVar != null) {
            aVar.a();
        }
    }
}
