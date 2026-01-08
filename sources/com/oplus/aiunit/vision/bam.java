package com.oplus.aiunit.vision;

import android.animation.Animator;
import com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Animator.kt */
@SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$1\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 5 TimeLineHeaderCloudSyncTipsContainer.kt\ncom/oplus/gallery/timelinepage/header/TimeLineHeaderCloudSyncTipsContainer\n*L\n1#1,137:1\n99#2:138\n96#3:139\n98#4:140\n585#5,5:141\n*E\n"})
/* loaded from: classes10.dex */
public final class bam implements Animator.AnimatorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TimeLineHeaderCloudSyncTipsContainer f2284a;
    public final /* synthetic */ int b;

    public bam(TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer, int i) {
        this.f2284a = timeLineHeaderCloudSyncTipsContainer;
        this.b = i;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        kg8.c("TimeLineHeaderCloudSyncTipsContainer", 3, w9m.INSTANCE);
        TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer = this.f2284a;
        timeLineHeaderCloudSyncTipsContainer.setVisibility(0);
        timeLineHeaderCloudSyncTipsContainer.setTipsViewGravity(true);
        TimeLineHeaderCloudSyncTipsContainer.d onSyncViewChangeListener = timeLineHeaderCloudSyncTipsContainer.getOnSyncViewChangeListener();
        if (onSyncViewChangeListener != null) {
            onSyncViewChangeListener.a(this.b);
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
