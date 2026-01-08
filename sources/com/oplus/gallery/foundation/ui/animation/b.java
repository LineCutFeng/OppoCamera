package com.oplus.gallery.foundation.ui.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.foundation.ui.animation.BaseItemAnimator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseItemAnimator.kt */
/* loaded from: classes9.dex */
public final class b extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BaseItemAnimator f14000a;
    public final /* synthetic */ BaseItemAnimator.a b;
    public final /* synthetic */ ViewPropertyAnimator c;
    public final /* synthetic */ View d;

    public b(BaseItemAnimator baseItemAnimator, BaseItemAnimator.a aVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f14000a = baseItemAnimator;
        this.b = aVar;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        this.c.setListener(null);
        View view = this.d;
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        BaseItemAnimator.a aVar = this.b;
        RecyclerView.ViewHolder viewHolder = aVar.b;
        BaseItemAnimator baseItemAnimator = this.f14000a;
        baseItemAnimator.dispatchChangeFinished(viewHolder, false);
        baseItemAnimator.p.remove(aVar.b);
        baseItemAnimator.dispatchFinishedWhenDone();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        this.f14000a.dispatchChangeStarting(this.b.b, false);
    }
}
