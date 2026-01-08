package com.oplus.gallery.business_lib.timeline.diff;

import android.animation.Animator;
import android.animation.ValueAnimator;
import com.oplus.aiunit.vision.ghh;
import com.oplus.aiunit.vision.isj;
import com.oplus.aiunit.vision.n07;
import com.oplus.aiunit.vision.r3c;
import com.oplus.aiunit.vision.s3c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SelectionAlphaAnimator.kt */
@SourceDebugExtension({"SMAP\nSelectionAlphaAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionAlphaAnimator.kt\ncom/oplus/gallery/business_lib/timeline/diff/SelectionAlphaAnimator\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,86:1\n43#2:87\n95#2,14:88\n32#2:102\n95#2,14:103\n54#2:117\n95#2,14:118\n*S KotlinDebug\n*F\n+ 1 SelectionAlphaAnimator.kt\ncom/oplus/gallery/business_lib/timeline/diff/SelectionAlphaAnimator\n*L\n64#1:87\n64#1:88,14\n67#1:102\n67#1:103,14\n70#1:117\n70#1:118,14\n*E\n"})
/* loaded from: classes8.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final Function0<Unit> f13634a;
    public ValueAnimator b;
    public a c;

    /* compiled from: SelectionAlphaAnimator.kt */
    /* loaded from: classes8.dex */
    public interface a {
        void a();

        void b(float f);

        void onCancel();

        void onStart();
    }

    public f(n07 n07) {
        Intrinsics.checkNotNullParameter(n07, "requestInvalidate");
        this.f13634a = n07;
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2 = this.b;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        if (z) {
            valueAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimator.setDuration(288L);
            valueAnimator.setInterpolator(new r3c(s3c.b));
            Intrinsics.checkNotNullExpressionValue(valueAnimator, "apply(...)");
        } else {
            valueAnimator = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimator.setDuration(210L);
            valueAnimator.setInterpolator(new ghh(s3c.f9748a));
            Intrinsics.checkNotNullExpressionValue(valueAnimator, "apply(...)");
        }
        valueAnimator.setDuration(300L);
        valueAnimator.addUpdateListener(new isj(this, 0));
        valueAnimator.addListener(new d(this));
        valueAnimator.addListener(new c(this));
        valueAnimator.addListener(new b(this));
        valueAnimator.start();
        this.b = valueAnimator;
    }

    /* compiled from: Animator.kt */
    @SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$1\n+ 4 SelectionAlphaAnimator.kt\ncom/oplus/gallery/business_lib/timeline/diff/SelectionAlphaAnimator\n+ 5 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$2\n*L\n1#1,137:1\n99#2:138\n96#3:139\n71#4,2:140\n97#5:142\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f f13635a;

        public b(f fVar) {
            this.f13635a = fVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            a aVar = this.f13635a.c;
            if (aVar != null) {
                aVar.onCancel();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    /* compiled from: Animator.kt */
    @SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 SelectionAlphaAnimator.kt\ncom/oplus/gallery/business_lib/timeline/diff/SelectionAlphaAnimator\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 5 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$2\n*L\n1#1,137:1\n99#2:138\n68#3,2:139\n98#4:141\n97#5:142\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class c implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f f13636a;

        public c(f fVar) {
            this.f13636a = fVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            a aVar = this.f13636a.c;
            if (aVar != null) {
                aVar.a();
            }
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

    /* compiled from: Animator.kt */
    @SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$1\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 5 SelectionAlphaAnimator.kt\ncom/oplus/gallery/business_lib/timeline/diff/SelectionAlphaAnimator\n*L\n1#1,137:1\n99#2:138\n96#3:139\n98#4:140\n65#5,2:141\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class d implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f f13637a;

        public d(f fVar) {
            this.f13637a = fVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            a aVar = this.f13637a.c;
            if (aVar != null) {
                aVar.onStart();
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
}
