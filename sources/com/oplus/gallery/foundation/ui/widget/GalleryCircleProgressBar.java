package com.oplus.gallery.foundation.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.oplus.aiunit.vision.tgc;
import com.oplus.gallery.foundation.ui.R$styleable;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import com.oplus.tbluniformeditor.plugins.pool.meta.profile.PluginConfig;
import com.support.progressbar.R$dimen;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: GalleryCircleProgressBar.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010!\u001a\u00020 \u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"\u0012\b\b\u0002\u0010$\u001a\u00020\u0002¢\u0006\u0004\b%\u0010&R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR*\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0016\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0014\u0010\u0006\"\u0004\b\u0015\u0010\bR*\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00028\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0004\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR*\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00028\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0004\u001a\u0004\b\u001d\u0010\u0006\"\u0004\b\u001e\u0010\b¨\u0006'"}, d2 = {"Lcom/oplus/gallery/foundation/ui/widget/GalleryCircleProgressBar;", "Landroid/view/View;", "", "d", "I", "getProgressBarCircleColor", "()I", "setProgressBarCircleColor", "(I)V", "progressBarCircleColor", "", "value", "e", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "getStrokeWidth", "()F", "setStrokeWidth", "(F)V", "strokeWidth", "g", "getProgressBarBgCircleColor", "setProgressBarBgCircleColor", "progressBarBgCircleColor", "progress", "i", "getProgress", "setProgress", PluginConfig.XML_ATTR_MAX, "j", "getProgressMax", "setProgressMax", "progressMax", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class GalleryCircleProgressBar extends View {

    /* renamed from: a  reason: collision with root package name */
    public final float f14032a;
    public int b;
    public final Paint c;
    public int d;
    public float e;
    public Paint f;
    public int g;
    public RectF h;
    public int i;
    public int j;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GalleryCircleProgressBar(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a() {
        int i = this.j;
        if (i > 0) {
            int i2 = (int) (((float) this.i) / (((float) i) / ((float) 360)));
            this.b = i2;
            if (360 - i2 < 2) {
                this.b = 360;
            }
        } else {
            this.b = 0;
        }
        invalidate();
    }

    public final int getProgress() {
        return this.i;
    }

    public final int getProgressBarBgCircleColor() {
        return this.g;
    }

    public final int getProgressBarCircleColor() {
        return this.d;
    }

    public final int getProgressMax() {
        return this.j;
    }

    public final float getStrokeWidth() {
        return this.e;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Paint paint = this.f;
        Paint paint2 = null;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgProgressPaint");
            paint = null;
        }
        float f = this.f14032a;
        paint.setStrokeWidth(f);
        float width = ((float) getWidth()) / 2.0f;
        float height = ((float) getHeight()) / 2.0f;
        float f2 = width - (f / 2.0f);
        Paint paint3 = this.f;
        if (paint3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgProgressPaint");
        } else {
            paint2 = paint3;
        }
        canvas.drawCircle(width, height, f2, paint2);
        canvas.save();
        canvas.rotate(-90.0f, ((float) getWidth()) / 2.0f, ((float) getHeight()) / 2.0f);
        canvas.drawArc(this.h, 0.0f, (float) this.b, false, this.c);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = (float) (i / 2);
        float f2 = f - (this.e / ((float) 2));
        float f3 = f - f2;
        float f4 = f + f2;
        this.h = new RectF(f3, f3, f4, f4);
    }

    public final void setProgress(int i) {
        this.i = ((Number) tgc.f(Integer.valueOf(i), 0, Integer.valueOf(this.j))).intValue();
        a();
    }

    public final void setProgressBarBgCircleColor(int i) {
        this.g = i;
    }

    public final void setProgressBarCircleColor(int i) {
        this.d = i;
    }

    public final void setProgressMax(int i) {
        int coerceAtLeast = RangesKt.coerceAtLeast(i, 0);
        this.j = coerceAtLeast;
        if (this.i > coerceAtLeast) {
            setProgress(coerceAtLeast);
        }
        a();
    }

    public final void setStrokeWidth(float f) {
        this.e = f;
        this.c.setStrokeWidth(f);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GalleryCircleProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ GalleryCircleProgressBar(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GalleryCircleProgressBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint(1);
        this.c = paint;
        this.h = new RectF();
        this.j = 100;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CircleProgressBar, i, 0);
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
        float dimension = getResources().getDimension(R$dimen.coui_loading_view_default_length);
        this.d = obtainStyledAttributes.getColor(R$styleable.CircleProgressBar_circleColor, 0);
        this.g = obtainStyledAttributes.getColor(R$styleable.CircleProgressBar_circleBgColor, 0);
        setProgress(obtainStyledAttributes.getInteger(R$styleable.CircleProgressBar_circleProgress, this.i));
        setProgressMax(obtainStyledAttributes.getInteger(R$styleable.CircleProgressBar_circleMax, this.j));
        setStrokeWidth(obtainStyledAttributes.getDimension(R$styleable.CircleProgressBar_circleStrokeWidth, dimension));
        this.f14032a = obtainStyledAttributes.getDimension(R$styleable.CircleProgressBar_circleBgStrokeWidth, dimension);
        obtainStyledAttributes.recycle();
        Paint paint2 = new Paint(1);
        this.f = paint2;
        paint2.setColor(this.g);
        Paint paint3 = this.f;
        if (paint3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgProgressPaint");
            paint3 = null;
        }
        paint3.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setColor(this.d);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.e);
        paint.setStrokeCap(Paint.Cap.ROUND);
        setProgressMax(this.j);
    }
}
