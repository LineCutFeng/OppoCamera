package com.oplus.aiunit.vision;

import android.animation.Animator;
import com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Animator.kt */
@SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$1\n+ 4 TimeLineHeaderCloudSyncTipsContainer.kt\ncom/oplus/gallery/timelinepage/header/TimeLineHeaderCloudSyncTipsContainer\n+ 5 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$2\n*L\n1#1,137:1\n99#2:138\n96#3:139\n597#4,5:140\n97#5:145\n*E\n"})
/* loaded from: classes10.dex */
public final class z9m implements Animator.AnimatorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TimeLineHeaderCloudSyncTipsContainer f12898a;

    public z9m(TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer) {
        this.f12898a = timeLineHeaderCloudSyncTipsContainer;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        kg8.c("TimeLineHeaderCloudSyncTipsContainer", 3, y9m.INSTANCE);
        TimeLineHeaderCloudSyncTipsContainer.c cVar = TimeLineHeaderCloudSyncTipsContainer.x;
        TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer = this.f12898a;
        timeLineHeaderCloudSyncTipsContainer.r();
        timeLineHeaderCloudSyncTipsContainer.setTipsViewGravity(false);
        TimeLineHeaderCloudSyncTipsContainer.d onSyncViewChangeListener = timeLineHeaderCloudSyncTipsContainer.getOnSyncViewChangeListener();
        if (onSyncViewChangeListener != null) {
            onSyncViewChangeListener.b();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
