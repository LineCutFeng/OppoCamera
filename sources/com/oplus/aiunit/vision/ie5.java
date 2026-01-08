package com.oplus.aiunit.vision;

import android.animation.Animator;
import com.oplus.anim.EffectiveAnimationView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DetailInfoViewWrapper.kt */
/* loaded from: classes9.dex */
public final class ie5 implements Animator.AnimatorPauseListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ae5 f5459a;

    /* compiled from: DetailInfoViewWrapper.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ ae5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ae5 ae5) {
            super(0);
            this.this$0 = ae5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onAnimationPause currentFrame=");
            EffectiveAnimationView effectiveAnimationView = this.this$0.f1890a;
            sb.append(effectiveAnimationView != null ? Integer.valueOf(effectiveAnimationView.getFrame()) : null);
            return sb.toString();
        }
    }

    /* compiled from: DetailInfoViewWrapper.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ ae5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ae5 ae5) {
            super(0);
            this.this$0 = ae5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onAnimationResume currentFrame=");
            EffectiveAnimationView effectiveAnimationView = this.this$0.f1890a;
            sb.append(effectiveAnimationView != null ? Integer.valueOf(effectiveAnimationView.getFrame()) : null);
            return sb.toString();
        }
    }

    public ie5(ae5 ae5) {
        this.f5459a = ae5;
    }

    @Override // android.animation.Animator.AnimatorPauseListener
    public final void onAnimationPause(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        kg8.c("DetailInfoViewWrapper", 3, new a(this.f5459a));
    }

    @Override // android.animation.Animator.AnimatorPauseListener
    public final void onAnimationResume(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        kg8.c("DetailInfoViewWrapper", 3, new b(this.f5459a));
    }
}
