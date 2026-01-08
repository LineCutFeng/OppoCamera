package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.gallery.photo_page.ui.section.liftandshift.EffectState;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: LnSEffectImpl.kt */
/* loaded from: classes9.dex */
public final class tqb extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ rqb f10471a;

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
            return "[onHandUp] onAnimationEnd gestureState=" + this.this$0.q + " effectState=" + this.this$0.p;
        }
    }

    public tqb(rqb rqb) {
        this.f10471a = rqb;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        rqb rqb = this.f10471a;
        kg8.i("LnSEffectImpl_Domestic", new a(rqb), 2);
        if (rqb.p == EffectState.SHOW && rqb.q != fqb.LONG_PRESS) {
            rqb.j();
        }
    }
}
