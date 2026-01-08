package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: LnSEffectImpl.kt */
/* loaded from: classes9.dex */
public final class wqb extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ rqb f11813a;

    /* compiled from: LnSEffectImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ rqb this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(rqb rqb) {
            super(0);
            this.this$0 = rqb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onLongPress] fadeoutAnimator is end, gestureState=" + this.this$0.q;
        }
    }

    public wqb(rqb rqb) {
        this.f11813a = rqb;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        rqb rqb = this.f11813a;
        kg8.i("LnSEffectImpl_Domestic", new a(rqb), 2);
        rqb.b();
        fqb fqb = rqb.q;
        if (fqb == fqb.HAND_UP || fqb == fqb.DRAG_CANCEL) {
            rqb.j();
        } else {
            rqb.k(rqb, 130, null, 2);
        }
    }
}
