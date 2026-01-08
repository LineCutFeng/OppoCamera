package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.oplus.gallery.framework.abilities.graphiceditor.R$color;
import com.oplus.gallery.framework.abilities.graphiceditor.R$dimen;
import com.oplus.gallery.framework.abilities.graphiceditor.R$drawable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LonelyPlanetWatermarkDrawEngineImpl.kt */
/* loaded from: classes9.dex */
public final class s0c extends ub8 {
    public final w5f d;

    /* compiled from: LonelyPlanetWatermarkDrawEngineImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final float f9712a;
        public final Resources b;
        public final int c = R$drawable.ic_watermark_lonely_planet_logo;
        public final float d;
        public final float e;
        public final float f;
        public final float g;
        public final float h;
        public final float i;
        public final float j;
        public final float k;

        public a(float f, Resources resources) {
            Intrinsics.checkNotNullParameter(resources, "resources");
            this.f9712a = f;
            this.b = resources;
            this.d = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_lonely_planet_device_text_size)) * f;
            this.e = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_lonely_planet_device_text_margin_top)) * f;
            this.f = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_lonely_planet_logo_height)) * f;
            this.g = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_lonely_planet_logo_margin_top)) * f;
            this.h = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_lonely_planet_gap_line_stroke_width)) * f;
            this.i = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_lonely_planet_gap_line_margin_top)) * f;
            this.j = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_lonely_planet_gap_line_height)) * f;
            this.k = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_lonely_planet_padding)) * f;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Float.compare(this.f9712a, aVar.f9712a) == 0 && Intrinsics.areEqual(this.b, aVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (Float.hashCode(this.f9712a) * 31);
        }

        public final String toString() {
            return "LonelyPlanetParameters(scale=" + this.f9712a + ", resources=" + this.b + ')';
        }
    }

    public s0c(w5f w5f) {
        Intrinsics.checkNotNullParameter(w5f, "phoneInfo");
        this.d = w5f;
    }

    @Override // com.oplus.aiunit.vision.cqa
    public final void b(jsn jsn, float f, Canvas canvas, int i, int i2) {
        String str;
        boolean z;
        Intrinsics.checkNotNullParameter(jsn, "watermarkInfo");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.f10738a = getWatermarkHeight(d(), f);
        Context d = d();
        opn opn = jsn.e;
        if (opn != null) {
            str = opn.b;
        } else {
            str = null;
        }
        Resources resources = d.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        a aVar = new a(f, resources);
        float f2 = ((float) i2) - this.f10738a;
        int i3 = 0;
        canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str = this.d.f11569a;
        }
        Drawable drawable = ContextCompat.getDrawable(d, aVar.c);
        int i4 = (int) aVar.f;
        if (drawable != null) {
            i3 = (drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight()) * i4;
        }
        Paint paint = new Paint();
        paint.setColor(-1);
        float f3 = (float) i;
        canvas.drawRect(0.0f, f2, f3, f2 + this.f10738a, paint);
        paint.setTypeface(c2n.a("'wght' 850"));
        paint.setColor(d.getColor(R$color.graphiceditorability_lonely_planet_text));
        paint.setTextSize(aVar.d);
        float measureText = paint.measureText(str);
        float f4 = (float) 2;
        float f5 = aVar.k;
        float f6 = (f5 * f4) + measureText + ((float) i3);
        float f7 = aVar.h;
        float f8 = (f3 - (f6 + f7)) / f4;
        float f9 = measureText + f8 + f5;
        float f10 = f9 + f7 + f5;
        canvas.drawText(str, f8, aVar.e + f2, paint);
        paint.setColor(d.getColor(R$color.graphiceditorability_lonely_planet_gap_line));
        paint.setStrokeWidth(f7);
        float f11 = f2 + aVar.i;
        canvas.drawLine(f9, f11, f9, f11 + aVar.j, paint);
        int i5 = (int) (f2 + aVar.g);
        if (drawable != null) {
            int i6 = (int) f10;
            drawable.setBounds(i6, i5, i3 + i6, i4 + i5);
            drawable.draw(canvas);
        }
    }

    @Override // com.oplus.aiunit.vision.cqa
    public final float getWatermarkHeight(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getDimension(R$dimen.graphiceditorability_lonely_planet_water_mark_height) * f;
    }

    @Override // com.oplus.aiunit.vision.cqa
    public final float getWatermarkRealScale(float f, float f2) {
        return Math.min(f, f2) / 656.0f;
    }
}
