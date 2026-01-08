package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import com.oplus.gallery.framework.abilities.graphiceditor.R$color;
import com.oplus.gallery.framework.abilities.graphiceditor.R$dimen;
import com.oplus.gallery.framework.abilities.graphiceditor.R$string;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPosition;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkTextSize;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseDrawConfig.kt */
@SourceDebugExtension({"SMAP\nBaseDrawConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseDrawConfig.kt\ncom/oplus/gallery/framework/abilities/watermark/processor/BaseDrawConfig\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,546:1\n1#2:547\n*E\n"})
/* loaded from: classes9.dex */
public class so1 {
    public RectF A;

    /* renamed from: a  reason: collision with root package name */
    public final Context f10013a;
    public final jsn b;
    public final float c;
    public final float d;
    public final float e;
    public final w5f f;
    public final Lazy g;
    public String h;
    public final String i;
    public final String j;
    public final String k;
    public final TextPaint l;
    public final Lazy m;
    public final float n;
    public final float o;
    public final float p;
    public TextPaint q;
    public Paint r;
    public StaticLayout s;
    public StaticLayout t;
    public float u;
    public float v;
    public float w;
    public float x;
    public float y;
    public int z;

    /* compiled from: BaseDrawConfig.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f10014a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[WatermarkPosition.values().length];
            try {
                iArr[WatermarkPosition.LEFT_TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WatermarkPosition.LEFT_BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WatermarkPosition.BOTTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WatermarkPosition.CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WatermarkPosition.RIGHT_TOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[WatermarkPosition.RIGHT_BOTTOM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f10014a = iArr;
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

    /* compiled from: BaseDrawConfig.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ so1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(so1 so1) {
            super(0);
            this.this$0 = so1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String str;
            so1 so1 = this.this$0;
            jsn jsn = so1.b;
            nwn nwn = jsn.b;
            boolean z = true;
            String str2 = "";
            if (nwn != null && nwn.b) {
                opn opn = jsn.e;
                if (opn == null || !ssn.c(opn, so1.f10013a)) {
                    z = false;
                }
                if (z) {
                    str2 = this.this$0.f10013a.getResources().getString(R$string.graphiceditorability_watermark_device_oneplus);
                } else {
                    opn opn2 = this.this$0.b.e;
                    if (!(opn2 == null || (str = opn2.b) == null)) {
                        str2 = str;
                    }
                }
            }
            Intrinsics.checkNotNull(str2);
            return str2;
        }
    }

    /* compiled from: BaseDrawConfig.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Paint> {
        final /* synthetic */ so1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(so1 so1) {
            super(0);
            this.this$0 = so1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Paint invoke() {
            so1 so1 = this.this$0;
            float f = so1.f(R$dimen.graphiceditorability_watermark_split);
            Paint paint = new Paint();
            paint.setStrokeWidth(f);
            paint.setColor(-1);
            paint.setFlags(1);
            paint.setStyle(Paint.Style.FILL);
            paint.setShadowLayer(so1.f(R$dimen.graphiceditorability_watermark_text_shadow_radio), 0.0f, so1.f(R$dimen.graphiceditorability_watermark_text_shadow_y_offset_small), so1.f10013a.getResources().getColor(R$color.graphiceditorability_hassel_device_split_shadow_color, null));
            return paint;
        }
    }

