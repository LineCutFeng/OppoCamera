package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import androidx.core.view.ViewCompat;
import com.oplus.gallery.framework.abilities.graphiceditor.R$dimen;
import com.oplus.gallery.framework.abilities.graphiceditor.R$drawable;
import com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: FrameWatermarkDrawEngineImpl.kt */
@SourceDebugExtension({"SMAP\nFrameWatermarkDrawEngineImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FrameWatermarkDrawEngineImpl.kt\ncom/oplus/gallery/framework/abilities/watermark/processor/hassel/FrameWatermarkDrawEngineImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,294:1\n1#2:295\n*E\n"})
/* loaded from: classes9.dex */
public class sb8 extends ub8 {
    public final PointF d = new PointF();
    public final PointF e = new PointF();
    public final PointF f = new PointF();
    public final PointF g = new PointF();
    public final TextPaint h = new TextPaint();
    public final TextPaint i = new TextPaint();
    public final TextPaint j = new TextPaint();
    public Drawable k;
    public Drawable l;

    @Override // com.oplus.aiunit.vision.cqa
    public void b(jsn jsn, float f, Canvas canvas, int i, int i2) {
        String str;
        pjk pjk;
        Boolean bool;
        pjk pjk2;
        TextPaint textPaint;
        Boolean bool2;
        rpn rpn;
        Boolean bool3;
        String str2;
        boolean z;
        String a2;
        float f2;
        Intrinsics.checkNotNullParameter(jsn, "watermarkInfo");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.f10738a = getWatermarkHeight(d(), f);
        TextPaint textPaint2 = this.h;
        textPaint2.reset();
        textPaint2.setFlags(1);
        textPaint2.setLetterSpacing(0.052f);
        textPaint2.setColor(ViewCompat.MEASURED_STATE_MASK);
        textPaint2.setTextSize(d().getResources().getFloat(R$dimen.graphiceditorability_hassel_phone_model_text_size) * f);
        textPaint2.setTypeface(c2n.a("'wght' 1000"));
        TextPaint textPaint3 = this.i;
        textPaint3.reset();
        textPaint3.setFlags(1);
        textPaint3.setLetterSpacing(0.052f);
        textPaint3.setColor(ViewCompat.MEASURED_STATE_MASK);
        Resources resources = d().getResources();
        int i3 = R$dimen.graphiceditorability_hassel_premium_edition_text_size;
        textPaint3.setTextSize(resources.getFloat(i3) * f);
        textPaint3.setTypeface((Typeface) c2n.g.getValue());
        TextPaint textPaint4 = this.j;
        textPaint4.reset();
        textPaint4.setFlags(1);
        textPaint4.setLetterSpacing(0.02f);
        textPaint4.setColor(ViewCompat.MEASURED_STATE_MASK);
        textPaint4.setAlpha(179);
        textPaint4.setTextSize(d().getResources().getFloat(R$dimen.graphiceditorability_hassel_shoot_info_text_size) * f);
        textPaint4.setTypeface(c2n.a("'wght' 1000"));
        opn opn = jsn.e;
        if (opn != null) {
            str = opn.b;
        } else {
            str = null;
        }
        if (opn != null) {
            pjk = opn.e;
        } else {
            pjk = null;
        }
        rpn rpn2 = jsn.f6031a;
        if (rpn2 != null) {
            bool = Boolean.valueOf(rpn2.f9571a);
        } else {
            bool = null;
        }
        Boolean bool4 = Boolean.TRUE;
        if (!Intrinsics.areEqual(bool, bool4)) {
            textPaint2.setLetterSpacing(0.05f);
            textPaint2.setTextSize(d().getResources().getFloat(R$dimen.graphiceditorability_frame_phone_model_text_size) * f);
            textPaint4.setLetterSpacing(0.03f);
            textPaint4.setTextSize(d().getResources().getFloat(R$dimen.graphiceditorability_frame_shoot_info_text_size) * f);
        }
        if (str != null) {
            boolean z2 = StringsKt__StringsKt.contains$default(str, BaseDrawConfig.PREMIUM_EDITION_TEXT, false, 2, (Object) null);
            PointF pointF = this.d;
            rpn = rpn2;
            if (z2) {
                bool3 = bool;
                String str3 = StringsKt__StringsJVMKt.replace$default(str, BaseDrawConfig.PREMIUM_EDITION_TEXT, "", false, 4, (Object) null);
                Rect rect = new Rect();
                bool2 = bool4;
                Rect rect2 = new Rect();
                textPaint = textPaint4;
                pjk2 = pjk;
                textPaint2.getTextBounds(str3, 0, str3.length(), rect);
                textPaint3.getTextBounds(BaseDrawConfig.PREMIUM_EDITION_TEXT, 0, 15, rect2);
                int height = rect.height();
                int height2 = rect2.height();
                float f3 = d().getResources().getFloat(R$dimen.graphiceditorability_hassel_phone_model_margin_left) * f;
                float f4 = d().getResources().getFloat(R$dimen.graphiceditorability_hassel_line_spacing) * f;
                float f5 = this.f10738a - ((float) height);
                float f6 = (float) height2;
                float f7 = (float) 2;
                float f8 = d().getResources().getDisplayMetrics().density * f7;
                textPaint2.setTextSize(d().getResources().getFloat(R$dimen.graphiceditorability_hassel_premium_phone_model_text_size) * f);
                textPaint3.setTextSize(d().getResources().getFloat(i3) * f);
                pointF.x = f3;
                float f9 = ((float) i2) - (((f5 - f6) - f4) / f7);
                pointF.y = ((f9 - f6) - f4) - f8;
                PointF pointF2 = this.e;
                pointF2.x = f3;
                pointF2.y = f9 - f8;
                canvas.drawText(str3, pointF.x, pointF.y, textPaint2);
                canvas.drawText(BaseDrawConfig.PREMIUM_EDITION_TEXT, pointF2.x, pointF2.y, textPaint3);
                str2 = "FrameWatermarkDrawEngineImpl";
                kg8.e(str2, "[drawDeviceName], photoModelStartPoint: " + pointF + " , premiumEditionStartPoint: " + pointF2 + ' ', null);
            } else {
                textPaint = textPaint4;
                pjk2 = pjk;
                bool3 = bool;
                bool2 = bool4;
                str2 = "FrameWatermarkDrawEngineImpl";
                Rect rect3 = new Rect();
                textPaint2.getTextBounds(str, 0, str.length(), rect3);
                int height3 = rect3.height();
                float f10 = d().getResources().getFloat(R$dimen.graphiceditorability_hassel_phone_model_margin_left) * f;
                pointF.x = f10;
                float f11 = (((float) i2) - ((this.f10738a - ((float) height3)) / ((float) 2))) - 4.0f;
                pointF.y = f11;
                canvas.drawText(str, f10, f11, textPaint2);
                kg8.e(str2, "[drawDeviceName], photoModelStartPoint: " + pointF + ' ', null);
            }
        } else {
            rpn = rpn2;
            textPaint = textPaint4;
            pjk2 = pjk;
            bool3 = bool;
            bool2 = bool4;
            str2 = "FrameWatermarkDrawEngineImpl";
        }
        PointF pointF3 = this.f;
        PointF pointF4 = this.g;
        if (!(pjk2 == null || (a2 = pjk2.a()) == null)) {
            Rect rect4 = new Rect();
            textPaint.getTextBounds(a2, 0, a2.length(), rect4);
            float width = (float) rect4.width();
            float height4 = (float) rect4.height();
            float f12 = d().getResources().getFloat(R$dimen.graphiceditorability_hassel_logo_default_width) * f;
            float f13 = d().getResources().getFloat(R$dimen.graphiceditorability_hassel_logo_default_height) * f;
            float f14 = d().getResources().getFloat(R$dimen.graphiceditorability_hassel_line_spacing) * f;
            float f15 = d().getResources().getFloat(R$dimen.graphiceditorability_hassel_shoot_info_margin_end) * f;
            if (Intrinsics.areEqual(bool3, bool2)) {
                f2 = ((this.f10738a - height4) - f13) - f14;
            } else {
                f2 = this.f10738a - height4;
            }
            float f16 = (float) 2;
            float f17 = f2 / f16;
            float f18 = d().getResources().getDisplayMetrics().density * f16;
            float f19 = ((float) i) - f15;
            float f20 = f19 - width;
            pointF4.x = f20;
            float f21 = ((float) i2) - f17;
            float f22 = f21 - f18;
            pointF4.y = f22;
            canvas.drawText(a2, f20, f22, textPaint);
            kg8.e(str2, "[drawShootingInfo], shootInfoStartPoint: " + pointF4 + ' ', null);
            pointF3.x = f19 - f12;
            pointF3.y = (((f21 - height4) - f14) - f13) - f18;
            kg8.e(str2, "[calculateLogoStartPoint], hasselLogoStartPoint: " + pointF3 + ' ', null);
        }
        if (rpn == null || !rpn.f9571a) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if (this.k == null) {
                this.k = d().getDrawable(R$drawable.ic_watermark_hasselblad_logo);
            }
            float f23 = d().getResources().getFloat(R$dimen.graphiceditorability_hassel_logo_default_width) * f;
            float f24 = d().getResources().getFloat(R$dimen.graphiceditorability_hassel_logo_default_height) * f;
            float f25 = pointF3.x;
            float f26 = pointF3.y;
            Drawable drawable = this.k;
            if (drawable != null) {
                drawable.setBounds((int) f25, (int) f26, (int) (f25 + f23), (int) (f26 + f24));
            }
            Drawable drawable2 = this.k;
            if (drawable2 != null) {
                drawable2.draw(canvas);
            }
            if (this.l == null) {
                this.l = d().getDrawable(R$drawable.ic_watermark_orange_round);
            }
            float f27 = d().getResources().getFloat(R$dimen.graphiceditorability_hassel_round_default_width) * f;
            float f28 = (pointF4.x - (d().getResources().getFloat(R$dimen.graphiceditorability_hassel_round_margin_right) * f)) - f27;
            float f29 = (pointF4.y - f27) + (d().getResources().getFloat(R$dimen.graphiceditorability_hassel_round_padding) * f);
            Drawable drawable3 = this.l;
            if (drawable3 != null) {
                drawable3.setBounds((int) f28, (int) f29, (int) (f28 + f27), (int) (f29 + f27));
            }
            Drawable drawable4 = this.l;
            if (drawable4 != null) {
                drawable4.draw(canvas);
                return;
            }
            return;
        }
        if (this.l == null) {
            this.l = d().getDrawable(R$drawable.ic_watermark_black_round);
        }
        float f30 = d().getResources().getFloat(R$dimen.graphiceditorability_hassel_round_default_width) * f;
        float f31 = (pointF4.x - (d().getResources().getFloat(R$dimen.graphiceditorability_frame_round_margin_right) * f)) - f30;
        float f32 = (pointF4.y - f30) + (d().getResources().getFloat(R$dimen.graphiceditorability_frame_round_padding) * f);
        Drawable drawable5 = this.l;
        if (drawable5 != null) {
            drawable5.setBounds((int) f31, (int) f32, (int) (f31 + f30), (int) (f32 + f30));
        }
        Drawable drawable6 = this.l;
        if (drawable6 != null) {
            drawable6.draw(canvas);
        }
    }

    @Override // com.oplus.aiunit.vision.cqa
    public final float getWatermarkHeight(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getFloat(R$dimen.graphiceditorability_hassel_watermark_height) * f;
    }

    @Override // com.oplus.aiunit.vision.cqa
    public final float getWatermarkRealScale(float f, float f2) {
        if (f2 >= f) {
            return (f / 1080.0f) * 0.6f * 3.0f;
        }
        return (f2 / 1080.0f) * 0.6f * 3.0f;
    }
}
