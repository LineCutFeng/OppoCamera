package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import com.oplus.gallery.framework.abilities.graphiceditor.R$color;
import com.oplus.gallery.framework.abilities.graphiceditor.R$dimen;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PrivacyWatermarkDrawConfig.kt */
/* loaded from: classes9.dex */
public class w3i extends so1 {
    public final float B;
    public final float C = f(R$dimen.graphiceditorability_privacy_watermark_text_margin);
    public final float D = f(R$dimen.graphiceditorability_privacy_watermark_text_margin_top);
    public final String E;
    public final TextPaint F;
    public final TextPaint G;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w3i(Context context, jsn jsn, float f, float f2, float f3) {
        super(context, jsn, f, f2, f3);
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jsn, "watermarkInfo");
        int i = R$dimen.graphiceditorability_privacy_watermark_paint_text_size;
        this.B = f(i);
        c4i c4i = jsn.f;
        if (c4i != null) {
            str = c4i.b;
        } else {
            str = null;
        }
        this.E = str;
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(f(i));
        textPaint.setColor(this.f10013a.getResources().getColor(R$color.graphiceditorability_privacy_watermark_text_paint_color, null));
        textPaint.setStyle(Paint.Style.FILL);
        textPaint.setFlags(1);
        Lazy lazy = c2n.g;
        textPaint.setTypeface((Typeface) lazy.getValue());
        int i2 = R$dimen.graphiceditorability_privacy_watermark_paint_shadow_y;
        textPaint.setShadowLayer(0.0f, 0.0f, f(i2), Color.argb(0.4f, 255.0f, 255.0f, 255.0f));
        this.F = textPaint;
        TextPaint textPaint2 = new TextPaint();
        textPaint2.setTextSize(f(i));
        textPaint2.setStyle(Paint.Style.FILL_AND_STROKE);
        textPaint2.setStrokeJoin(Paint.Join.ROUND);
        textPaint2.setColor(this.f10013a.getResources().getColor(R$color.graphiceditorability_privacy_watermark_text_paint_stroke_color, null));
        textPaint2.setStrokeWidth(f(R$dimen.graphiceditorability_privacy_watermark_paint_stroke_width));
        textPaint2.setFlags(1);
        textPaint2.setTypeface((Typeface) lazy.getValue());
        textPaint2.setShadowLayer(0.0f, 0.0f, f(i2), Color.argb(0.4f, 255.0f, 255.0f, 255.0f));
        this.G = textPaint2;
        RectF rectF = new RectF();
        rectF.left = 0.0f;
        rectF.right = f2;
        rectF.top = f(R$dimen.graphiceditorability_logo_left_top_margin_top);
        rectF.bottom = f3;
        Intrinsics.checkNotNullParameter(rectF, "<set-?>");
        this.A = rectF;
    }

    public final float A() {
        return (float) Math.hypot((double) this.A.width(), (double) this.A.height());
    }
}
