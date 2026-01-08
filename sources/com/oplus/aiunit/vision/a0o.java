package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.text.TextPaint;
import com.ocs.ipu.watermark.R$color;
import com.ocs.ipu.watermark.R$dimen;
import com.oplus.aiunit.vision.spn;
import java.util.ArrayList;

/* compiled from: WatermarkTextHold.java */
/* loaded from: classes11.dex */
public final class a0o {

    /* renamed from: a  reason: collision with root package name */
    public final float f1744a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final float j;
    public final float k;
    public final float l;
    public final ArrayList<String> m;
    public final TextPaint n;
    public final float o;
    public final float p;
    public boolean q;
    public boolean r;
    public Bitmap s;
    public Bitmap t;
    public Paint.FontMetrics u;

    public a0o() {
        throw null;
    }

    public a0o(Context context, float f, boolean z, String str) {
        int i;
        int i2;
        int i3;
        this.q = false;
        this.r = false;
        this.s = null;
        this.t = null;
        this.u = null;
        this.f1744a = eab.a(R$dimen.watermark_divider_left) * f;
        this.b = eab.a(R$dimen.watermark_divider_right) * f;
        this.c = eab.a(R$dimen.watermark_divider_width) * f;
        if ("Large".equals(str)) {
            i = R$dimen.watermark_divider_large_height;
        } else if ("Medium".equals(str)) {
            i = R$dimen.watermark_divider_default_height;
        } else {
            i = R$dimen.watermark_divider_small_height;
        }
        this.d = eab.a(i) * f;
        this.e = eab.a(R$dimen.watermark_hs_divider_width_title) * f;
        this.f = eab.a(R$dimen.watermark_hs_divider_width_normal) * f;
        this.i = eab.a(R$dimen.watermark_divider_height_hs_title) * f;
        if ("Large".equals(str)) {
            i2 = R$dimen.watermark_divider_offsety_hs_large;
        } else if ("Medium".equals(str)) {
            i2 = R$dimen.watermark_divider_offsety_hs_default;
        } else {
            i2 = R$dimen.watermark_divider_offsety_hs_small;
        }
        this.l = eab.a(i2) * f;
        this.j = eab.a(R$dimen.watermark_divider_height_hs_normal) * f;
        spn spn = spn.a.f10036a;
        this.o = eab.a(spn.a(R$dimen.watermark_divider_left_hs_title)) * f;
        this.g = eab.a(spn.a(R$dimen.watermark_divider_left_hs_normal)) * f;
        this.p = eab.a(spn.a(R$dimen.watermark_divider_right_hs_title)) * f;
        this.h = eab.a(spn.a(R$dimen.watermark_divider_right_hs_normal)) * f;
        if ("Large".equals(str)) {
            i3 = spn.a(R$dimen.watermark_hs_image_height_large);
        } else if ("Medium".equals(str)) {
            i3 = spn.a(R$dimen.watermark_hs_image_height_default);
        } else {
            i3 = spn.a(R$dimen.watermark_hs_image_height_small);
        }
        this.k = eab.a(i3) * f;
        this.m = new ArrayList<>();
        TextPaint textPaint = new TextPaint();
        this.n = textPaint;
        textPaint.setFlags(1);
        textPaint.setColor(-1);
        if (z) {
            textPaint.setShadowLayer(eab.a(R$dimen.slogan_text_shadow_radius) * 1.0f, eab.a(R$dimen.slogan_text_shadow_x) * 1.0f, eab.a(R$dimen.slogan_text_shadow_y) * 1.0f, context.getColor(R$color.color_black_with_20_percent_transparency));
        }
    }

    public final String a() {
        return String.join("", this.m);
    }

    public final int b() {
        ArrayList<String> arrayList = this.m;
        return ((arrayList.size() - 1) * ((int) Math.ceil((double) this.f))) + ((arrayList.size() - 1) * ((int) Math.ceil((double) this.h))) + ((arrayList.size() - 1) * ((int) Math.ceil((double) this.g))) + ((int) Math.ceil((double) this.n.measureText(a())));
    }

    public final int c() {
        ArrayList<String> arrayList = this.m;
        int size = ((arrayList.size() - 1) * ((int) Math.ceil((double) this.e))) + ((arrayList.size() - 1) * ((int) Math.ceil((double) this.p))) + ((arrayList.size() - 1) * ((int) Math.ceil((double) this.o))) + ((int) Math.ceil((double) this.n.measureText(a())));
        Bitmap bitmap = this.t;
        if (bitmap != null) {
            return size + bitmap.getWidth();
        }
        return size;
    }

    public final int d() {
        if (this.u == null) {
            this.u = this.n.getFontMetrics();
        }
        Paint.FontMetrics fontMetrics = this.u;
        return (int) Math.abs(fontMetrics.descent - fontMetrics.ascent);
    }

    public final int e() {
        float measureText = this.n.measureText(a());
        ArrayList<String> arrayList = this.m;
        float size = (this.f1744a * ((float) (arrayList.size() - 1))) + measureText;
        float f = this.b;
        return Math.round((this.c * ((float) (arrayList.size() - 1))) + (f * ((float) (arrayList.size() - 1))) + size);
    }

    public final int f(int i) {
        if (i < 0) {
            return 0;
        }
        return (int) this.n.measureText(this.m.get(i));
    }

    public final int g() {
        if (this.u == null) {
            this.u = this.n.getFontMetrics();
        }
        return (int) this.u.descent;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WatermarkTextHold{mDividerMarginLeft=");
        sb.append(this.f1744a);
        sb.append(", mDividerMarginRight=");
        sb.append(this.b);
        sb.append(", mDividerWidth=");
        sb.append(this.c);
        sb.append(", mDividerHeight=");
        sb.append(this.d);
        sb.append(", mHSDividerWidthTitle=");
        sb.append(this.e);
        sb.append(", mHSDividerWidthNormal=");
        sb.append(this.f);
        sb.append(", mHSDividerMarginLeftTitle=");
        sb.append(this.o);
        sb.append(", mHSDividerMarginRightTitle=");
        sb.append(this.p);
        sb.append(", mHSDividerMarginLeftNormal=");
        sb.append(this.g);
        sb.append(", mHSDividerMarginRightNormal=");
        sb.append(this.h);
        sb.append(", mHSDividerHeightTitle=");
        sb.append(this.i);
        sb.append(", mHSDividerHeightNormal=");
        sb.append(this.j);
        sb.append(", mHSImageLogoHeight=");
        sb.append(this.k);
        sb.append(", mHSDividerOffsetYTitle=");
        sb.append(this.l);
        sb.append(", mContentList=");
        sb.append(this.m);
        sb.append(", mPaint=");
        sb.append(this.n);
        sb.append(", mFontMetrics=");
        sb.append(this.u);
        sb.append(", mbPro=");
        sb.append(this.q);
        sb.append(", mBitmap=");
        sb.append(this.s);
        sb.append(", mIsHSWatermark=");
        sb.append(this.r);
        sb.append(", mHSImageLogo=");
        return lg2.b(sb, this.t, '}');
    }
}
