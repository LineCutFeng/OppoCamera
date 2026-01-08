package com.oplusos.vfxsdk.doodleengine.toolkit.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.annotation.RequiresApi;
import androidx.core.view.ViewCompat;
import com.oplusos.vfxsdk.doodleengine.R$dimen;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DeToolkitColorExtractorView.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0006¨\u0006\u0011"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/toolkit/internal/DeToolkitColorExtractorView;", "Landroid/view/View;", "Landroid/graphics/Bitmap;", "bitmap", "", "setSimpleBitmap", "", "getSimpleColor", "color", "setDefaultColor", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "paint_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nDeToolkitColorExtractorView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeToolkitColorExtractorView.kt\ncom/oplusos/vfxsdk/doodleengine/toolkit/internal/DeToolkitColorExtractorView\n+ 2 Rect.kt\nandroidx/core/graphics/RectKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,184:1\n82#2:185\n93#2:186\n104#2:187\n115#2:188\n82#2:189\n93#2:190\n104#2:191\n115#2:192\n1#3:193\n*S KotlinDebug\n*F\n+ 1 DeToolkitColorExtractorView.kt\ncom/oplusos/vfxsdk/doodleengine/toolkit/internal/DeToolkitColorExtractorView\n*L\n106#1:185\n106#1:186\n106#1:187\n106#1:188\n121#1:189\n121#1:190\n121#1:191\n121#1:192\n*E\n"})
/* loaded from: classes4.dex */
public final class DeToolkitColorExtractorView extends View {

    /* renamed from: a  reason: collision with root package name */
    public final int f16275a;
    public final int b;
    public final int c;
    public final float d;
    public final float e;
    public boolean f;
    public boolean g;
    public int h;
    public int i;
    public Bitmap j;
    public float k;
    public final Path l;
    public int m;
    public int n;
    public final Paint o;
    public final Paint p;
    public final Paint q;
    public final Paint r;
    public final Paint s;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DeToolkitColorExtractorView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final RectF a(int i, int i2) {
        float f = this.k;
        float f2 = this.d;
        return new RectF((((float) i2) * f) + f2, (((float) i) * f) + f2, (((float) (i2 + 1)) * f) + f2, (((float) (i + 1)) * f) + f2);
    }

    public final int getSimpleColor() {
        return this.m;
    }

