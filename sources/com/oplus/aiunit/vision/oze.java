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
public final class oze extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PersonPetAlbumSetListItemAnimator f8284a;
    public final /* synthetic */ RecyclerView.ViewHolder b;
    public final /* synthetic */ int c;
    public final /* synthetic */ View d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ViewPropertyAnimator f;

    public oze(PersonPetAlbumSetListItemAnimator personPetAlbumSetListItemAnimator, RecyclerView.ViewHolder viewHolder, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator) {
        this.f8284a = personPetAlbumSetListItemAnimator;
        this.b = viewHolder;
        this.c = i;
        this.d = view;
        this.e = i2;
        this.f = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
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

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        this.f.setListener(null);
        PersonPetAlbumSetListItemAnimator personPetAlbumSetListItemAnimator = this.f8284a;
        RecyclerView.ViewHolder viewHolder = this.b;
        personPetAlbumSetListItemAnimator.dispatchMoveFinished(viewHolder);
        personPetAlbumSetListItemAnimator.f.remove(viewHolder);
        PersonPetAlbumSetListItemAnimator.a(personPetAlbumSetListItemAnimator);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        this.f8284a.dispatchMoveStarting(this.b);
    }
}