    public so1(Context context, jsn jsn, float f, float f2, float f3, w5f w5f) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jsn, "watermarkInfo");
        Intrinsics.checkNotNullParameter(w5f, "phoneInfo");
        this.f10013a = context;
        this.b = jsn;
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = w5f;
        this.g = LazyKt.lazy(new b(this));
        nwn nwn = jsn.b;
        boolean z = false;
        boolean z2 = nwn != null && nwn.c;
        opn opn = jsn.e;
        String str3 = "";
        this.h = (!z2 || opn == null || (str2 = opn.c) == null) ? str3 : str2;
        if (nwn != null && nwn.d) {
            z = true;
        }
        String str4 = (!z || opn == null || (str4 = opn.d) == null) ? str3 : str4;
        this.i = str4;
        qpn qpn = jsn.c;
        if (!(qpn == null || (str = qpn.f9105a) == null)) {
            str3 = str;
        }
        this.j = str3;
        this.k = v();
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(a());
        textPaint.setColor(-1);
        textPaint.setFlags(1);
        textPaint.setLetterSpacing(0.007f);
        textPaint.setTypeface((Typeface) c2n.g.getValue());
        textPaint.setShadowLayer(f(R$dimen.graphiceditorability_watermark_text_shadow_radio), 0.0f, f(R$dimen.graphiceditorability_watermark_text_shadow_y_offset_small), context.getResources().getColor(R$color.graphiceditorability_hassel_device_split_shadow_color, null));
        this.l = textPaint;
        this.m = LazyKt.lazy(new c(this));
        this.n = (float) Math.ceil((double) Layout.getDesiredWidth(str3, textPaint));
        this.o = (float) Math.ceil((double) Layout.getDesiredWidth(str4, textPaint));
        this.p = f(R$dimen.graphiceditorability_watermark_split_margin_left) + f(R$dimen.graphiceditorability_watermark_split_margin_right) + f(R$dimen.graphiceditorability_watermark_split);
        this.A = new RectF();
    }

    public static void w(so1 so1) {
        String str = so1.k;
        TextPaint textPaint = so1.l;
        so1.getClass();
        Intrinsics.checkNotNullParameter(str, "source");
        Intrinsics.checkNotNullParameter(textPaint, MasterWatermarkJsonReader.ElementChild.PAINT);
        StaticLayout x = x(str, textPaint);
        Intrinsics.checkNotNullParameter(x, "<set-?>");
        so1.t = x;
    }

    public static StaticLayout x(CharSequence charSequence, TextPaint textPaint) {
        Intrinsics.checkNotNullParameter(charSequence, "source");
        Intrinsics.checkNotNullParameter(textPaint, MasterWatermarkJsonReader.ElementChild.PAINT);
        StaticLayout build = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, (int) ((float) Math.ceil((double) Layout.getDesiredWidth(charSequence, textPaint)))).setAlignment(Layout.Alignment.ALIGN_CENTER).setLineSpacing(0.0f, 1.0f).setIncludePad(false).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return build;
    }

    public final float a() {
        nwn nwn = this.b.b;
        if (nwn == null) {
            return 0.0f;
        }
        w5f w5f = this.f;
        boolean z = w5f.e;
        WatermarkTextSize watermarkTextSize = nwn.e;
        if (!z || !w5f.c) {
            int i = a.b[watermarkTextSize.ordinal()];
            if (i == 1) {
                return f(R$dimen.graphiceditorability_custom_info_text_size_small);
            }
            if (i == 2) {
                return f(R$dimen.graphiceditorability_custom_info_text_size_medium);
            }
            if (i == 3) {
                return f(R$dimen.graphiceditorability_custom_info_text_size_large);
            }
            throw new NoWhenBranchMatchedException();
        }
        int i2 = a.b[watermarkTextSize.ordinal()];
        if (i2 == 1) {
            return f(R$dimen.graphiceditorability_oneplus_info_text_size_small);
        }
        if (i2 == 2) {
            return f(R$dimen.graphiceditorability_oneplus_info_text_size_medium);
        }
        if (i2 == 3) {
            return f(R$dimen.graphiceditorability_oneplus_info_text_size_large);
        }
        throw new NoWhenBranchMatchedException();
    }

    public float b() {
        return 0.0f;
    }

    public float c() {
        return 0.0f;
    }

    public float d() {
        return 0.0f;
    }

    public float e() {
        return 0.0f;
    }

    public float f(int i) {
        return this.f10013a.getResources().getFloat(i) * this.c;
    }

    public float g() {
        return 0.0f;
    }

    public float h() {
        return 0.0f;
    }

    public final float i() {
        float f;
        float f2;
        nwn nwn = this.b.b;
        if (nwn != null) {
            int i = a.f10014a[nwn.f.ordinal()];
            float f3 = this.p;
            float f4 = this.n;
            Context context = this.f10013a;
            boolean z = true;
            String str = this.j;
            switch (i) {
                case 1:
                case 2:
                    if (str.length() <= 0) {
                        z = false;
                    }
                    if (z) {
                        f2 = context.getResources().getFloat(R$dimen.graphiceditorability_hassel_geolocation_offset_x_left_position);
                        f = b();
                        break;
                    } else {
                        return b();
                    }
                case 3:
                case 4:
                    if (str.length() <= 0) {
                        z = false;
                    }
                    if (z) {
                        f2 = context.getResources().getFloat(R$dimen.graphiceditorability_hassel_geolocation_offset_x_center_position);
                        f = b();
                        break;
                    } else {
                        return b();
                    }
                case 5:
                case 6:
                    if (str.length() <= 0) {
                        z = false;
                    }
                    if (!z) {
                        return b();
                    }
                    return b() + f4 + f3 + context.getResources().getFloat(R$dimen.graphiceditorability_hassel_geolocation_offset_x_right_position);
                default:
                    throw new NoWhenBranchMatchedException();
            }
            return ((f + f4) + f3) - f2;
        }
        kg8.o("BaseDrawConfig", "[getLocationX] params is null.", null);
        return 0.0f;
    }

    public float j() {
        boolean z;
        float f;
        float f2 = (float) 2;
        float f3 = this.d - (f(R$dimen.graphiceditorability_logo_safe_area_margin) * f2);
        int i = this.z;
        float f4 = this.o;
        float f5 = this.n;
        float f6 = this.p;
        if (i == 3) {
            return ((f3 - f5) - f4) - (f2 * f6);
        }
        if (i != 2) {
            return f3;
        }
        if (this.j.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f = f3 - f4;
        } else {
            f = f3 - f5;
        }
        return f - f6;
    }

    public final String k() {
        return (String) this.g.getValue();
    }

    public final TextPaint l() {
        TextPaint textPaint = this.q;
        if (textPaint != null) {
            return textPaint;
        }
        Intrinsics.throwUninitializedPropertyAccessException("phoneModelPaint");
        return null;
    }

    public final StaticLayout m() {
        StaticLayout staticLayout = this.s;
        if (staticLayout != null) {
            return staticLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("phoneModelStaticLayout");
        return null;
    }

    public float n() {
        return 0.0f;
    }

    public float o() {
        return 0.0f;
    }

    public final float p(WatermarkTextSize watermarkTextSize) {
        Intrinsics.checkNotNullParameter(watermarkTextSize, "watermarkTextSize");
        int i = a.b[watermarkTextSize.ordinal()];
        if (i == 1) {
            return f(R$dimen.graphiceditorability_safe_area_margin_vertical_small);
        }
        if (i == 2) {
            return f(R$dimen.graphiceditorability_safe_area_margin_vertical_medium);
        }
        if (i == 3) {
            return f(R$dimen.graphiceditorability_safe_area_margin_vertical_large);
        }
        throw new NoWhenBranchMatchedException();
    }

    public final float q() {
        float f;
        float f2;
        nwn nwn = this.b.b;
        if (nwn != null) {
            int i = a.f10014a[nwn.f.ordinal()];
            float f3 = this.n;
            boolean z = true;
            String str = this.j;
            switch (i) {
                case 1:
                case 2:
                case 3:
                case 4:
                    if (str.length() <= 0) {
                        z = false;
                    }
                    if (!z) {
                        f2 = i() + this.x;
                        f = f(R$dimen.graphiceditorability_watermark_split_margin_left);
                        break;
                    } else {
                        f2 = b() + f3;
                        f = f(R$dimen.graphiceditorability_watermark_split_margin_left);
                        break;
                    }
                case 5:
                case 6:
                    if (str.length() <= 0) {
                        z = false;
                    }
                    if (!z) {
                        f2 = i() + this.x;
                        f = f(R$dimen.graphiceditorability_watermark_split_margin_right);
                        break;
                    } else {
                        f2 = b() + f3;
                        f = f(R$dimen.graphiceditorability_watermark_split_margin_right);
                        break;
                    }
                default:
                    throw new NoWhenBranchMatchedException();
            }
            return f + f2;
        }
        kg8.o("BaseDrawConfig", "[getSecondLineFirstSplitX] params is null.", null);
        return 0.0f;
    }

    public final float r() {
        float f;
        float f2;
        nwn nwn = this.b.b;
        if (nwn != null) {
            switch (a.f10014a[nwn.f.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                    f2 = i() + this.x;
                    f = f(R$dimen.graphiceditorability_watermark_split_margin_left);
                    break;
                case 5:
                case 6:
                    f2 = i() + this.x;
                    f = f(R$dimen.graphiceditorability_watermark_split_margin_right);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            return f + f2;
        }
        kg8.o("BaseDrawConfig", "[getSecondLineSecondSplitX] params is null.", null);
        return 0.0f;
    }

    public float s() {
        return 0.0f;
    }

    public final StaticLayout t() {
        StaticLayout staticLayout = this.t;
        if (staticLayout != null) {
            return staticLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("secondLineTotalTextStaticLayout");
        return null;
    }

    public final float u() {
        float f;
        float f2;
        float f3;
        nwn nwn = this.b.b;
        if (nwn != null) {
            int i = a.f10014a[nwn.f.ordinal()];
            Context context = this.f10013a;
            boolean z = true;
            switch (i) {
                case 1:
                case 2:
                    if (this.h.length() != 0) {
                        z = false;
                    }
                    if (!z) {
                        f3 = context.getResources().getFloat(R$dimen.graphiceditorability_hassel_shot_time_offset_x_left_position);
                        f2 = i();
                        f = this.x;
                        break;
                    } else {
                        return i();
                    }
                case 3:
                case 4:
                    if (this.h.length() != 0) {
                        z = false;
                    }
                    if (!z) {
                        f3 = context.getResources().getFloat(R$dimen.graphiceditorability_hassel_shot_time_offset_x_center_position);
                        f2 = i();
                        f = this.x;
                        break;
                    } else {
                        return i();
                    }
                case 5:
                case 6:
                    if (this.h.length() != 0) {
                        z = false;
                    }
                    if (!z) {
                        f3 = context.getResources().getFloat(R$dimen.graphiceditorability_hassel_shot_time_offset_x_right_position);
                        f2 = i();
                        f = this.x;
                        break;
                    } else {
                        return i();
                    }
                default:
                    throw new NoWhenBranchMatchedException();
            }
            return ((f2 + f) + this.p) - f3;
        }
        kg8.o("BaseDrawConfig", "[getLocationX] params is null.", null);
        return 0.0f;
    }

    public final String v() {
        boolean z;
        boolean z2;
        StringBuilder sb = new StringBuilder("");
        boolean z3 = false;
        this.z = 0;
        String str = this.j;
        if (str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            sb.append(str);
            this.z++;
        }
        if (this.h.length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            sb.append(this.h);
            this.z++;
        }
        String str2 = this.i;
        if (str2.length() > 0) {
            z3 = true;
        }
        if (z3) {
            sb.append(str2);
            this.z++;
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    public final String y() {
        boolean z;
        String str;
        opn opn;
        jsn jsn = this.b;
        nwn nwn = jsn.b;
        boolean z2 = true;
        if (nwn == null || !nwn.c) {
            z = false;
        } else {
            z = true;
        }
        if (!z || (opn = jsn.e) == null || (str = opn.c) == null) {
            str = "";
        }
        if (str.length() != 0) {
            z2 = false;
        }
        if (z2) {
            return str;
        }
        int length = str.length();
        TextPaint textPaint = this.l;
        float ceil = (float) Math.ceil((double) Layout.getDesiredWidth(str, textPaint));
        float ceil2 = (float) Math.ceil((double) Layout.getDesiredWidth(BaseDrawConfig.ELLIPSIS, textPaint));
        String str2 = str;
        while (true) {
            if (ceil + ceil2 <= j()) {
                break;
            }
            length--;
            if (length < 0) {
                kg8.K("BaseDrawConfig", "recalculateGeoLocation: index is negative. geoLocationCopy: " + str2 + ",geoLocationCopyWidth: " + ceil + "ellipsisWidth: " + ceil2 + "getMaxGeoLocationWidthByPosition: " + j(), null);
                break;
            }
            str2 = str2.subSequence(0, length).toString();
            ceil = (float) Math.ceil((double) Layout.getDesiredWidth(str2, textPaint));
        }
        if (length != str.length()) {
            return eq.a(str2, BaseDrawConfig.ELLIPSIS);
        }
        return str2;
    }

    public final float z() {
        boolean z;
        boolean z2;
        boolean z3;
        String str = this.j;
        boolean z4 = true;
        if (str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        String str2 = null;
        if (!z) {
            str = null;
        }
        float f = 0.0f;
        if (str != null) {
            f = 0.0f + this.n;
        }
        String str3 = this.h;
        if (str3.length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            str3 = null;
        }
        if (str3 != null) {
            f += this.x;
        }
        String str4 = this.i;
        if (str4.length() > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            str2 = str4;
        }
        if (str2 != null) {
            nwn nwn = this.b.b;
            if (nwn == null || !nwn.d) {
                z4 = false;
            }
            if (z4) {
                f += this.o;
            }
        }
        int i = this.z;
        if (i < 2) {
            return f;
        }
        float f2 = this.p;
        float f3 = f + f2;
        if (i == 3) {
            return f3 + f2;
        }
        return f3;
    }

    public /* synthetic */ so1(Context context, jsn jsn, float f, float f2, float f3) {
        this(context, jsn, f, f2, f3, new w5f((String) null, false, false, false, false, 0, 127));
    }
}
