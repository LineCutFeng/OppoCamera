package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.animation.PathInterpolator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AlphaTransitionDrawable.kt */
@SourceDebugExtension({"SMAP\nAlphaTransitionDrawable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlphaTransitionDrawable.kt\ncom/oplus/gallery/standard_lib/graphics/drawable/AlphaTransitionDrawable\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt\n+ 3 Canvas.kt\nandroidx/core/graphics/CanvasKt\n*L\n1#1,222:1\n54#2:223\n95#2,14:224\n121#3,8:238\n121#3,8:246\n*S KotlinDebug\n*F\n+ 1 AlphaTransitionDrawable.kt\ncom/oplus/gallery/standard_lib/graphics/drawable/AlphaTransitionDrawable\n*L\n76#1:223\n76#1:224,14\n145#1:238,8\n153#1:246,8\n*E\n"})
/* loaded from: classes10.dex */
public final class mq0 extends Drawable {
    public static final PathInterpolator k = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
    public Drawable c;
    public int d;
    public Drawable f;
    public int g;
    public Function0<Unit> h;
    public final ValueAnimator j;

    /* renamed from: a  reason: collision with root package name */
    public long f7278a = 500;
    public final Matrix b = new Matrix();
    public final Matrix e = new Matrix();
    public int i = 255;

    /* compiled from: AlphaTransitionDrawable.kt */
    /* loaded from: classes10.dex */
    public static final class b extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ mq0 f7280a;

        public b(mq0 mq0) {
            this.f7280a = mq0;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            kg8.e("CarouselComposeDrawable", "transitionTo. doOnEnd", null);
            mq0 mq0 = this.f7280a;
            mq0.i = 255;
            mq0.f = null;
            mq0.d();
            Function0<Unit> function0 = mq0.h;
            if (function0 != null) {
                function0.invoke();
            }
            mq0.h = null;
            mq0.invalidateSelf();
            mq0.j.removeListener(this);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            animator.setDuration(this.f7280a.f7278a);
        }
    }

    public mq0() {
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
        ofInt.setDuration(this.f7278a);
        ofInt.setInterpolator(k);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.lq0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                mq0 mq0 = mq0.this;
                Intrinsics.checkNotNullParameter(mq0, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                mq0.i = ((Integer) animatedValue).intValue();
                mq0.invalidateSelf();
            }
        });
        Intrinsics.checkNotNull(ofInt);
        ofInt.addListener(new a(this));
        this.j = ofInt;
    }

    public final void a(Drawable drawable, int i, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(drawable, "newDrawable");
        this.h = null;
        ValueAnimator valueAnimator = this.j;
        valueAnimator.cancel();
        if (Intrinsics.areEqual(drawable, this.c)) {
            kg8.K("CarouselComposeDrawable", "transitionTo. Transit to same drawable. skip.", null);
            if (function0 != null) {
                function0.invoke();
            }
        } else if (!Intrinsics.areEqual(drawable, this.c)) {
            this.f = this.c;
            d();
            this.g = this.d;
            d();
            this.c = drawable;
            d();
            this.d = i;
            c();
            valueAnimator.start();
            this.h = function0;
            valueAnimator.addListener(new b(this));
        }
    }

    public final void b(int i, Drawable drawable) {
        this.j.cancel();
        this.f = null;
        d();
        this.g = 0;
        d();
        this.i = 255;
        this.c = drawable;
        d();
        this.d = i;
        c();
        invalidateSelf();
    }

    public final void c() {
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.setBounds(new Rect(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight()));
            mce.b(this.b, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), getBounds().width(), getBounds().height(), this.d);
        }
    }

    public final void d() {
        Drawable drawable = this.f;
        if (drawable != null) {
            drawable.setBounds(new Rect(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight()));
            mce.b(this.e, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), getBounds().width(), getBounds().height(), this.g);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int save;
        Drawable drawable;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.j.isRunning() && (drawable = this.f) != null) {
            Matrix matrix = this.e;
            save = canvas.save();
            canvas.concat(matrix);
            try {
                drawable.draw(canvas);
            } finally {
            }
        }
        Drawable drawable2 = this.c;
        if (drawable2 != null) {
            drawable2.setAlpha(this.i);
        }
        Drawable drawable3 = this.c;
        if (drawable3 != null) {
            Matrix matrix2 = this.b;
            save = canvas.save();
            canvas.concat(matrix2);
            try {
                drawable3.draw(canvas);
            } finally {
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.c;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.c;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "bounds");
        super.onBoundsChange(rect);
        c();
        d();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.i = i;
    }

    /* compiled from: Animator.kt */
    @SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$1\n+ 4 AlphaTransitionDrawable.kt\ncom/oplus/gallery/standard_lib/graphics/drawable/AlphaTransitionDrawable\n+ 5 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$2\n*L\n1#1,137:1\n99#2:138\n96#3:139\n77#4,4:140\n97#5:144\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ mq0 f7279a;

        public a(mq0 mq0) {
            this.f7279a = mq0;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            mq0 mq0 = this.f7279a;
            mq0.i = 255;
            Drawable drawable = mq0.c;
            if (drawable != null) {
                drawable.setAlpha(255);
            }
            mq0.invalidateSelf();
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

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
