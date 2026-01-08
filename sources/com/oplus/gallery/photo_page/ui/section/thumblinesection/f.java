package com.oplus.gallery.photo_page.ui.section.thumblinesection;

import android.animation.Animator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoRecyclerItemAnimator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoRecyclerItemAnimator.kt */
@SourceDebugExtension({"SMAP\nPhotoRecyclerItemAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoRecyclerItemAnimator.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/PhotoRecyclerItemAnimator$animateChangeImpl$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,718:1\n1#2:719\n*E\n"})
/* loaded from: classes9.dex */
public final class f extends PhotoRecyclerItemAnimator.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoRecyclerItemAnimator f14545a;
    public final /* synthetic */ PhotoRecyclerItemAnimator.b b;
    public final /* synthetic */ ViewPropertyAnimator c;
    public final /* synthetic */ View d;

    public f(PhotoRecyclerItemAnimator photoRecyclerItemAnimator, PhotoRecyclerItemAnimator.b bVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f14545a = photoRecyclerItemAnimator;
        this.b = bVar;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        this.c.setListener(null);
        View view = this.d;
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        PhotoRecyclerItemAnimator.b bVar = this.b;
        RecyclerView.ViewHolder viewHolder = bVar.f14487a;
        PhotoRecyclerItemAnimator photoRecyclerItemAnimator = this.f14545a;
        photoRecyclerItemAnimator.dispatchChangeFinished(viewHolder, true);
        RecyclerView.ViewHolder viewHolder2 = bVar.f14487a;
        if (viewHolder2 != null) {
            photoRecyclerItemAnimator.k.remove(viewHolder2);
        }
        photoRecyclerItemAnimator.dispatchFinishedWhenDone();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        this.f14545a.dispatchChangeStarting(this.b.f14487a, true);
    }
}
