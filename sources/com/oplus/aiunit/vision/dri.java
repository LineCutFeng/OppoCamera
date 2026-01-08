package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.Interpolator;
import com.oplus.view.OplusRenderNodeAnimator;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RenderAnimator.kt */
@SourceDebugExtension({"SMAP\nRenderAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderAnimator.kt\ncom/oplus/gallery/foundation/ui/animation/RenderAnimator\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,201:1\n95#2,14:202\n95#2,14:216\n*S KotlinDebug\n*F\n+ 1 RenderAnimator.kt\ncom/oplus/gallery/foundation/ui/animation/RenderAnimator\n*L\n90#1:202,14\n148#1:216,14\n*E\n"})
/* loaded from: classes9.dex */
public final class dri<T> implements p8b<T> {

    /* renamed from: a  reason: collision with root package name */
    public final View f3388a;
    public final String b;
    public final Function2<T, Float, Unit> c;
    public float d;
    public T e;
    public Animator f;

    /* compiled from: RenderAnimator.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Animator $animator;
        final /* synthetic */ Function1<Animator, Unit> $onEnd;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super android.animation.Animator, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function1<? super Animator, Unit> function1, Animator animator) {
            super(0);
            this.$onEnd = function1;
            this.$animator = animator;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.$onEnd.invoke(this.$animator);
        }
    }

    /* compiled from: RenderAnimator.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ Animator $animator;
        final /* synthetic */ Function1<Animator, Unit> $onStart;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super android.animation.Animator, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function1<? super Animator, Unit> function1, Animator animator) {
            super(0);
            this.$onStart = function1;
            this.$animator = animator;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.$onStart.invoke(this.$animator);
        }
    }

    /* compiled from: RenderAnimator.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ Animator $animator;
        final /* synthetic */ Function1<Animator, Unit> $onCancel;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super android.animation.Animator, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Function1<? super Animator, Unit> function1, Animator animator) {
            super(0);
            this.$onCancel = function1;
            this.$animator = animator;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.$onCancel.invoke(this.$animator);
        }
    }

    /* compiled from: RenderAnimator.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[assembleAnimator] OS Version not support RenderAnimator! Your animator will not run!";
        }
    }

    /* compiled from: RenderAnimator.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<Unit> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
        }
    }

    /* compiled from: RenderAnimator.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<Unit> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
        }
    }

    /* compiled from: RenderAnimator.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[cancelAnimate] animator is not running No need to cancel animation.";
        }
    }

    /* compiled from: RenderAnimator.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getCurrentAnimationFrameNumber] your animator not init yet! make sure call this method after animator#animate()";
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function2<? super T, ? super java.lang.Float, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public dri(View view, T t, String str, Function2<? super T, ? super Float, Unit> function2) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(str, "traceTag");
        Intrinsics.checkNotNullParameter(function2, "onValueChanged");
        this.f3388a = view;
        this.b = str;
        this.c = function2;
        this.e = t;
    }

    @Override // com.oplus.aiunit.vision.p8b
    public final T a() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.p8b
    public final void b(xx0<T> xx0, TypeEvaluator<T> typeEvaluator, Function1<? super Animator, Unit> function1, Function1<? super Animator, Unit> function12, Function1<? super Animator, Unit> function13, Function1<? super Animator, Unit> function14) {
        boolean z;
        Intrinsics.checkNotNullParameter(xx0, "transition");
        Intrinsics.checkNotNullParameter(typeEvaluator, "evaluator");
        Intrinsics.checkNotNullParameter(function1, "onStart");
        Intrinsics.checkNotNullParameter(function12, "onEnd");
        Intrinsics.checkNotNullParameter(function13, "onCancel");
        Intrinsics.checkNotNullParameter(function14, "onUpdate");
        Animator animator = this.f;
        if (animator != null) {
            animator.removeAllListeners();
            animator.cancel();
        }
        T[] tArr = xx0.c;
        if (tArr.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            Animator h2 = h(xx0.f12306a, xx0.b, tArr, typeEvaluator, xx0.e, function14);
            if (h2 != null) {
                h2.addListener(new d(function12, function13, function1));
                h2.start();
            } else {
                h2 = null;
            }
            this.f = h2;
        }
    }

    @Override // com.oplus.aiunit.vision.p8b
    public final void c() {
        Animator animator = this.f;
        if (animator != null) {
            animator.end();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0009, code lost:
        if (r0.isRunning() == true) goto L_0x000d;
     */
    @Override // com.oplus.aiunit.vision.p8b
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d() {
        /*
            r2 = this;
            android.animation.Animator r0 = r2.f
            if (r0 == 0) goto L_0x000c
            boolean r0 = r0.isRunning()
            r1 = 1
            if (r0 != r1) goto L_0x000c
            goto L_0x000d
        L_0x000c:
            r1 = 0
        L_0x000d:
            if (r1 != 0) goto L_0x0018
            r2 = 3
            com.oplus.aiunit.vision.dri$i r0 = com.oplus.aiunit.vision.dri.i.INSTANCE
            java.lang.String r1 = "RenderAnimator"
            com.oplus.aiunit.vision.kg8.c(r1, r2, r0)
            return
        L_0x0018:
            android.animation.Animator r2 = r2.f
            if (r2 == 0) goto L_0x001f
            r2.cancel()
        L_0x001f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.dri.d():void");
    }

    @Override // com.oplus.aiunit.vision.p8b
    public final long e() {
        Animator animator = this.f;
        if (animator != null) {
            return OplusRenderNodeAnimator.getFrameNumber(animator);
        }
        kg8.H("RenderAnimator", 3, j.INSTANCE);
        return -1;
    }

    @Override // com.oplus.aiunit.vision.p8b
    public final void f() {
        Animator animator = this.f;
        if (animator != null) {
            animator.removeAllListeners();
            animator.end();
        }
    }

    @Override // com.oplus.aiunit.vision.p8b
    public final float g() {
        return this.d;
    }

    public final Animator h(long j2, long j3, T[] tArr, TypeEvaluator<T> typeEvaluator, Interpolator interpolator, Function1<? super Animator, Unit> function1) {
        boolean z;
        if (!csd.b(34)) {
            kg8.s("RenderAnimator", 3, null, e.INSTANCE, 4);
            return null;
        }
        if (tArr.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        ValueAnimator ofObject = ValueAnimator.ofObject(typeEvaluator, Arrays.copyOf(tArr, tArr.length));
        ofObject.setDuration(j2);
        ofObject.setStartDelay(j3);
        ofObject.setInterpolator(interpolator);
        Intrinsics.checkNotNull(ofObject);
        ofObject.addListener(new f(this));
        ofObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(function1) { // from class: com.oplus.aiunit.vision.cri
            public final /* synthetic */ Function1 b;

            {
                this.b = r2;
            }

            /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.Object] */
            /* JADX WARNING: Unknown variable types count: 1 */
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final void onAnimationUpdate(android.animation.ValueAnimator r4) {
                /*
                    r3 = this;
                    java.lang.String r0 = "this$0"
                    com.oplus.aiunit.vision.dri r1 = com.oplus.aiunit.vision.dri.this
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                    java.lang.String r0 = "$onUpdate"
                    kotlin.jvm.functions.Function1 r3 = r3.b
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                    java.lang.String r0 = "it"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                    float r0 = r4.getAnimatedFraction()
                    java.lang.Object r2 = r4.getAnimatedValue()
                    r1.e = r2
                    r1.d = r0
                    kotlin.jvm.functions.Function2<T, java.lang.Float, kotlin.Unit> r1 = r1.c
                    java.lang.Float r0 = java.lang.Float.valueOf(r0)
                    r1.invoke(r2, r0)
                    r3.invoke(r4)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cri.onAnimationUpdate(android.animation.ValueAnimator):void");
            }
        });
        return OplusRenderNodeAnimator.createRenderValueAnimator(ofObject, this.f3388a);
    }

    /* compiled from: Animator.kt */
    @SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 RenderAnimator.kt\ncom/oplus/gallery/foundation/ui/animation/RenderAnimator\n*L\n1#1,137:1\n99#2:138\n153#3,5:139\n150#3,2:144\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class d implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f3389a;
        public final /* synthetic */ Function1 b;
        public final /* synthetic */ Function1 c;

        public d(Function1 function1, Function1 function12, Function1 function13) {
            this.f3389a = function1;
            this.b = function12;
            this.c = function13;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            fw4.d(new c(this.b, animator));
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            fw4.d(new a(this.f3389a, animator));
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            fw4.d(new b(this.c, animator));
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }
    }

    /* compiled from: Animator.kt */
    @SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 RenderAnimator.kt\ncom/oplus/gallery/foundation/ui/animation/RenderAnimator\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n*L\n1#1,137:1\n99#2:138\n92#3:139\n91#3:141\n98#4:140\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class f implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ dri f3390a;

        public f(dri dri) {
            this.f3390a = dri;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            qi8.b(vdo.a(new StringBuilder(), this.f3390a.b, ".end"), g.INSTANCE);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            qi8.b(vdo.a(new StringBuilder(), this.f3390a.b, ".start"), h.INSTANCE);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }
    }
}
