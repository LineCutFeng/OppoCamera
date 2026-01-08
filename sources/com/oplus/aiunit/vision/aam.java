package com.oplus.aiunit.vision;

import android.animation.Animator;
import com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Animator.kt */
@SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 TimeLineHeaderCloudSyncTipsContainer.kt\ncom/oplus/gallery/timelinepage/header/TimeLineHeaderCloudSyncTipsContainer\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 5 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$2\n*L\n1#1,137:1\n99#2:138\n591#3,5:139\n98#4:144\n97#5:145\n*E\n"})
/* loaded from: classes10.dex */
public final class aam implements Animator.AnimatorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TimeLineHeaderCloudSyncTipsContainer f1843a;

    public aam(TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer) {
        this.f1843a = timeLineHeaderCloudSyncTipsContainer;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        kg8.c("TimeLineHeaderCloudSyncTipsContainer", 3, x9m.INSTANCE);
        TimeLineHeaderCloudSyncTipsContainer.c cVar = TimeLineHeaderCloudSyncTipsContainer.x;
        TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer = this.f1843a;
        timeLineHeaderCloudSyncTipsContainer.r();
        timeLineHeaderCloudSyncTipsContainer.setTipsViewGravity(false);
        TimeLineHeaderCloudSyncTipsContainer.d onSyncViewChangeListener = timeLineHeaderCloudSyncTipsContainer.getOnSyncViewChangeListener();
        if (onSyncViewChangeListener != null) {
            onSyncViewChangeListener.b();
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
