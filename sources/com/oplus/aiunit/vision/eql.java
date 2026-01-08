package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.widget.ImageView;
import com.coloros.gallery3d.app.tab.TabFragment;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Animator.kt */
@SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$1\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 5 TabFragment.kt\ncom/coloros/gallery3d/app/tab/TabFragment\n+ 6 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,137:1\n99#2:138\n96#3:139\n98#4:140\n1687#5,3:141\n1691#5:146\n262#6,2:144\n*S KotlinDebug\n*F\n+ 1 TabFragment.kt\ncom/coloros/gallery3d/app/tab/TabFragment\n*L\n1689#1:144,2\n*E\n"})
/* loaded from: classes5.dex */
public final class eql implements Animator.AnimatorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f3807a;
    public final /* synthetic */ TabFragment b;

    public eql(TabFragment tabFragment, boolean z) {
        this.f3807a = z;
        this.b = tabFragment;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        if (!this.f3807a) {
            int i = TabFragment.f1;
            TabFragment tabFragment = this.b;
            ImageView H3 = tabFragment.H3();
            if (H3 != null) {
                H3.setAlpha(0.0f);
            }
            ImageView H32 = tabFragment.H3();
            if (H32 != null) {
                H32.setVisibility(0);
            }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }
}
