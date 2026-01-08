package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.oplus.gallery.sharedalbumpage.ui.widget.SharedAlbumTimelineTopTipView;
import com.oplus.gallery.standard_lib.ui.prompt.SingleActionTopTipView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedAlbumTimelineTopTipView.kt */
/* loaded from: classes10.dex */
public final class wgk extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SharedAlbumTimelineTopTipView f11687a;
    public final /* synthetic */ View b;

    public wgk(SharedAlbumTimelineTopTipView sharedAlbumTimelineTopTipView, SingleActionTopTipView singleActionTopTipView) {
        this.f11687a = sharedAlbumTimelineTopTipView;
        this.b = singleActionTopTipView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        View view = this.b;
        SharedAlbumTimelineTopTipView sharedAlbumTimelineTopTipView = this.f11687a;
        sharedAlbumTimelineTopTipView.addView(view);
        sharedAlbumTimelineTopTipView.setVisibility(0);
    }
}
