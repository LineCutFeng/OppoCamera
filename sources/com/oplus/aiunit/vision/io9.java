package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import com.oplus.gallery.framework.abilities.graphiceditor.R$color;
import com.oplus.gallery.framework.abilities.graphiceditor.R$dimen;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPosition;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkTextSize;
import com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: HasselDeviceDrawConfig.kt */
/* loaded from: classes9.dex */
public final class io9 extends so1 {

    /* compiled from: HasselDeviceDrawConfig.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f5573a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[WatermarkPosition.values().length];
            try {
                iArr[WatermarkPosition.LEFT_TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WatermarkPosition.RIGHT_TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WatermarkPosition.LEFT_BOTTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WatermarkPosition.RIGHT_BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WatermarkPosition.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[WatermarkPosition.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f5573a = iArr;
            int[] iArr2 = new int[WatermarkTextSize.values().length];
            try {
                iArr2[WatermarkTextSize.SMALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[WatermarkTextSize.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[WatermarkTextSize.LARGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            b = iArr2;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public io9(Context context, jsn jsn, float f, float f2, float f3) {
        super(context, jsn, f, f2, f3);
        float f4;
        float f5;
        float f6;
        float f7;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jsn, "watermarkInfo");
        nwn nwn = this.b.b;
        boolean z = true;
        if (nwn != null) {
            int i = a.b[nwn.e.ordinal()];
            if (i == 1) {
                f4 = f(R$dimen.graphiceditorability_hassel_device_logo_width_small);
            } else if (i == 2) {
                f4 = f(R$dimen.graphiceditorability_hassel_device_logo_width_medium);
            } else if (i == 3) {
                f4 = f(R$dimen.graphiceditorability_hassel_device_logo_width_large);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            f4 = 0.0f;
        }
        this.u = f4;
        nwn nwn2 = this.b.b;
        if (nwn2 != null) {
            int i2 = a.b[nwn2.e.ordinal()];
            if (i2 == 1) {
                f5 = f(R$dimen.graphiceditorability_hassel_device_logo_height_small);
            } else if (i2 == 2) {
                f5 = f(R$dimen.graphiceditorability_hassel_device_logo_height_medium);
            } else if (i2 == 3) {
                f5 = f(R$dimen.graphiceditorability_hassel_device_logo_height_large);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            f5 = 0.0f;
        }
        this.v = f5;
        int i3 = R$dimen.graphiceditorability_hassel_device_first_line_split_size;
        float f8 = f(i3);
        Paint paint = new Paint();
        paint.setStrokeWidth(f8);
        paint.setColor(-1);
        paint.setFlags(1);
        paint.setStyle(Paint.Style.FILL);
        int i4 = R$dimen.graphiceditorability_watermark_text_shadow_radio;
        float f9 = f(i4);
        int i5 = R$dimen.graphiceditorability_watermark_text_shadow_y_offset_small;
        float f10 = f(i5);
        Resources resources = this.f10013a.getResources();
        int i6 = R$color.graphiceditorability_hassel_device_split_shadow_color;
        paint.setShadowLayer(f9, 0.0f, f10, resources.getColor(i6, null));
        Intrinsics.checkNotNullParameter(paint, "<set-?>");
        this.r = paint;
        TextPaint textPaint = new TextPaint();
        nwn nwn3 = this.b.b;
        if (nwn3 != null) {
            int i7 = a.b[nwn3.e.ordinal()];
            if (i7 == 1) {
                f6 = f(R$dimen.graphiceditorability_hassel_device_phone_model_size_small);
            } else if (i7 == 2) {
                f6 = f(R$dimen.graphiceditorability_hassel_device_phone_model_size_medium);
            } else if (i7 == 3) {
                f6 = f(R$dimen.graphiceditorability_hassel_device_phone_model_size_large);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            f6 = f(R$dimen.graphiceditorability_hassel_device_phone_model_size_medium);
        }
        textPaint.setTextSize(f6);
        textPaint.setColor(-1);
        textPaint.setFlags(1);
        textPaint.setTypeface((Typeface) c2n.h.getValue());
        if (Float.compare(this.d / this.e, 0.75f) == 0) {
            textPaint.setLetterSpacing(0.13f);
        } else {
            textPaint.setLetterSpacing(0.175f);
        }
        textPaint.setShadowLayer(f(i4), 0.0f, f(i5), this.f10013a.getResources().getColor(i6, null));
        Intrinsics.checkNotNullParameter(textPaint, "<set-?>");
        this.q = textPaint;
        StaticLayout x = so1.x(StringsKt__StringsJVMKt.replace$default(k(), BaseDrawConfig.PREMIUM_EDITION_TEXT, "", false, 4, (Object) null), l());
        Intrinsics.checkNotNullParameter(x, "<set-?>");
        this.s = x;
        int width = m().getWidth();
        float f11 = f(R$dimen.graphiceditorability_hassel_device_first_line_split_margin_left);
        float f12 = f(R$dimen.graphiceditorability_hassel_device_first_line_split_margin_right);
        float f13 = f(i3);
        float f14 = this.u;
        this.w = k().length() <= 0 ? false : z ? f14 + ((float) width) + f13 + f11 + f12 : f14;
        String y = y();
        Intrinsics.checkNotNullParameter(y, "<set-?>");
        this.h = y;
        this.x = (float) Math.ceil((double) Layout.getDesiredWidth(y, this.l));
        this.y = z();
        so1.w(this);
        RectF rectF = new RectF();
        rectF.left = 0.0f;
        float f15 = this.d;
        rectF.right = 0.0f + f15;
        nwn nwn4 = this.b.b;
        if (nwn4 != null) {
            int i8 = a.f5573a[nwn4.f.ordinal()];
            float f16 = this.e;
            WatermarkTextSize watermarkTextSize = nwn4.e;
            switch (i8) {
                case 1:
                case 2:
                    float p = p(watermarkTextSize);
                    rectF.top = p;
                    rectF.bottom = A() + p;
                    break;
                case 3:
                case 4:
                    float p2 = f16 - p(watermarkTextSize);
                    rectF.bottom = p2;
                    rectF.top = p2 - A();
                    break;
                case 5:
                    if (Float.compare(f15 / f16, 0.75f) == 0) {
                        f7 = f(R$dimen.graphiceditorability_hassel_device_safe_area_margin_bottom_small);
                    } else {
                        f7 = f(R$dimen.graphiceditorability_hassel_device_safe_area_margin_bottom_large);
                    }
                    float f17 = f16 - f7;
                    rectF.bottom = f17;
                    rectF.top = f17 - A();
                    break;
                case 6:
                    float A = (f16 - A()) / ((float) 2);
                    rectF.top = A;
                    rectF.bottom = A() + A;
                    break;
            }
        } else {
            kg8.o("HasselDeviceDrawConfig", "[initRect] params is null.", null);
            rectF = new RectF();
        }
        Intrinsics.checkNotNullParameter(rectF, "<set-?>");
        this.A = rectF;
    }

    public final float A() {
        boolean z;
        float f;
        boolean z2 = true;
        if (k().length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f = (float) m().getHeight();
        } else {
            f = 0.0f;
        }
        if (v().length() != 0) {
            z2 = false;
        }
        if (z2) {
            return f;
        }
        return f + ((float) t().getHeight()) + f(R$dimen.graphiceditorability_phone_model_margin_custom_info);
    }

    @Override // com.oplus.aiunit.vision.so1
    public final float b() {
        nwn nwn = this.b.b;
        if (nwn != null) {
            switch (a.f5573a[nwn.f.ordinal()]) {
                case 1:
                case 3:
                    return f(R$dimen.graphiceditorability_hassel_device_logo_safe_area_margin_left);
                case 2:
                case 4:
                    return (this.A.width() - f(R$dimen.graphiceditorability_hassel_device_logo_safe_area_margin_right)) - this.y;
                case 5:
                case 6:
                    return ((this.A.width() - this.y) / ((float) 2)) - this.f10013a.getResources().getFloat(R$dimen.graphiceditorability_hassel_custom_info_offset_x);
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } else {
            kg8.o("HasselDeviceDrawConfig", "[getCustomInfoX] params is null.", null);
            return 0.0f;
        }
    }

    @Override // com.oplus.aiunit.vision.so1
    public final float c() {
        float f;
        float descent = this.A.bottom - this.l.descent();
        nwn nwn = this.b.b;
        Context context = this.f10013a;
        if (nwn != null) {
            int i = a.b[nwn.e.ordinal()];
            if (i == 1) {
                f = context.getResources().getFloat(R$dimen.graphiceditorability_hassel_custom_info_offset_y_small);
            } else if (i == 2) {
                f = context.getResources().getFloat(R$dimen.graphiceditorability_hassel_custom_info_offset_y_medium);
            } else if (i == 3) {
                f = context.getResources().getFloat(R$dimen.graphiceditorability_hassel_custom_info_offset_y_large);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            f = context.getResources().getFloat(R$dimen.graphiceditorability_hassel_custom_info_offset_y_medium);
        }
        return descent + f;
    }

    @Override // com.oplus.aiunit.vision.so1
    public final float d() {
        return f(R$dimen.graphiceditorability_hassel_device_first_line_split_margin_left) + n() + ((float) m().getWidth());
    }

    @Override // com.oplus.aiunit.vision.so1
    public final float e() {
        float f;
        float o = o() - f(R$dimen.graphiceditorability_hassel_device_first_line_split_height);
        nwn nwn = this.b.b;
        Context context = this.f10013a;
        if (nwn != null) {
            int i = a.b[nwn.e.ordinal()];
            if (i == 1) {
                f = context.getResources().getFloat(R$dimen.graphiceditorability_hassel_first_line_split_offset_y_small);
            } else if (i == 2) {
                f = context.getResources().getFloat(R$dimen.graphiceditorability_hassel_first_line_split_offset_y_medium);
            } else if (i == 3) {
                f = context.getResources().getFloat(R$dimen.graphiceditorability_hassel_first_line_split_offset_y_large);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            f = context.getResources().getFloat(R$dimen.graphiceditorability_hassel_first_line_split_offset_y_medium);
        }
        return o + f;
    }

    @Override // com.oplus.aiunit.vision.so1
    public final float g() {
        return (n() + this.w) - this.u;
    }

    @Override // com.oplus.aiunit.vision.so1
    public final float h() {
        float f;
        float o = o() - this.v;
        nwn nwn = this.b.b;
        Context context = this.f10013a;
        if (nwn != null) {
            int i = a.b[nwn.e.ordinal()];
            if (i == 1) {
                f = context.getResources().getFloat(R$dimen.graphiceditorability_hassel_logo_offset_y_small);
            } else if (i == 2) {
                f = context.getResources().getFloat(R$dimen.graphiceditorability_hassel_logo_offset_y_medium);
            } else if (i == 3) {
                f = context.getResources().getFloat(R$dimen.graphiceditorability_hassel_logo_offset_y_large);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            f = context.getResources().getFloat(R$dimen.graphiceditorability_hassel_logo_offset_y_medium);
        }
        return o + f;
    }

    @Override // com.oplus.aiunit.vision.so1
    public final float n() {
        nwn nwn = this.b.b;
        if (nwn != null) {
            int i = a.f5573a[nwn.f.ordinal()];
            Context context = this.f10013a;
            switch (i) {
                case 1:
                case 3:
                    return f(R$dimen.graphiceditorability_hassel_device_logo_safe_area_margin_left) - context.getResources().getFloat(R$dimen.graphiceditorability_hassel_phone_model_offset_x_left_position);
                case 2:
                case 4:
                    float f = f(R$dimen.graphiceditorability_hassel_device_logo_safe_area_margin_right);
                    return ((this.A.width() - f) - this.w) - context.getResources().getFloat(R$dimen.graphiceditorability_hassel_phone_model_offset_x_right_position);
                case 5:
                case 6:
                    return ((this.A.width() - this.w) / ((float) 2)) - context.getResources().getFloat(R$dimen.graphiceditorability_hassel_phone_model_offset_x_center_position);
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } else {
            kg8.o("HasselDeviceDrawConfig", "[getPhoneModelX] params is null.", null);
            return 0.0f;
        }
    }

    @Override // com.oplus.aiunit.vision.so1
    public final float o() {
        boolean z;
        float f;
        if (k().length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return this.A.top;
        }
        float height = (this.A.top + ((float) m().getHeight())) - this.l.descent();
        nwn nwn = this.b.b;
        Context context = this.f10013a;
        if (nwn != null) {
            int i = a.b[nwn.e.ordinal()];
            if (i == 1) {
                f = context.getResources().getFloat(R$dimen.graphiceditorability_hassel_phone_model_offset_y_small);
            } else if (i == 2) {
                f = context.getResources().getFloat(R$dimen.graphiceditorability_hassel_phone_model_offset_y_medium);
            } else if (i == 3) {
                f = context.getResources().getFloat(R$dimen.graphiceditorability_hassel_phone_model_offset_y_large);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            f = context.getResources().getFloat(R$dimen.graphiceditorability_hassel_phone_model_offset_y_medium);
        }
        return height - f;
    }

    @Override // com.oplus.aiunit.vision.so1
    public final float s() {
        return (this.A.bottom - ((float) (t().getHeight() / 2))) - (f(R$dimen.graphiceditorability_watermark_normal_split_height) / ((float) 2));
    }
}
