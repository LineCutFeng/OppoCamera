package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.standard_lib.baselist.view.BaseListItemAnimator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseListItemAnimator.kt */
/* loaded from: classes10.dex */
public final class nr1 extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BaseListItemAnimator f7730a;
    public final /* synthetic */ RecyclerView.ViewHolder b;
    public final /* synthetic */ ViewPropertyAnimator c;
    public final /* synthetic */ View d;

    public nr1(View view, ViewPropertyAnimator viewPropertyAnimator, RecyclerView.ViewHolder viewHolder, BaseListItemAnimator baseListItemAnimator) {
        this.f7730a = baseListItemAnimator;
        this.b = viewHolder;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        this.c.setListener(null);
        View view = this.d;
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        BaseListItemAnimator baseListItemAnimator = this.f7730a;
        RecyclerView.ViewHolder viewHolder = this.b;
        baseListItemAnimator.dispatchRemoveFinished(viewHolder);
        baseListItemAnimator.g.remove(viewHolder);
        BaseListItemAnimator.a(baseListItemAnimator);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        this.f7730a.dispatchRemoveStarting(this.b);
    }
}
