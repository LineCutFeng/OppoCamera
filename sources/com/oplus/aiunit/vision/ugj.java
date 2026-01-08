package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoMenuGetVideoFrameActionRule.kt */
/* loaded from: classes8.dex */
public final class ugj extends Drawable implements Animatable {

    /* renamed from: a  reason: collision with root package name */
    public final float f10802a;
    public final Paint b;
    public final ValueAnimator c;

    public ugj(float f, float f2) {
        this.f10802a = f2;
        Paint paint = new Paint(1);
        paint.setColor(-1);
        paint.setStrokeWidth(0.0f);
        paint.setStyle(Paint.Style.STROKE);
        this.b = paint;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, f);
        ofFloat.setDuration(140L);
        ofFloat.setInterpolator(new sgj());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.tgj
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ugj ugj = ugj.this;
                Intrinsics.checkNotNullParameter(ugj, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                ugj.invalidateSelf();
            }
        });
        this.c = ofFloat;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Paint paint = this.b;
        ValueAnimator valueAnimator = this.c;
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        paint.setStrokeWidth(((Float) animatedValue).floatValue());
        if (valueAnimator.isRunning()) {
            float f = this.f10802a;
            canvas.drawRoundRect((float) getBounds().left, (float) getBounds().top, (float) getBounds().right, (float) getBounds().bottom, f, f, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.c.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.b.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        ValueAnimator valueAnimator = this.c;
        valueAnimator.cancel();
        valueAnimator.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.c.cancel();
    }
}
