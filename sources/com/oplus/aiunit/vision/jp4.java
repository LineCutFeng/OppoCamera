package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ConciseMaskTipsActivity.kt */
@SourceDebugExtension({"SMAP\nConciseMaskTipsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConciseMaskTipsActivity.kt\ncom/oplus/gallery/concisephotopage/ui/section/masktips/activity/ConciseMaskTipsActivity$startShowAppearanceAnimation$1$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,363:1\n262#2,2:364\n*S KotlinDebug\n*F\n+ 1 ConciseMaskTipsActivity.kt\ncom/oplus/gallery/concisephotopage/ui/section/masktips/activity/ConciseMaskTipsActivity$startShowAppearanceAnimation$1$1\n*L\n198#1:364,2\n*E\n"})
/* loaded from: classes8.dex */
public final class jp4 extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImageView f5986a;

    public jp4(ImageView imageView) {
        this.f5986a = imageView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        this.f5986a.setVisibility(8);
    }
}
