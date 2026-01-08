package com.oplus.gallery.photo_page.ui.section.thumblinesection;

import android.animation.Animator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoRecyclerItemAnimator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoRecyclerItemAnimator.kt */
/* loaded from: classes9.dex */
public final class h extends PhotoRecyclerItemAnimator.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoRecyclerItemAnimator f14547a;
    public final /* synthetic */ RecyclerView.ViewHolder b;
    public final /* synthetic */ int c;
    public final /* synthetic */ View d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ViewPropertyAnimator f;

    public h(PhotoRecyclerItemAnimator photoRecyclerItemAnimator, RecyclerView.ViewHolder viewHolder, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator) {
        this.f14547a = photoRecyclerItemAnimator;
        this.b = viewHolder;
        this.c = i;
        this.d = view;
        this.e = i2;
        this.f = viewPropertyAnimator;
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoRecyclerItemAnimator.a, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        int i = this.c;
        View view = this.d;
        if (i != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.e != 0) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        this.f.setListener(null);
        PhotoRecyclerItemAnimator photoRecyclerItemAnimator = this.f14547a;
        RecyclerView.ViewHolder viewHolder = this.b;
        photoRecyclerItemAnimator.dispatchMoveFinished(viewHolder);
        photoRecyclerItemAnimator.i.remove(viewHolder);
        photoRecyclerItemAnimator.dispatchFinishedWhenDone();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        this.f14547a.dispatchMoveStarting(this.b);
    }
}