    @Override // android.view.View
    @RequiresApi(29)
    @SuppressLint({"DrawAllocation"})
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.clipPath(this.l);
        boolean z = false;
        if (this.g) {
            this.m = this.n;
            this.g = false;
        } else {
            this.m = ViewCompat.MEASURED_STATE_MASK;
        }
        Bitmap bitmap = this.j;
        int i = this.b;
        int i2 = this.c;
        Paint paint = this.o;
        int i3 = this.f16275a;
        if (bitmap != null) {
            for (int i4 = 0; i4 < i3; i4++) {
                for (int i5 = 0; i5 < i3; i5++) {
                    RectF a2 = a(i4, i5);
                    float f4 = a2.left;
                    float f5 = a2.top;
                    float f6 = a2.right;
                    float f7 = a2.bottom;
                    Bitmap bitmap2 = this.j;
                    Intrinsics.checkNotNull(bitmap2);
                    paint.setColor(bitmap2.getPixel(i5, i4));
                    if (paint.getColor() == 0) {
                        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
                    }
                    if (i4 == i2 && i5 == i) {
                        this.m = paint.getColor();
                    }
                    canvas.drawRect(f4, f5, f6, f7, paint);
                }
            }
        } else {
            Log.d("PAINT:ColorExtractorWindow", "simple Bitmap is null");
            for (int i6 = 0; i6 < i3; i6++) {
                for (int i7 = 0; i7 < i3; i7++) {
                    RectF a3 = a(i6, i7);
                    float f8 = a3.left;
                    float f9 = a3.top;
                    float f10 = a3.right;
                    float f11 = a3.bottom;
                    paint.setColor(this.m);
                    canvas.drawRect(f8, f9, f10, f11, paint);
                }
            }
        }
        int i8 = this.m;
        int i9 = 1;
        if (((float) (Color.blue(i8) + Color.green(i8) + Color.red(i8))) > 750.0f) {
            z = true;
        }
        Paint paint2 = this.q;
        Paint paint3 = this.r;
        Paint paint4 = this.p;
        if (z) {
            paint4.setColor(-5000269);
            paint2.setColor(-5000269);
            paint3.setColor(-5000269);
        } else {
            paint4.setColor(-1);
            paint2.setColor(-1);
            paint3.setColor(-1);
        }
        int i10 = 1;
        while (true) {
            f = this.d;
            if (i10 >= i3) {
                break;
            }
            if (i9 == i10 || i3 - 1 == i10) {
                f3 = this.k + f;
            } else {
                f3 = f;
            }
            float f12 = (float) i10;
            float f13 = this.k;
            canvas.drawLine(f3 + 0.0f, (f12 * f13) + f, ((float) this.h) - f3, f + (f12 * f13), paint3);
            i10++;
            i9 = 1;
        }
        int i11 = 1;
        while (i11 < i3) {
            if (1 == i11 || i3 - 1 == i11) {
                f2 = this.k + f;
            } else {
                f2 = f;
            }
            float f14 = (float) i11;
            float f15 = this.k;
            canvas.drawLine((f14 * f15) + f, f2 + 0.0f, (f14 * f15) + f, ((float) this.i) - f2, paint3);
            i11++;
            f = f;
        }
        RectF a4 = a(i, i2);
        float f16 = (-paint4.getStrokeWidth()) / ((float) 2);
        a4.inset(f16, f16);
        canvas.drawRoundRect(a4, 4.0f, 4.0f, paint4);
        float f17 = this.e;
        canvas.drawArc(new RectF((f17 * 0.5f) + f, (f17 * 0.5f) + f, (((float) this.h) - f) - (f17 * 0.5f), (((float) this.i) - f) - (f17 * 0.5f)), 0.0f, 360.0f, false, paint2);
        Paint paint5 = this.s;
        paint5.setColor(this.m);
        canvas.drawArc(new RectF(f * 0.5f, f * 0.5f, ((float) this.h) - (f * 0.5f), ((float) this.i) - (f * 0.5f)), 0.0f, 360.0f, false, paint5);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.f && getWidth() != 0) {
            this.h = getWidth();
            this.i = getHeight();
            this.k = (((float) getWidth()) - (((float) 2) * this.d)) / ((float) this.f16275a);
            float width = ((float) getWidth()) * 0.5f;
            this.l.addCircle(width, width, width, Path.Direction.CW);
            this.f = true;
        }
    }

    public final void setDefaultColor(int i) {
        this.n = i;
        this.g = true;
    }

    public final void setSimpleBitmap(Bitmap bitmap) {
        Bitmap bitmap2 = this.j;
        if (!(bitmap2 == null || bitmap2 == null)) {
            bitmap2.recycle();
        }
        this.j = bitmap;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DeToolkitColorExtractorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DeToolkitColorExtractorView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f16275a = 7;
        this.b = 3;
        this.c = 3;
        float dimension = context.getResources().getDimension(R$dimen.de_toolkit_color_extractor_shader_width);
        this.d = dimension;
        float dimension2 = context.getResources().getDimension(R$dimen.de_toolkit_color_extractor_outLine_width);
        this.e = dimension2;
        float dimension3 = context.getResources().getDimension(R$dimen.de_toolkit_color_extractor_gridLine_width);
        float dimension4 = context.getResources().getDimension(R$dimen.de_toolkit_color_extractor_center_rectangle_width);
        this.l = new Path();
        this.m = ViewCompat.MEASURED_STATE_MASK;
        this.n = ViewCompat.MEASURED_STATE_MASK;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        this.o = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(dimension4);
        paint2.setAntiAlias(true);
        paint2.setColor(-1);
        this.p = paint2;
        Paint paint3 = new Paint();
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(dimension2);
        paint3.setAntiAlias(true);
        paint3.setColor(-1);
        this.q = paint3;
        Paint paint4 = new Paint();
        paint4.setStyle(Paint.Style.STROKE);
        paint4.setStrokeWidth(dimension3);
        paint4.setColor(-1);
        this.r = paint4;
        Paint paint5 = new Paint();
        paint5.setStyle(Paint.Style.STROKE);
        paint5.setStrokeWidth(dimension + 1.0f);
        paint5.setAntiAlias(true);
        paint5.setColor(-1);
        this.s = paint5;
    }

    public /* synthetic */ DeToolkitColorExtractorView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }
}
