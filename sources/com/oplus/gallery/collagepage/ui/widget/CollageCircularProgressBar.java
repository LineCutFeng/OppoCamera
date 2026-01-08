package com.oplus.gallery.collagepage.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.oplus.gallery.collagepage.R$styleable;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CollageCircularProgressBar.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u00101\u001a\u000200\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u000102¢\u0006\u0004\b4\u00105R*\u0010\n\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR*\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0005\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\tR*\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000f8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R*\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000f8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R*\u0010\"\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u001b8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R*\u0010&\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@FX\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0005\u001a\u0004\b$\u0010\u0007\"\u0004\b%\u0010\tR0\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020(\u0018\u00010'8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00066"}, d2 = {"Lcom/oplus/gallery/collagepage/ui/widget/CollageCircularProgressBar;", "Landroid/view/View;", "", "value", "d", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "getProgress", "()F", "setProgress", "(F)V", "progress", "e", "getProgressBarWidth", "setProgressBarWidth", "progressBarWidth", "", "f", "I", "getProgressBarColor", "()I", "setProgressBarColor", "(I)V", "progressBarColor", "g", "getBackgroundProgressBarColor", "setBackgroundProgressBarColor", "backgroundProgressBarColor", "", "h", "Z", "getRoundBorder", "()Z", "setRoundBorder", "(Z)V", "roundBorder", "i", "getStartAngle", "setStartAngle", "startAngle", "Lkotlin/Function1;", "", "j", "Lkotlin/jvm/functions/Function1;", "getOnProgressChangeListener", "()Lkotlin/jvm/functions/Function1;", "setOnProgressChangeListener", "(Lkotlin/jvm/functions/Function1;)V", "onProgressChangeListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "collagepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class CollageCircularProgressBar extends View {
    public final Paint b;
    public final Paint c;
    public float d;
    public float e;
    public boolean h;
    public Function1<? super Float, Unit> j;

    /* renamed from: a  reason: collision with root package name */
    public final RectF f13855a = new RectF();
    public int f = -1;
    public int g = ViewCompat.MEASURED_STATE_MASK;
    public float i = 270.0f;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CollageCircularProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        this.b = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.STROKE);
        this.c = paint2;
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.CollageCircularProgressBar, 0, 0);
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
        setProgress(obtainStyledAttributes.getFloat(R$styleable.CollageCircularProgressBar_cpb_progress, this.d));
        setProgressBarWidth(obtainStyledAttributes.getDimension(R$styleable.CollageCircularProgressBar_cpb_progressbar_width, this.e));
        setProgressBarColor(obtainStyledAttributes.getInt(R$styleable.CollageCircularProgressBar_cpb_progressbar_color, this.f));
        setBackgroundProgressBarColor(obtainStyledAttributes.getInt(R$styleable.CollageCircularProgressBar_cpb_background_progressbar_color, this.g));
        setRoundBorder(obtainStyledAttributes.getBoolean(R$styleable.CollageCircularProgressBar_cpb_round_border, this.h));
        setStartAngle(obtainStyledAttributes.getFloat(R$styleable.CollageCircularProgressBar_cpb_start_angle, 270.0f));
        obtainStyledAttributes.recycle();
    }

    public final int getBackgroundProgressBarColor() {
        return this.g;
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit>, kotlin.jvm.functions.Function1<java.lang.Float, kotlin.Unit> */
    public final Function1<Float, Unit> getOnProgressChangeListener() {
        return this.j;
    }

    public final float getProgress() {
        return this.d;
    }

    public final int getProgressBarColor() {
        return this.f;
    }

    public final float getProgressBarWidth() {
        return this.e;
    }

    public final boolean getRoundBorder() {
        return this.h;
    }

    public final float getStartAngle() {
        return this.i;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        RectF rectF = this.f13855a;
        canvas.drawOval(rectF, this.b);
        canvas.drawArc(rectF, this.i, (((float) 360) * this.d) / 100.0f, false, this.c);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int min = Math.min(View.getDefaultSize(getSuggestedMinimumWidth(), i), View.getDefaultSize(getSuggestedMinimumHeight(), i2));
        setMeasuredDimension(min, min);
        float f = this.e / ((float) 2);
        float f2 = ((float) min) - f;
        this.f13855a.set(((float) getPaddingStart()) + f, ((float) getPaddingTop()) + f, f2 - ((float) getPaddingEnd()), f2 - ((float) getPaddingBottom()));
    }

    public final void setBackgroundProgressBarColor(int i) {
        this.g = i;
        this.b.setColor(i);
    }

    public final void setOnProgressChangeListener(Function1<? super Float, Unit> function1) {
        this.j = function1;
    }

    public final void setProgress(float f) {
        boolean z;
        if (f > 100.0f) {
            f = 100.0f;
        }
        if (this.d == f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            this.d = f;
            Function1<? super Float, Unit> function1 = this.j;
            if (function1 != null) {
                function1.invoke(Float.valueOf(f));
            }
            invalidate();
        }
    }

    public final void setProgressBarColor(int i) {
        this.f = i;
        this.c.setColor(i);
    }

    public final void setProgressBarWidth(float f) {
        this.e = f;
        this.c.setStrokeWidth(f);
        this.b.setStrokeWidth(this.e);
    }

    public final void setRoundBorder(boolean z) {
        Paint.Cap cap;
        this.h = z;
        if (z) {
            cap = Paint.Cap.ROUND;
        } else {
            cap = Paint.Cap.BUTT;
        }
        this.c.setStrokeCap(cap);
    }

    public final void setStartAngle(float f) {
        float f2 = (float) 360;
        this.i = (f + f2) % f2;
    }
}
