package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Paint;
import com.ocs.ipu.watermark.R$color;
import com.ocs.ipu.watermark.R$dimen;
import java.util.ArrayList;

/* compiled from: RMWatermarkHold.java */
/* loaded from: classes11.dex */
public final class bei {

    /* renamed from: a  reason: collision with root package name */
    public final int f2332a;
    public final float b;
    public final Paint c;
    public final Paint f;
    public final Paint h;
    public final ArrayList i;
    public final float j;
    public final float k;
    public final float l;
    public final float m;
    public Paint.FontMetrics d = null;
    public String e = null;
    public Paint.FontMetrics g = null;

    public bei(Context context, float f, float f2, float f3) {
        this.c = null;
        this.f = null;
        this.h = null;
        this.i = null;
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = 0.0f;
        this.m = 0.0f;
        this.i = new ArrayList();
        this.f2332a = cj0.h(f, R$dimen.watermark_preview_logo_corner_portrait_interval);
        this.b = ((float) eab.f3601a.getResources().getDimensionPixelSize(R$dimen.watermark_partAB_interval)) * f;
        float a2 = eab.a(R$dimen.watermark_hs_divider_width_normal) * f;
        this.j = a2;
        this.k = eab.a(R$dimen.watermark_divider_height_hs_normal) * f;
        this.l = eab.a(R$dimen.watermark_divider_left_hs_normal) * f;
        this.m = eab.a(R$dimen.watermark_divider_right_hs_normal) * f;
        Paint paint = new Paint();
        this.c = paint;
        paint.setFlags(1);
        paint.setColor(-1);
        paint.setShadowLayer(eab.a(R$dimen.slogan_text_shadow_radius), eab.a(R$dimen.slogan_text_shadow_x), eab.a(R$dimen.slogan_text_shadow_y), context.getColor(R$color.color_black_with_20_percent_transparency));
        paint.setTextSize(f2);
        paint.setTypeface(v0o.e());
        paint.setLetterSpacing(0.03f);
        Paint paint2 = new Paint(paint);
        this.f = paint2;
        paint2.setTextSize(f3);
        paint2.setLetterSpacing(0.007f);
        Paint paint3 = new Paint(paint);
        this.h = paint3;
        paint3.setStyle(Paint.Style.FILL);
        paint3.setStrokeWidth(a2);
        paint3.setColor(context.getColor(R$color.color_white_with_full_percent_transparency));
    }

    public final int a() {
        float f = this.l + this.j + this.m;
        ArrayList arrayList = this.i;
        return (int) (this.f.measureText(String.join("", arrayList)) + (f * ((float) (arrayList.size() - 1))) + 1.0f);
    }

    public final int b(int i) {
        ArrayList arrayList = this.i;
        if (i >= arrayList.size()) {
            return 0;
        }
        return (int) this.f.measureText((String) arrayList.get(i));
    }

    public final float c() {
        if (this.g == null) {
            this.g = this.f.getFontMetrics();
        }
        Paint.FontMetrics fontMetrics = this.g;
        return (float) ((int) Math.abs(fontMetrics.descent - fontMetrics.ascent));
    }
}
