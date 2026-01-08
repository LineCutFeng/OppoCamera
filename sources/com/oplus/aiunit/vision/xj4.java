package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Color;
import androidx.annotation.UiThread;
import com.oplus.aiunit.vision.pj1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ColorAnimator.kt */
@UiThread
@SourceDebugExtension({"SMAP\nColorAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorAnimator.kt\ncom/oplus/gallery/foundation/ui/animation/ColorAnimator\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,193:1\n95#2,14:194\n*S KotlinDebug\n*F\n+ 1 ColorAnimator.kt\ncom/oplus/gallery/foundation/ui/animation/ColorAnimator\n*L\n145#1:194,14\n*E\n"})
/* loaded from: classes9.dex */
public final class xj4 implements p8b<Color> {

    /* renamed from: a  reason: collision with root package name */
    public final Function1<Color, Unit> f12143a;
    public float b;
    public Color c;
    public final jbb d = new jbb(this, 1);
    public ValueAnimator e;

    /* compiled from: ColorAnimator.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[cancelAnimate] animator is not running No need to cancel animation.";
        }
    }

    public xj4(pj1.b bVar) {
        Color valueOf = Color.valueOf(0);
        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
        Intrinsics.checkNotNullParameter(valueOf, "initColor");
        Intrinsics.checkNotNullParameter(bVar, "onColorChanged");
        this.f12143a = bVar;
        this.c = valueOf;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.p8b
    public final Color a() {
        return this.c;
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x008e A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x008f  */
    @Override // com.oplus.aiunit.vision.p8b
    @androidx.annotation.UiThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(com.oplus.aiunit.vision.xx0<android.graphics.Color> r10, android.animation.TypeEvaluator<android.graphics.Color> r11, kotlin.jvm.functions.Function1<? super android.animation.Animator, kotlin.Unit> r12, kotlin.jvm.functions.Function1<? super android.animation.Animator, kotlin.Unit> r13, kotlin.jvm.functions.Function1<? super android.animation.Animator, kotlin.Unit> r14, kotlin.jvm.functions.Function1<? super android.animation.Animator, kotlin.Unit> r15) {
        /*
            r9 = this;
            java.lang.String r0 = "transition"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "evaluator"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "onStart"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "onEnd"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "onCancel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.String r0 = "onUpdate"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[animateColors] duration: "
            r0.<init>(r1)
            long r1 = r10.f12306a
            r0.append(r1)
            java.lang.String r3 = " startDelay: "
            r0.append(r3)
            long r3 = r10.b
            r0.append(r3)
            java.lang.String r5 = " animations: "
            r0.append(r5)
            T[] r5 = r10.c
            r0.append(r5)
            java.lang.String r6 = " interpolator: "
            r0.append(r6)
            android.view.animation.Interpolator r10 = r10.e
            r0.append(r10)
            java.lang.String r6 = " timeProgress map to transitionProgress is:(0.25 to "
            r0.append(r6)
            r6 = 0
            if (r10 == 0) goto L_0x005c
            r7 = 1048576000(0x3e800000, float:0.25)
            float r7 = r10.getInterpolation(r7)
            java.lang.Float r7 = java.lang.Float.valueOf(r7)
            goto L_0x005d
        L_0x005c:
            r7 = r6
        L_0x005d:
            r0.append(r7)
            java.lang.String r7 = ") "
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            java.lang.String r7 = "ColorAnimator"
            com.oplus.aiunit.vision.kg8.e(r7, r0, r6)
            android.animation.ValueAnimator r0 = r9.e
            if (r0 == 0) goto L_0x0075
            r0.pause()
        L_0x0075:
            android.animation.ValueAnimator r0 = r9.e
            if (r0 == 0) goto L_0x007c
            r0.removeAllListeners()
        L_0x007c:
            r0 = 0
            r7 = 1
            if (r5 == 0) goto L_0x008b
            int r8 = r5.length
            if (r8 != 0) goto L_0x0085
            r8 = r7
            goto L_0x0086
        L_0x0085:
            r8 = r0
        L_0x0086:
            if (r8 == 0) goto L_0x0089
            goto L_0x008b
        L_0x0089:
            r8 = r0
            goto L_0x008c
        L_0x008b:
            r8 = r7
        L_0x008c:
            if (r8 == 0) goto L_0x008f
            return
        L_0x008f:
            android.graphics.Color[] r5 = (android.graphics.Color[]) r5
            int r8 = r5.length
            if (r8 != 0) goto L_0x0095
            r0 = r7
        L_0x0095:
            r0 = r0 ^ r7
            if (r0 == 0) goto L_0x00b0
            int r0 = r5.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r5, r0)
            android.animation.ValueAnimator r11 = android.animation.ValueAnimator.ofObject(r11, r0)
            r11.setDuration(r1)
            r11.setStartDelay(r3)
            r11.setInterpolator(r10)
            com.oplus.aiunit.vision.jbb r10 = r9.d
            r11.addUpdateListener(r10)
            goto L_0x00b1
        L_0x00b0:
            r11 = r6
        L_0x00b1:
            if (r11 == 0) goto L_0x00c8
            com.oplus.aiunit.vision.xj4$a r10 = new com.oplus.aiunit.vision.xj4$a
            r10.<init>(r13, r14, r12)
            r11.addListener(r10)
            com.oplus.aiunit.vision.so0 r10 = new com.oplus.aiunit.vision.so0
            r12 = 3
            r10.<init>(r15, r12)
            r11.addUpdateListener(r10)
            r11.start()
            r6 = r11
        L_0x00c8:
            r9.e = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xj4.b(com.oplus.aiunit.vision.xx0, android.animation.TypeEvaluator, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1):void");
    }

    @Override // com.oplus.aiunit.vision.p8b
    public final void c() {
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.end();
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
            android.animation.ValueAnimator r0 = r2.e
            if (r0 == 0) goto L_0x000c
            boolean r0 = r0.isRunning()
            r1 = 1
            if (r0 != r1) goto L_0x000c
            goto L_0x000d
        L_0x000c:
            r1 = 0
        L_0x000d:
            if (r1 != 0) goto L_0x0018
            com.oplus.aiunit.vision.xj4$b r2 = com.oplus.aiunit.vision.xj4.b.INSTANCE
            r0 = 2
            java.lang.String r1 = "ColorAnimator"
            com.oplus.aiunit.vision.kg8.i(r1, r2, r0)
            return
        L_0x0018:
            android.animation.ValueAnimator r0 = r2.e
            if (r0 == 0) goto L_0x001f
            r0.pause()
        L_0x001f:
            android.animation.ValueAnimator r2 = r2.e
            if (r2 == 0) goto L_0x0026
            r2.cancel()
        L_0x0026:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xj4.d():void");
    }

    @Override // com.oplus.aiunit.vision.p8b
    public final long e() {
        return -1;
    }

    @Override // com.oplus.aiunit.vision.p8b
    public final void f() {
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            valueAnimator.end();
        }
    }

    @Override // com.oplus.aiunit.vision.p8b
    public final float g() {
        return this.b;
    }

    /* compiled from: Animator.kt */
    @SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n*L\n1#1,137:1\n99#2:138\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f12144a;
        public final /* synthetic */ Function1 b;
        public final /* synthetic */ Function1 c;

        public a(Function1 function1, Function1 function12, Function1 function13) {
            this.f12144a = function1;
            this.b = function12;
            this.c = function13;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.b.invoke(animator);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            this.f12144a.invoke(animator);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            this.c.invoke(animator);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }
    }
}
