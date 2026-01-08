package com.oplus.aiunit.vision;

import android.animation.Animator;
import com.oplus.aiunit.vision.o6m;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbnailTransitionDrawable.kt */
/* loaded from: classes9.dex */
public final class y6m implements Animator.AnimatorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o6m f12433a;

    /* compiled from: ThumbnailTransitionDrawable.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[startAnimator] onAnimationCancel:";
        }
    }

    /* compiled from: ThumbnailTransitionDrawable.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[startAnimator] onAnimationEnd:";
        }
    }

    /* compiled from: ThumbnailTransitionDrawable.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[startAnimator] onAnimationStart:";
        }
    }

    public y6m(o6m o6m) {
        this.f12433a = o6m;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        kg8.i("ThumbnailTransitionDrawable", a.INSTANCE, 2);
        this.f12433a.j();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        kg8.i("ThumbnailTransitionDrawable", b.INSTANCE, 2);
        this.f12433a.j();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        kg8.i("ThumbnailTransitionDrawable", c.INSTANCE, 2);
        o6m o6m = this.f12433a;
        o6m.getClass();
        o6m.i(o6m.c.TRANSITION_RUNNING);
    }
}
