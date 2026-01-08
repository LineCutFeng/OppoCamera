package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import androidx.core.animation.AnimatorKt;
import com.oplus.aiunit.vision.hnk;
import com.oplus.dmp.sdk.common.log.Logger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SimpleAnimaScene.kt */
/* loaded from: classes8.dex */
public final class ink extends Lambda implements Function1<Animator, Unit> {
    final /* synthetic */ Function1<hnk, Unit> $onCompleted;
    final /* synthetic */ hnk this$0;

    /* compiled from: SimpleAnimaScene.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<Animator, Unit> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        public final void invoke(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "it");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Animator animator) {
            invoke(animator);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SimpleAnimaScene.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<Animator, Unit> {
        final /* synthetic */ Function1<hnk, Unit> $onCompleted;
        final /* synthetic */ hnk this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.hnk, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(hnk hnk, Function1<? super hnk, Unit> function1) {
            super(1);
            this.this$0 = hnk;
            this.$onCompleted = function1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Animator animator) {
            invoke(animator);
            return Unit.INSTANCE;
        }

        public final void invoke(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "it");
            if (!this.this$0.g) {
                this.this$0.g = true;
                hnk hnk = this.this$0;
                Logger.d(hnk.h, lda.b("onAnimaInterrupt:", hnk.c), new Object[0]);
                this.$onCompleted.invoke(this.this$0);
            }
        }
    }

    /* compiled from: SimpleAnimaScene.kt */
    /* loaded from: classes8.dex */
    public static final class c extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ hnk f5567a;
        public final /* synthetic */ Function1<hnk, Unit> b;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.hnk, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        public c(hnk hnk, Function1<? super hnk, Unit> function1) {
            this.f5567a = hnk;
            this.b = function1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            this.f5567a.c();
            if (!this.f5567a.g) {
                this.f5567a.g = true;
                this.b.invoke(this.f5567a);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            this.f5567a.c();
            if (!this.f5567a.g) {
                this.f5567a.g = true;
                this.b.invoke(this.f5567a);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            StringBuilder sb = new StringBuilder("onAnimaStart:");
            hnk hnk = this.f5567a;
            sb.append(hnk.c);
            Logger.d(hnk.h, sb.toString(), new Object[0]);
            hnk.a aVar = hnk.d;
            if (aVar != null) {
                aVar.a();
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.hnk, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ink(hnk hnk, Function1<? super hnk, Unit> function1) {
        super(1);
        this.this$0 = hnk;
        this.$onCompleted = function1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Animator animator) {
        invoke(animator);
        return Unit.INSTANCE;
    }

    public final void invoke(Animator animator) {
        if (animator != null && !this.this$0.f) {
            AnimatorSet animatorSet = new AnimatorSet();
            hnk hnk = this.this$0;
            Function1<hnk, Unit> function1 = this.$onCompleted;
            hnk.e = animatorSet;
            animatorSet.play(animator);
            AnimatorKt.addPauseListener(animatorSet, a.INSTANCE, new b(hnk, function1));
            animatorSet.addListener(new c(hnk, function1));
            animatorSet.start();
        } else if (!this.this$0.g) {
            this.this$0.g = true;
            this.$onCompleted.invoke(this.this$0);
        }
    }
}
