package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.Looper;
import android.view.animation.LinearInterpolator;
import com.airbnb.lottie.LottieAnimationView;
import com.oplus.tbl.exoplayer2.audio.SilenceSkippingAudioProcessor;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIBestTakeProgressBarManager.kt */
@SourceDebugExtension({"SMAP\nAIBestTakeProgressBarManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIBestTakeProgressBarManager.kt\ncom/oplus/gallery/photoeditor/widget/AIBestTakeProgressBarManager\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,288:1\n95#2,14:289\n95#2,14:303\n*S KotlinDebug\n*F\n+ 1 AIBestTakeProgressBarManager.kt\ncom/oplus/gallery/photoeditor/widget/AIBestTakeProgressBarManager\n*L\n94#1:289,14\n134#1:303,14\n*E\n"})
/* loaded from: classes10.dex */
public final class e4 {

    /* renamed from: a  reason: collision with root package name */
    public el7 f3531a;
    public LottieAnimationView b;
    public float d;
    public float e;
    public Function1<? super Boolean, Unit> g;
    public ValueAnimator h;
    public ValueAnimator i;
    public ValueAnimator j;
    public Function1<? super Boolean, Unit> k;
    public final Lazy c = LazyKt.lazy(a.INSTANCE);
    public String f = "";

    /* compiled from: AIBestTakeProgressBarManager.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Handler> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    }

    /* compiled from: AIBestTakeProgressBarManager.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isAnimationEnd;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z) {
            super(0);
            this.$isAnimationEnd = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onProgressFinished] isAnimationEnd =" + this.$isAnimationEnd;
        }
    }

    /* compiled from: AIBestTakeProgressBarManager.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ e4 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(e4 e4Var) {
            super(0);
            this.this$0 = e4Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return q15.a(new StringBuilder("resetAndHideProgress["), this.this$0.f, ']');
        }
    }

    /* compiled from: AIBestTakeProgressBarManager.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ e4 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(e4 e4Var) {
            super(1);
            this.this$0 = e4Var;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            if (z) {
                e4 e4Var = this.this$0;
                e4Var.k = null;
                e4Var.g();
            }
        }
    }

    /* compiled from: AIBestTakeProgressBarManager.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "startSecondAnimator: ";
        }
    }

    /* compiled from: AIBestTakeProgressBarManager.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ e4 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(e4 e4Var) {
            super(0);
            this.this$0 = e4Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("thirdAnimator onEnd [");
            sb.append(this.this$0.f);
            sb.append("]  [");
            return tue.b(sb, this.this$0.e, ']');
        }
    }

    /* compiled from: AIBestTakeProgressBarManager.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "startThirdAnimator: ";
        }
    }

    public final void a() {
        ValueAnimator valueAnimator = this.h;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
        }
        ValueAnimator valueAnimator2 = this.h;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator valueAnimator3 = this.i;
        if (valueAnimator3 != null) {
            valueAnimator3.removeAllListeners();
        }
        ValueAnimator valueAnimator4 = this.i;
        if (valueAnimator4 != null) {
            valueAnimator4.cancel();
        }
        ValueAnimator valueAnimator5 = this.j;
        if (valueAnimator5 != null) {
            valueAnimator5.removeAllListeners();
        }
        ValueAnimator valueAnimator6 = this.j;
        if (valueAnimator6 != null) {
            valueAnimator6.cancel();
        }
        this.k = null;
    }

    public final void b(ValueAnimator valueAnimator) {
        boolean z;
        Function1<? super Boolean, Unit> function1;
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        e(((Float) animatedValue).floatValue());
        el7 el7 = this.f3531a;
        boolean z2 = true;
        if (el7 == null || !el7.d) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            this.d = 0.0f;
            d();
            return;
        }
        if (el7 == null || !el7.c) {
            z2 = false;
        }
        if (z2 && (function1 = this.k) != null) {
            function1.invoke(Boolean.TRUE);
        }
    }

    public final void c(boolean z) {
        kg8.c("AIBestTakeProgressBarManager", 3, new b(z));
        this.d = 0.0f;
        Function1<? super Boolean, Unit> function1 = this.g;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z));
        }
        this.g = null;
    }

    public final void d() {
        kg8.c("AIBestTakeProgressBarManager", 3, new c(this));
        a();
        e(0.0f);
        this.f = "";
        el7 el7 = this.f3531a;
        if (el7 != null) {
            el7.b = false;
            el7.d = false;
        }
        this.f3531a = null;
        this.b = null;
    }

    public final void e(float f2) {
        this.e = f2;
        LottieAnimationView lottieAnimationView = this.b;
        if (lottieAnimationView != null) {
            lottieAnimationView.setProgress(f2);
        }
        if (f2 > 0.0f) {
            this.d = f2;
        }
    }

    public final void f() {
        a();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d, 0.9f);
        ofFloat.setDuration(SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US);
        ofFloat.setRepeatCount(0);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new sm2(this, 1));
        this.k = new d(this);
        this.i = ofFloat;
        ofFloat.start();
        kg8.c("AIBestTakeProgressBarManager", 3, e.INSTANCE);
    }

    public final void g() {
        a();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d, 1.0f);
        ofFloat.setDuration(1000L);
        ofFloat.setRepeatCount(0);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new tm2(this, 3));
        Intrinsics.checkNotNull(ofFloat);
        ofFloat.addListener(new h(this));
        this.j = ofFloat;
        ofFloat.start();
        kg8.c("AIBestTakeProgressBarManager", 3, g.INSTANCE);
    }

    /* compiled from: Animator.kt */
    @SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 AIBestTakeProgressBarManager.kt\ncom/oplus/gallery/photoeditor/widget/AIBestTakeProgressBarManager\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 5 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$2\n*L\n1#1,137:1\n99#2:138\n135#3,4:139\n98#4:143\n97#5:144\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class h implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ e4 f3532a;

        public h(e4 e4Var) {
            this.f3532a = e4Var;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            e4 e4Var = this.f3532a;
            kg8.c("AIBestTakeProgressBarManager", 3, new f(e4Var));
            e4Var.d();
            e4Var.c(true);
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
}
