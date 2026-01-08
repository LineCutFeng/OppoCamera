package com.oplusos.vfxsdk.doodleengine.toolkit.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewCompat;
import com.oplus.channel.client.utils.Constants;
import com.oplusos.vfxsdk.doodleengine.R$attr;
import com.oplusos.vfxsdk.doodleengine.R$dimen;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: DeToolkitHsvPicker.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0006\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0003¨\u0006\u0010"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/toolkit/internal/DeToolkitHsvPicker;", "Landroid/view/View;", "Lkotlin/Function1;", "", "", Constants.METHOD_CALLBACK, "setOnColorSelectedListener", "color", "setSelectedColor", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "paint_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class DeToolkitHsvPicker extends View {

    /* renamed from: a  reason: collision with root package name */
    public final int f16285a;
    public final int b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final Paint i;
    public Integer j;
    public Integer k;
    public final PointF l;
    public final PointF m;
    public Function1<? super Integer, Unit> n;
    public final RectF o;
    public Boolean p;
    public final float q;
    public final float r;
    public final int[] s;
    public final Paint t;
    public final float[] u;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DeToolkitHsvPicker(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 0));
        Paint paint = this.t;
        canvas.drawCircle(this.c, this.d, this.r, paint);
        Integer num = this.k;
        Intrinsics.checkNotNull(num);
        int intValue = num.intValue();
        RectF rectF = this.o;
        float f = rectF.left;
        LinearGradient linearGradient = new LinearGradient(f, rectF.top, f, rectF.bottom, -1, (int) ViewCompat.MEASURED_STATE_MASK, Shader.TileMode.CLAMP);
        float f2 = rectF.left;
        float f3 = rectF.top;
        LinearGradient linearGradient2 = new LinearGradient(f2, f3, rectF.right, f3, -1, intValue, Shader.TileMode.CLAMP);
        Paint paint2 = new Paint();
        paint2.setShader(new ComposeShader(linearGradient, linearGradient2, PorterDuff.Mode.MULTIPLY));
        canvas.drawRect(rectF, paint2);
        if (this.j != null) {
            Paint paint3 = this.i;
            paint3.setColor(-1);
            PointF pointF = this.l;
            float f4 = pointF.x;
            float f5 = pointF.y;
            float f6 = this.f;
            float f7 = this.e;
            canvas.drawCircle(f4, f5, f6 + f7, paint3);
            PointF pointF2 = this.m;
            float f8 = pointF2.x;
            float f9 = pointF2.y;
            float f10 = this.h;
            float f11 = this.g;
            canvas.drawCircle(f8, f9, f10 + f11, paint3);
            Integer num2 = this.k;
            Intrinsics.checkNotNull(num2);
            paint3.setColor(num2.intValue());
            canvas.drawCircle(pointF.x, pointF.y, f7, paint3);
            Integer num3 = this.j;
            Intrinsics.checkNotNull(num3);
            paint3.setColor(num3.intValue());
            canvas.drawCircle(pointF2.x, pointF2.y, f11, paint3);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = this.f16285a;
        setMeasuredDimension(i3, i3);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        float f = this.r;
        float f2 = this.d;
        float f3 = this.c;
        boolean z = false;
        if (action == 0) {
            float f4 = x - f3;
            float f5 = y - f2;
            if (((float) Math.pow((double) ((f5 * f5) + (f4 * f4)), (double) 0.5f)) > f - (this.q / 2.0f)) {
                z = true;
            }
            this.p = Boolean.valueOf(z);
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (action != 2) {
            getParent().requestDisallowInterceptTouchEvent(false);
        } else {
            boolean areEqual = Intrinsics.areEqual(this.p, Boolean.TRUE);
            float[] fArr = this.u;
            if (areEqual) {
                float atan2 = ((((float) Math.atan2((double) (y - f2), (double) (-(x - f3)))) / 3.1415927f) * 180.0f) + 180.0f;
                fArr[0] = atan2;
                PointF pointF = this.l;
                double d = (double) ((atan2 / 180.0f) * 3.1415927f);
                pointF.x = (((float) Math.cos(d)) * f) + f3;
                pointF.y = ((-f) * ((float) Math.sin(d))) + f2;
            } else {
                RectF rectF = this.o;
                float coerceAtLeast = RangesKt.coerceAtLeast(RangesKt.coerceAtMost(x, rectF.right), rectF.left);
                float coerceAtLeast2 = RangesKt.coerceAtLeast(RangesKt.coerceAtMost(y, rectF.bottom), rectF.top);
                float f6 = (float) this.b;
                fArr[1] = (coerceAtLeast - rectF.left) / f6;
                fArr[2] = (rectF.bottom - coerceAtLeast2) / f6;
                PointF pointF2 = this.m;
                pointF2.x = coerceAtLeast;
                pointF2.y = coerceAtLeast2;
            }
            int HSVToColor = Color.HSVToColor(fArr);
            this.j = Integer.valueOf(HSVToColor);
            this.k = Integer.valueOf(Color.HSVToColor(new float[]{fArr[0], 1.0f, 1.0f}));
            Function1<? super Integer, Unit> function1 = this.n;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(HSVToColor));
            }
            invalidate();
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return true;
    }

    public final void setOnColorSelectedListener(Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        this.n = function1;
    }

    public final void setSelectedColor(int i) {
        this.j = Integer.valueOf(i);
        float[] fArr = this.u;
        Color.colorToHSV(i, fArr);
        this.k = Integer.valueOf(Color.HSVToColor(new float[]{fArr[0], 1.0f, 1.0f}));
        PointF pointF = this.l;
        double d = (double) ((fArr[0] / 180.0f) * 3.1415927f);
        float f = this.r;
        pointF.x = (((float) Math.cos(d)) * f) + this.c;
        pointF.y = ((-f) * ((float) Math.sin(d))) + this.d;
        PointF pointF2 = this.m;
        RectF rectF = this.o;
        float f2 = rectF.left;
        float f3 = fArr[1];
        int i2 = this.b;
        pointF2.x = (f3 * ((float) i2)) + f2;
        pointF2.y = rectF.bottom - (fArr[2] * ((float) i2));
        invalidate();
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DeToolkitHsvPicker(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ DeToolkitHsvPicker(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DeToolkitHsvPicker(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.de_toolkit_color_picker_size);
        this.f16285a = dimensionPixelSize;
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R$dimen.de_toolkit_color_picker_rect_size);
        this.b = dimensionPixelSize2;
        float f = ((float) dimensionPixelSize) / 2.0f;
        this.c = f;
        float f2 = ((float) dimensionPixelSize) / 2.0f;
        this.d = f2;
        this.e = context.getResources().getDimension(R$dimen.de_toolkit_color_picker_selected_h_inner_radius);
        this.f = context.getResources().getDimension(R$dimen.de_toolkit_color_picker_selected_h_ring_stroke_size);
        this.g = context.getResources().getDimension(R$dimen.de_toolkit_color_picker_selected_sv_inner_radius);
        this.h = context.getResources().getDimension(R$dimen.de_toolkit_color_picker_selected_sv_ring_stroke_size);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.i = paint;
        int i2 = 0;
        this.j = 0;
        this.k = 0;
        this.l = new PointF(0.0f, 0.0f);
        this.m = new PointF(0.0f, 0.0f);
        this.o = new RectF(f - (((float) dimensionPixelSize2) / 2.0f), f2 - (((float) dimensionPixelSize2) / 2.0f), (((float) dimensionPixelSize2) / 2.0f) + f, (((float) dimensionPixelSize2) / 2.0f) + f2);
        float dimension = context.getResources().getDimension(R$dimen.de_toolkit_color_picker_stroke_size);
        this.q = dimension;
        this.r = (((float) dimensionPixelSize) / 2.0f) - (dimension / 2.0f);
        int[] iArr = {Color.parseColor(com.oplusos.vfxsdk.doodleengine.Paint.M_RED), Color.parseColor("fuchsia"), Color.parseColor(com.oplusos.vfxsdk.doodleengine.Paint.M_BLUE), Color.parseColor("cyan"), Color.parseColor(com.oplusos.vfxsdk.doodleengine.Paint.M_GREEN), Color.parseColor("yellow"), Color.parseColor(com.oplusos.vfxsdk.doodleengine.Paint.M_RED)};
        this.s = iArr;
        Paint paint2 = new Paint();
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(dimension);
        paint2.setAntiAlias(true);
        paint2.setShader(new SweepGradient(((float) dimensionPixelSize) / 2.0f, ((float) dimensionPixelSize) / 2.0f, iArr, (float[]) null));
        this.t = paint2;
        this.u = new float[]{0.0f, 1.0f, 1.0f};
        if (attributeSet != null) {
            int attributeCount = attributeSet.getAttributeCount();
            int i3 = 0;
            for (int i4 = 0; i4 < attributeCount; i4++) {
                if (attributeSet.getAttributeNameResource(i4) == R$attr.sizeMode) {
                    i3 = attributeSet.getAttributeIntValue(i4, 0);
                }
            }
            i2 = i3;
        }
        if (i2 == 1) {
            int dimensionPixelSize3 = context.getResources().getDimensionPixelSize(R$dimen.de_toolkit_color_picker_small_size);
            this.f16285a = dimensionPixelSize3;
            int dimensionPixelSize4 = context.getResources().getDimensionPixelSize(R$dimen.de_toolkit_color_picker_rect_small_size);
            this.b = dimensionPixelSize4;
            float f3 = ((float) dimensionPixelSize3) / 2.0f;
            this.c = f3;
            float f4 = ((float) dimensionPixelSize3) / 2.0f;
            this.d = f4;
            this.o = new RectF(f3 - (((float) dimensionPixelSize4) / 2.0f), f4 - (((float) dimensionPixelSize4) / 2.0f), (((float) dimensionPixelSize4) / 2.0f) + f3, (((float) dimensionPixelSize4) / 2.0f) + f4);
            this.g = context.getResources().getDimension(R$dimen.de_toolkit_color_picker_selected_sv_inner_small_radius);
            this.h = context.getResources().getDimension(R$dimen.de_toolkit_color_picker_selected_sv_ring_stroke_size);
            this.e = context.getResources().getDimension(R$dimen.de_toolkit_color_picker_selected_h_inner_small_radius);
            this.f = context.getResources().getDimension(R$dimen.de_toolkit_color_picker_selected_h_ring_stroke_small_size);
            float dimension2 = context.getResources().getDimension(R$dimen.de_toolkit_color_picker_stroke_small_size);
            this.q = dimension2;
            this.r = (((float) dimensionPixelSize3) / 2.0f) - (dimension2 / 2.0f);
            this.t.setStrokeWidth(dimension2);
            this.t.setShader(new SweepGradient(((float) dimensionPixelSize3) / 2.0f, ((float) dimensionPixelSize3) / 2.0f, this.s, (float[]) null));
        }
    }
}
