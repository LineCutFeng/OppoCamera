package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import com.oplus.gallery.framework.abilities.graphiceditor.R$color;
import com.oplus.gallery.framework.abilities.graphiceditor.R$dimen;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPosition;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkTextSize;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RealmeNormalDeviceDrawConfig.kt */
/* loaded from: classes9.dex */
public final class igi extends eld {
    public final String B;

    /* compiled from: RealmeNormalDeviceDrawConfig.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f5488a;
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
            f5488a = iArr;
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
    public igi(Context context, jsn jsn, float f, float f2, float f3, w5f w5f) {
        super(context, jsn, f, f2, f3, w5f);
        float f4;
        float f5;
        float f6;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jsn, "watermarkInfo");
        Intrinsics.checkNotNullParameter(w5f, "phoneInfo");
        this.B = "";
        this.u = 0.0f;
        this.v = 0.0f;
        TextPaint textPaint = new TextPaint();
        nwn nwn = this.b.b;
        boolean z = true;
        if (nwn != null) {
            int i = a.b[nwn.e.ordinal()];
            if (i == 1) {
                f4 = B(R$dimen.graphiceditorability_custom_phone_model_size_small_realme);
            } else if (i == 2) {
                f4 = B(R$dimen.graphiceditorability_custom_phone_model_size_default_realme);
            } else if (i == 3) {
                f4 = B(R$dimen.graphiceditorability_custom_phone_model_size_large_realme);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            f4 = B(R$dimen.graphiceditorability_custom_phone_model_size_default_realme);
        }
        textPaint.setTextSize(f4);
        textPaint.setColor(-1);
        textPaint.setFlags(1);
        textPaint.setLetterSpacing(0.03f);
        textPaint.setTypeface((Typeface) c2n.g.getValue());
        textPaint.setShadowLayer(f(R$dimen.graphiceditorability_watermark_text_shadow_radio), 0.0f, f(R$dimen.graphiceditorability_watermark_text_shadow_y_offset_big), this.f10013a.getResources().getColor(R$color.graphiceditorability_hassel_device_split_shadow_color, null));
        Intrinsics.checkNotNullParameter(textPaint, "<set-?>");
        this.q = textPaint;
        String k = k();
        this.B = k;
        l().getTextBounds(k, 0, k.length(), new Rect());
        a();
        StaticLayout x = so1.x(k, l());
        Intrinsics.checkNotNullParameter(x, "<set-?>");
        this.s = x;
        if (m().getWidth() != 0) {
            m().getWidth();
        }
        String y = y();
        Intrinsics.checkNotNullParameter(y, "<set-?>");
        this.h = y;
        if (!(this.k.length() != 0 ? false : z)) {
            k().length();
        }
        this.x = (float) Math.ceil((double) Layout.getDesiredWidth(this.h, this.l));
        this.y = z();
        so1.w(this);
        RectF rectF = new RectF();
        rectF.left = 0.0f;
        rectF.right = this.d + 0.0f;
        nwn nwn2 = this.b.b;
        if (nwn2 != null) {
            int i2 = a.f5488a[nwn2.f.ordinal()];
            float f7 = this.e;
            WatermarkTextSize watermarkTextSize = nwn2.e;
            switch (i2) {
                case 1:
                case 2:
                    if (this.z == 0) {
                        f5 = f(R$dimen.graphiceditorability_logo_left_top_margin_top);
                    } else {
                        f5 = p(watermarkTextSize);
                    }
                    rectF.top = f5;
                    rectF.bottom = A() + f5;
                    break;
                case 3:
                case 4:
                    if (this.z == 0) {
                        f6 = f(R$dimen.graphiceditorability_logo_left_top_margin_top);
                    } else {
                        f6 = p(watermarkTextSize);
                    }
                    float f8 = f7 - f6;
                    rectF.bottom = f8;
                    rectF.top = f8 - A();
                    break;
                case 5:
                    float p = f7 - p(watermarkTextSize);
                    rectF.bottom = p;
                    rectF.top = p - A();
                    break;
                case 6:
                    float f9 = f(R$dimen.graphiceditorability_total_center_offset) + ((f7 - A()) / ((float) 2));
                    rectF.top = f9;
                    rectF.bottom = A() + f9;
                    break;
            }
        } else {
            kg8.o("NormalDeviceBaseDrawConfig", "[calculateCaptureBmpRect] params is null.", null);
            rectF = new RectF();
        }
        Intrinsics.checkNotNullParameter(rectF, "<set-?>");
        this.A = rectF;
    }

    public final float A() {
        float f;
        int i;
        float f2;
        int i2;
        boolean z;
        boolean z2;
        nwn nwn = this.b.b;
        if (nwn != null) {
            boolean z3 = true;
            switch (a.f5488a[nwn.f.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                    if (k().length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z || this.z != 0) {
                        if (k().length() != 0) {
                            z3 = false;
                        }
                        if (z3) {
                            i2 = t().getHeight();
                            f = (float) i2;
                            return f;
                        } else if (this.z == 0) {
                            f2 = f(R$dimen.graphiceditorability_phone_model_logo_margin) + this.v;
                            i = m().getHeight();
                            return f2 + ((float) i);
                        } else {
                            f = ((float) (t().getHeight() + m().getHeight())) + f(R$dimen.graphiceditorability_phone_model_margin_custom_info);
                            return f;
                        }
                    }
                    break;
                case 5:
                case 6:
                    if (k().length() == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2 || this.z != 0) {
                        if (k().length() != 0) {
                            z3 = false;
                        }
                        if (z3) {
                            i2 = t().getHeight();
                            f = (float) i2;
                            return f;
                        } else if (this.z == 0) {
                            f2 = f(R$dimen.graphiceditorability_phone_model_logo_margin) + this.v;
                            i = m().getHeight();
                            return f2 + ((float) i);
                        } else {
                            return f(R$dimen.graphiceditorability_second_lin_phone_model_center_margin) + f(R$dimen.graphiceditorability_phone_model_logo_margin) + this.v + ((float) m().getHeight()) + ((float) t().getHeight());
                        }
                    }
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } else {
            kg8.o("NormalDeviceBaseDrawConfig", "[calculateCaptureBmpHeight] params is null.", null);
        }
        return 0.0f;
    }

    public final float B(int i) {
        return this.f10013a.getResources().getDimension(i) * this.c;
    }

    @Override // com.oplus.aiunit.vision.so1
    public final float b() {
        float f;
        float f2;
        boolean z;
        float f3;
        float f4;
        nwn nwn = this.b.b;
        if (nwn != null) {
            switch (a.f5488a[nwn.f.ordinal()]) {
                case 1:
                case 3:
                    return n();
                case 2:
                case 4:
                    if (k().length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        f4 = this.A.width();
                        f3 = f(R$dimen.graphiceditorability_logo_safe_area_margin);
                    } else {
                        f4 = g();
                        f3 = f(R$dimen.graphiceditorability_phone_model_logo_margin);
                    }
                    f2 = f4 - f3;
                    f = this.y;
                    break;
                case 5:
                case 6:
                    f2 = (this.A.width() - this.y) / ((float) 2);
                    f = f(R$dimen.graphiceditorability_custom_text_center_offset);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            return f2 - f;
        }
        kg8.o("NormalDeviceBaseDrawConfig", "[getCustomInfoX] params is null.", null);
        return 0.0f;
    }

    @Override // com.oplus.aiunit.vision.so1
    public final float c() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        nwn nwn = this.b.b;
        if (nwn != null) {
            int i = a.f5488a[nwn.f.ordinal()];
            TextPaint textPaint = this.l;
            boolean z = true;
            switch (i) {
                case 1:
                case 2:
                    if (k().length() != 0) {
                        z = false;
                    }
                    if (z) {
                        f4 = this.A.top + ((float) t().getHeight());
                        f3 = textPaint.descent();
                        return f4 - f3;
                    }
                    f2 = f(R$dimen.graphiceditorability_phone_model_margin_custom_info) + this.A.top + ((float) m().getHeight()) + ((float) t().getHeight());
                    f = textPaint.descent();
                    return f2 - f;
                case 3:
                case 4:
                    if (k().length() != 0) {
                        z = false;
                    }
                    if (z) {
                        f4 = this.A.top + ((float) t().getHeight());
                        f3 = textPaint.descent();
                        return f4 - f3;
                    }
                    f2 = f(R$dimen.graphiceditorability_phone_model_margin_custom_info) + this.A.top + ((float) m().getHeight()) + ((float) t().getHeight());
                    f = textPaint.descent();
                    return f2 - f;
                case 5:
                case 6:
                    float f6 = f(R$dimen.graphiceditorability_text_center_offset);
                    if (k().length() != 0) {
                        z = false;
                    }
                    if (z) {
                        f5 = f(R$dimen.graphiceditorability_custom_info_center_offset) + (this.A.bottom - textPaint.descent());
                    } else {
                        f5 = ((f(R$dimen.graphiceditorability_phone_model_margin_custom_info_center) + ((f(R$dimen.graphiceditorability_phone_model_logo_center_margin) + (this.A.top + this.v)) + ((float) m().getHeight()))) + ((float) t().getHeight())) - textPaint.descent();
                    }
                    return f6 + f5;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } else {
            kg8.o("NormalDeviceBaseDrawConfig", "[getCustomInfoY] params is null.", null);
            return 0.0f;
        }
    }

    @Override // com.oplus.aiunit.vision.so1
    public final float f(int i) {
        return super.f(i) * 3.0f;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0040, code lost:
        if (r4 != false) goto L_0x0042;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0042, code lost:
        r3 = r3 - r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0061, code lost:
        if (r4 != false) goto L_0x0042;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0064, code lost:
        r3 = r3 - r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0066, code lost:
        return r3 - r10;
     */
    @Override // com.oplus.aiunit.vision.so1
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final float j() {
        /*
            r11 = this;
            int r0 = com.oplus.gallery.framework.abilities.graphiceditor.R$dimen.graphiceditorability_logo_safe_area_margin
            float r0 = r11.f(r0)
            r1 = 2
            float r2 = (float) r1
            float r0 = r0 * r2
            float r3 = r11.d
            float r3 = r3 - r0
            com.oplus.aiunit.vision.jsn r0 = r11.b
            com.oplus.aiunit.vision.nwn r0 = r0.b
            if (r0 == 0) goto L_0x0067
            int[] r4 = com.oplus.aiunit.vision.igi.a.f5488a
            com.oplus.gallery.framework.abilities.watermark.file.WatermarkPosition r0 = r0.f
            int r0 = r0.ordinal()
            r0 = r4[r0]
            r4 = 1
            r5 = 0
            java.lang.String r6 = r11.j
            r7 = 3
            float r8 = r11.o
            float r9 = r11.n
            float r10 = r11.p
            switch(r0) {
                case 1: goto L_0x0044;
                case 2: goto L_0x0044;
                case 3: goto L_0x0044;
                case 4: goto L_0x0044;
                case 5: goto L_0x0030;
                case 6: goto L_0x0030;
                default: goto L_0x002a;
            }
        L_0x002a:
            kotlin.NoWhenBranchMatchedException r11 = new kotlin.NoWhenBranchMatchedException
            r11.<init>()
            throw r11
        L_0x0030:
            int r11 = r11.z
            if (r11 != r7) goto L_0x0036
            float r3 = r3 - r9
            goto L_0x0053
        L_0x0036:
            if (r11 != r1) goto L_0x0066
            int r11 = r6.length()
            if (r11 != 0) goto L_0x003f
            goto L_0x0040
        L_0x003f:
            r4 = r5
        L_0x0040:
            if (r4 == 0) goto L_0x0064
        L_0x0042:
            float r3 = r3 - r8
            goto L_0x0065
        L_0x0044:
            float r0 = r11.u
            float r3 = r3 - r0
            int r0 = com.oplus.gallery.framework.abilities.graphiceditor.R$dimen.graphiceditorability_phone_model_logo_margin
            float r0 = r11.f(r0)
            float r3 = r3 - r0
            int r11 = r11.z
            if (r11 != r7) goto L_0x0057
            float r3 = r3 - r9
        L_0x0053:
            float r3 = r3 - r8
            float r2 = r2 * r10
            float r3 = r3 - r2
            goto L_0x0066
        L_0x0057:
            if (r11 != r1) goto L_0x0066
            int r11 = r6.length()
            if (r11 != 0) goto L_0x0060
            goto L_0x0061
        L_0x0060:
            r4 = r5
        L_0x0061:
            if (r4 == 0) goto L_0x0064
            goto L_0x0042
        L_0x0064:
            float r3 = r3 - r9
        L_0x0065:
            float r3 = r3 - r10
        L_0x0066:
            return r3
        L_0x0067:
            r11 = 0
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.igi.j():float");
    }

    @Override // com.oplus.aiunit.vision.so1
    public final float n() {
        boolean z;
        float f;
        nwn nwn = this.b.b;
        if (nwn != null) {
            switch (a.f5488a[nwn.f.ordinal()]) {
                case 1:
                case 3:
                    if (k().length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        f = f(R$dimen.graphiceditorability_logo_safe_area_margin);
                    } else {
                        f = f(R$dimen.graphiceditorability_logo_safe_area_margin) + f(R$dimen.graphiceditorability_phone_model_logo_margin) + this.u;
                    }
                    return f - f(R$dimen.graphiceditorability_left_phone_model_offset);
                case 2:
                case 4:
                    float width = (((this.A.width() - this.u) - f(R$dimen.graphiceditorability_phone_model_logo_margin)) - ((float) m().getWidth())) - f(R$dimen.graphiceditorability_logo_safe_area_margin);
                    int i = R$dimen.graphiceditorability_text_center_offset;
                    return (f(i) + width) - f(i);
                case 5:
                case 6:
                    return (this.A.width() - ((float) m().getWidth())) / ((float) 2);
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } else {
            kg8.o("RealmeNormalDeviceDrawConfig", "[getPhoneModelX] params is null.", null);
            return 0.0f;
        }
    }

    @Override // com.oplus.aiunit.vision.so1
    public final float o() {
        float f;
        float f2;
        nwn nwn = this.b.b;
        if (nwn != null) {
            switch (a.f5488a[nwn.f.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                    if (this.z == 0) {
                        RectF rectF = this.A;
                        f2 = ((rectF.height() + ((float) m().getHeight())) / ((float) 2)) + rectF.top;
                        f = l().descent();
                    } else {
                        f2 = this.A.top + ((float) m().getHeight());
                        f = l().descent();
                    }
                    return f2 - f;
                case 5:
                case 6:
                    return ((f(R$dimen.graphiceditorability_phone_model_logo_center_margin) + this.A.top) + ((float) m().getHeight())) - l().descent();
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } else {
            kg8.o("RealmeNormalDeviceDrawConfig", "[getPhoneModelY] params is null.", null);
            return 0.0f;
        }
    }

    @Override // com.oplus.aiunit.vision.so1
    public final float s() {
        nwn nwn = this.b.b;
        if (nwn == null) {
            return 0.0f;
        }
        boolean z = true;
        switch (a.f5488a[nwn.f.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                if (k().length() != 0) {
                    z = false;
                }
                if (z) {
                    return this.A.centerY() - (f(R$dimen.graphiceditorability_watermark_normal_split_height) / ((float) 2));
                }
                int i = R$dimen.graphiceditorability_watermark_normal_split_height;
                return (this.A.bottom - ((((float) t().getHeight()) - f(i)) / 2.0f)) - f(i);
            case 5:
            case 6:
                int i2 = R$dimen.graphiceditorability_watermark_normal_split_height;
                float height = (this.A.bottom - ((((float) t().getHeight()) - f(i2)) / 2.0f)) - f(i2);
                if (k().length() != 0) {
                    z = false;
                }
                if (z) {
                    return f(R$dimen.graphiceditorability_split_line_center_offset) + height;
                }
                return height - f(R$dimen.graphiceditorability_second_lin_split_start_y_offset);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
