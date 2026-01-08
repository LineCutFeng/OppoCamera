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
public final class pze extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PersonPetAlbumSetListItemAnimator f8757a;
    public final /* synthetic */ RecyclerView.ViewHolder b;
    public final /* synthetic */ ViewPropertyAnimator c;
    public final /* synthetic */ View d;

    public pze(View view, ViewPropertyAnimator viewPropertyAnimator, RecyclerView.ViewHolder viewHolder, PersonPetAlbumSetListItemAnimator personPetAlbumSetListItemAnimator) {
        this.f8757a = personPetAlbumSetListItemAnimator;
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
        PersonPetAlbumSetListItemAnimator personPetAlbumSetListItemAnimator = this.f8757a;
        RecyclerView.ViewHolder viewHolder = this.b;
        personPetAlbumSetListItemAnimator.dispatchRemoveFinished(viewHolder);
        personPetAlbumSetListItemAnimator.g.remove(viewHolder);
        PersonPetAlbumSetListItemAnimator.a(personPetAlbumSetListItemAnimator);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        this.f8757a.dispatchRemoveStarting(this.b);
    }
}
