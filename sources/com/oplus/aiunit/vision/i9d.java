package com.oplus.aiunit.vision;

import android.animation.Animator;
import com.oplus.gallery.albumsetpage.selection.albums.ui.SelectionAlbumSetFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Animator.kt */
@SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 MoveToAnimHelper.kt\ncom/oplus/gallery/albumsetpage/selection/albums/ui/MoveToAnimHelper\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 5 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$2\n*L\n1#1,137:1\n99#2:138\n79#3,5:139\n98#4:144\n97#5:145\n*E\n"})
/* loaded from: classes8.dex */
public final class i9d implements Animator.AnimatorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k9d f5401a;
    public final /* synthetic */ Function0 b;

    public i9d(k9d k9d, SelectionAlbumSetFragment.j jVar) {
        this.f5401a = k9d;
        this.b = jVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Function0 function0;
        StringBuilder sb = new StringBuilder("startAnimation:onAnimationEnd, isStartedScaleAnimation=");
        k9d k9d = this.f5401a;
        k3c.a(sb, k9d.c, "MoveToAnimHelper", null);
        if (!k9d.c && (function0 = this.b) != null) {
            function0.invoke();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
