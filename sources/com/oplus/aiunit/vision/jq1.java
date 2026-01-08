package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.foundation.ui.animation.BaseItemAnimator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseItemAnimator.kt */
/* loaded from: classes9.dex */
public final class jq1 extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BaseItemAnimator f5995a;
    public final /* synthetic */ RecyclerView.ViewHolder b;
    public final /* synthetic */ View c;

    public jq1(BaseItemAnimator baseItemAnimator, RecyclerView.ViewHolder viewHolder, View view) {
        this.f5995a = baseItemAnimator;
        this.b = viewHolder;
        this.c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        zzb.c(this.c);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        zzb.c(this.c);
        BaseItemAnimator baseItemAnimator = this.f5995a;
        RecyclerView.ViewHolder viewHolder = this.b;
        baseItemAnimator.dispatchRemoveFinished(viewHolder);
        baseItemAnimator.o.remove(viewHolder);
        baseItemAnimator.dispatchFinishedWhenDone();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        this.f5995a.dispatchRemoveStarting(this.b);
    }
}
