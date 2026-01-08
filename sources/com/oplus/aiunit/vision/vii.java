package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.animation.Interpolator;
import androidx.annotation.UiThread;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RectAnimator.kt */
@SourceDebugExtension({"SMAP\nRectAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RectAnimator.kt\ncom/oplus/gallery/foundation/ui/animation/RectAnimator\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,180:1\n95#2,14:181\n*S KotlinDebug\n*F\n+ 1 RectAnimator.kt\ncom/oplus/gallery/foundation/ui/animation/RectAnimator\n*L\n107#1:181,14\n*E\n"})
/* loaded from: classes9.dex */
public final class vii implements p8b<Rect> {

    /* renamed from: a  reason: collision with root package name */
    public final Function2<Rect, Float, Unit> f11279a;
    public float b;
    public ValueAnimator d;
    public final Rect c = new Rect();
    public final jl2 e = new jl2(this, 1);

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function2<? super android.graphics.Rect, ? super java.lang.Float, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public vii(Function2<? super Rect, ? super Float, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "onRectProgressChanged");
        this.f11279a = function2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.p8b
    public final Rect a() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.p8b
    @UiThread
    public final void b(xx0<Rect> xx0, TypeEvaluator<Rect> typeEvaluator, Function1<? super Animator, Unit> function1, Function1<? super Animator, Unit> function12, Function1<? super Animator, Unit> function13, Function1<? super Animator, Unit> function14) {
        Float f;
        boolean z;
        Intrinsics.checkNotNullParameter(xx0, "transition");
        Intrinsics.checkNotNullParameter(typeEvaluator, "evaluator");
        Intrinsics.checkNotNullParameter(function1, "onStart");
        Intrinsics.checkNotNullParameter(function12, "onEnd");
        Intrinsics.checkNotNullParameter(function13, "onCancel");
        Intrinsics.checkNotNullParameter(function14, "onUpdate");
        StringBuilder sb = new StringBuilder("[animatePositions] duration: ");
        long j = xx0.f12306a;
        sb.append(j);
        sb.append(" startDelay: ");
        long j2 = xx0.b;
        sb.append(j2);
        sb.append(" animations: ");
        Rect[] rectArr = xx0.c;
        sb.append(rectArr);
        sb.append("interpolator: ");
        Interpolator interpolator = xx0.e;
        sb.append(interpolator);
        sb.append(" timeProgress map to transitionProgress is:(0.25 to ");
        if (interpolator != null) {
            f = Float.valueOf(interpolator.getInterpolation(0.25f));
        } else {
            f = null;
        }
        sb.append(f);
        sb.append(") ");
        kg8.e("RectAnimator", sb.toString(), null);
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
        }
        ValueAnimator valueAnimator2 = this.d;
        if (valueAnimator2 != null) {
            valueAnimator2.pause();
        }
        boolean z2 = true;
        if (rectArr != null) {
            if (rectArr.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                z2 = false;
            }
        }
        if (!z2) {
            Rect[] rectArr2 = rectArr;
            ValueAnimator ofObject = ValueAnimator.ofObject(typeEvaluator, Arrays.copyOf(rectArr2, rectArr2.length));
            ofObject.setDuration(j);
            ofObject.setStartDelay(j2);
            ofObject.setInterpolator(interpolator);
            ofObject.addUpdateListener(this.e);
            Intrinsics.checkNotNullExpressionValue(ofObject, "apply(...)");
            this.d = ofObject;
            ofObject.addListener(new a(function12, function13, function1));
            ofObject.addUpdateListener(new uii(function14, 0));
            ofObject.start();
        }
    }

    @Override // com.oplus.aiunit.vision.p8b
    @UiThread
    public final void c() {
        ValueAnimator valueAnimator = this.d;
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
            android.animation.ValueAnimator r0 = r2.d
            if (r0 == 0) goto L_0x000c
            boolean r0 = r0.isRunning()
            r1 = 1
            if (r0 != r1) goto L_0x000c
            goto L_0x000d
        L_0x000c:
            r1 = 0
        L_0x000d:
            if (r1 != 0) goto L_0x0018
            r2 = 0
            java.lang.String r0 = "RectAnimator"
            java.lang.String r1 = "animator is not running."
            com.oplus.aiunit.vision.kg8.e(r0, r1, r2)
            return
        L_0x0018:
            android.animation.ValueAnimator r0 = r2.d
            if (r0 == 0) goto L_0x001f
            r0.pause()
        L_0x001f:
            android.animation.ValueAnimator r2 = r2.d
            if (r2 == 0) goto L_0x0026
            r2.cancel()
        L_0x0026:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vii.d():void");
    }

    @Override // com.oplus.aiunit.vision.p8b
    public final long e() {
        return -1;
    }

    @Override // com.oplus.aiunit.vision.p8b
    public final void f() {
        ValueAnimator valueAnimator = this.d;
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
        public final /* synthetic */ Function1 f11280a;
        public final /* synthetic */ Function1 b;
        public final /* synthetic */ Function1 c;

        public a(Function1 function1, Function1 function12, Function1 function13) {
            this.f11280a = function1;
            this.b = function12;
            this.c = function13;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.b.invoke(animator);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            this.f11280a.invoke(animator);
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
