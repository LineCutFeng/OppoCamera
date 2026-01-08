package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.framework.abilities.draganddrop.R$color;
import com.oplus.gallery.framework.abilities.draganddrop.R$dimen;
import java.util.List;

/* compiled from: LayersShadowBuilder.java */
/* loaded from: classes9.dex */
public final class blb extends View.DragShadowBuilder {

    /* renamed from: a  reason: collision with root package name */
    public final int f2421a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final float l;
    public final Paint m;
    public final Paint n;
    public final Paint o;
    public final Paint p;
    public final Paint q;
    public final List<Bitmap> r;
    public boolean s = true;

    public blb(Context context, List list, int i, int i2) {
        Resources resources = context.getResources();
        this.r = list;
        this.i = i;
        this.g = (String.valueOf(i).length() * (i < 10 ? resources.getDimensionPixelSize(R$dimen.common_drag_shadow_count_bg_base_one_number_width) : resources.getDimensionPixelSize(R$dimen.common_drag_shadow_count_bg_base_multi_number_one_width))) + (resources.getDimensionPixelSize(R$dimen.common_drag_shadow_count_bg_base_padding) * 2);
        int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.common_drag_shadow_count_bg_height);
        this.h = dimensionPixelSize;
        this.c = resources.getDimensionPixelSize(R$dimen.common_drag_shadow_photo_padding);
        this.d = resources.getDimensionPixelSize(R$dimen.common_drag_shadow_photo_fillet_radius);
        this.e = resources.getDimensionPixelSize(R$dimen.common_drag_shadow_count_bg_offset);
        this.f = resources.getDimensionPixelSize(R$dimen.common_drag_shadow_count_bg_fillet_radius);
        this.f2421a = i2;
        this.b = i2;
        this.j = resources.getDimensionPixelSize(R$dimen.common_drag_shadow_photo_global_shadow_width_padding);
        int i3 = R$dimen.common_drag_shadow_photo_shadow_height_offset;
        this.k = resources.getDimensionPixelSize(i3);
        Paint paint = new Paint();
        this.m = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(resources.getColor(R$color.common_drag_shadow_count_bg_color, null));
        Paint paint2 = new Paint();
        this.n = paint2;
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        paint2.setAlpha(EventType.SCENE_MODE_LEARNING);
        Paint paint3 = new Paint(paint);
        this.o = paint3;
        paint3.setTextSize((float) resources.getDimensionPixelSize(R$dimen.common_drag_shadow_count_text_size));
        paint3.setColor(-1);
        paint3.setTypeface(c2n.b());
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
        paint3.setTextAlign(Paint.Align.CENTER);
        paint3.setFakeBoldText(true);
        Paint.FontMetrics fontMetrics = paint3.getFontMetrics();
        float f = fontMetrics.bottom;
        this.l = ((float) (dimensionPixelSize / 2)) + (((f - fontMetrics.top) / 2.0f) - f);
        Paint paint4 = new Paint(paint);
        this.p = paint4;
        paint4.setColor(resources.getColor(R$color.common_drag_layer_stroke, null));
        paint4.setStrokeWidth((float) resources.getDimensionPixelSize(R$dimen.common_drag_shadow_photo_shadow_stroke));
        paint4.setStyle(Paint.Style.STROKE);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R$dimen.common_drag_shadow_photo_global_shadow_blur_radius);
        int dimensionPixelSize3 = resources.getDimensionPixelSize(i3);
        Paint paint5 = new Paint(paint);
        this.q = paint5;
        int color = resources.getColor(R$color.common_drag_layer_global_shadow, null);
        paint5.setColor(resources.getColor(R$color.common_drag_layer_global_shadow_background, null));
        paint5.setShadowLayer((float) dimensionPixelSize2, 0.0f, (float) dimensionPixelSize3, color);
    }

    public static Rect a(Bitmap bitmap, RectF rectF, Rect rect) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f = (float) width;
        float f2 = (float) height;
        float f3 = (1.0f * f) / f2;
        float width2 = rectF.width() / rectF.height();
        if (f3 > width2) {
            float f4 = f2 * width2;
            rect.set((int) ((f - f4) / 2.0f), 0, (int) ((f + f4) / 2.0f), height);
            return rect;
        } else if (width2 <= f3) {
            return null;
        } else {
            float f5 = f / width2;
            rect.set(0, ((int) (f2 - f5)) / 2, width, (int) ((f2 + f5) / 2.0f));
            return rect;
        }
    }

    public static Float b(int i, int i2, int i3) {
        float f = 1.1f;
        if (i2 < 1 || i != i2 - 1) {
            if (i2 >= 2 && i == i2 - 2) {
                f = 1.0f;
            } else if (i2 >= 3 && i == i2 - 3) {
                f = 0.9f;
            }
        }
        return Float.valueOf(f * ((float) i3));
    }

    public static Float c(int i, int i2, int i3) {
        float f = 0.0f;
        if (i2 < 1 || i != i2 - 1) {
            if (i2 >= 2 && i == i2 - 2) {
                f = 0.1f;
            } else if (i2 >= 3 && i == i2 - 3) {
                f = 0.2f;
            }
        }
        return Float.valueOf(f * ((float) i3));
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onDrawShadow(Canvas canvas) {
        Paint paint;
        float f;
        List<Bitmap> list = this.r;
        if (list != null && list.size() != 0 && this.s) {
            int i = this.f2421a;
            float f2 = ((float) i) * 1.1f;
            RectF rectF = new RectF();
            Rect rect = new Rect();
            int size = list.size();
            int i2 = this.j;
            int i3 = this.e;
            int i4 = this.k;
            RectF rectF2 = new RectF(0.0f, 0.0f, ((float) (i2 * 2)) + f2 + ((float) (i3 * 2)), ((float) (i4 * 2)) + f2 + ((float) (i3 * 2)));
            int i5 = 0;
            while (true) {
                paint = this.m;
                if (i5 >= size) {
                    break;
                }
                float floatValue = b(i5, size, i).floatValue();
                if (size < 1 || i5 != size - 1) {
                    if (size >= 2 && i5 == size - 2) {
                        f = 0.05f;
                    } else if (size >= 3 && i5 == size - 3) {
                        f = 0.1f;
                    }
                    float floatValue2 = Float.valueOf(f * ((float) i)).floatValue() + ((float) i2) + ((float) i3);
                    float floatValue3 = c(i5, size, this.b).floatValue() + ((float) (this.c * ((size - 1) - i5))) + ((float) i4) + ((float) i3);
                    rectF.set(floatValue2, floatValue3, floatValue + floatValue2, floatValue + floatValue3);
                    int saveLayer = canvas.saveLayer(rectF2, null);
                    int i6 = this.d;
                    canvas.drawRoundRect(rectF, (float) i6, (float) i6, this.q);
                    canvas.drawRoundRect(rectF, (float) i6, (float) i6, paint);
                    canvas.drawBitmap(list.get(i5), a(list.get(i5), rectF, rect), rectF, this.n);
                    canvas.restoreToCount(saveLayer);
                    i5++;
                    rectF2 = rectF2;
                    f2 = f2;
                    i = i;
                }
                f = 0.0f;
                float floatValue2 = Float.valueOf(f * ((float) i)).floatValue() + ((float) i2) + ((float) i3);
                float floatValue3 = c(i5, size, this.b).floatValue() + ((float) (this.c * ((size - 1) - i5))) + ((float) i4) + ((float) i3);
                rectF.set(floatValue2, floatValue3, floatValue + floatValue2, floatValue + floatValue3);
                int saveLayer = canvas.saveLayer(rectF2, null);
                int i6 = this.d;
                canvas.drawRoundRect(rectF, (float) i6, (float) i6, this.q);
                canvas.drawRoundRect(rectF, (float) i6, (float) i6, paint);
                canvas.drawBitmap(list.get(i5), a(list.get(i5), rectF, rect), rectF, this.n);
                canvas.restoreToCount(saveLayer);
                i5++;
                rectF2 = rectF2;
                f2 = f2;
                i = i;
            }
            if (size > 1) {
                float f3 = (float) i4;
                float f4 = ((float) ((i3 * 2) + i2)) + f2;
                int i7 = this.g;
                RectF rectF3 = new RectF(f4 - ((float) i7), f3, f4, ((float) this.h) + f3);
                Paint paint2 = this.p;
                int i8 = this.i;
                if (i8 < 10) {
                    canvas.drawArc(rectF3, 0.0f, 360.0f, false, paint);
                    canvas.drawArc(rectF3, 0.0f, 360.0f, false, paint2);
                } else {
                    int i9 = this.f;
                    canvas.drawRoundRect(rectF3, (float) i9, (float) i9, paint);
                    canvas.drawRoundRect(rectF3, (float) i9, (float) i9, paint2);
                }
                canvas.drawText(String.valueOf(i8), f4 - ((float) (i7 / 2)), this.l + ((float) i4), this.o);
            }
        }
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onProvideShadowMetrics(Point point, Point point2) {
        List<Bitmap> list = this.r;
        if (list != null && list.size() != 0) {
            int i = this.f2421a;
            int i2 = this.j;
            int i3 = this.e;
            int round = Math.round((((float) i) * 1.1f) + ((float) (i2 * 2)) + ((float) (i3 * 2)));
            int i4 = this.b;
            int i5 = this.k;
            point.set(round, Math.round((((float) i4) * 1.1f) + ((float) (i5 * 2)) + ((float) (i3 * 2)) + ((float) (this.c * 2))));
            point2.set(Math.round(((((float) i) * 1.1f) / 2.0f) + ((float) i2) + ((float) i3)), Math.round(((((float) i4) * 1.1f) / 2.0f) + ((float) i5) + ((float) i3)));
        }
    }
}
