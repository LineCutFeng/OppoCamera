package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.albumsetpage.personpet.view.PersonPetAlbumSetListItemAnimator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PersonPetAlbumSetListItemAnimator.kt */
/* loaded from: classes8.dex */
public final class nze extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PersonPetAlbumSetListItemAnimator f7847a;
    public final /* synthetic */ RecyclerView.ViewHolder b;
    public final /* synthetic */ View c;
    public final /* synthetic */ ViewPropertyAnimator d;

    public nze(View view, ViewPropertyAnimator viewPropertyAnimator, RecyclerView.ViewHolder viewHolder, PersonPetAlbumSetListItemAnimator personPetAlbumSetListItemAnimator) {
        this.f7847a = personPetAlbumSetListItemAnimator;
        this.b = viewHolder;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        View view = this.c;
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        this.d.setListener(null);
        PersonPetAlbumSetListItemAnimator personPetAlbumSetListItemAnimator = this.f7847a;
        RecyclerView.ViewHolder viewHolder = this.b;
        personPetAlbumSetListItemAnimator.dispatchAddFinished(viewHolder);
        personPetAlbumSetListItemAnimator.e.remove(viewHolder);
        PersonPetAlbumSetListItemAnimator.a(personPetAlbumSetListItemAnimator);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        this.f7847a.dispatchAddStarting(this.b);
    }
}
