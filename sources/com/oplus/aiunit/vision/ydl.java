package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Rect;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.gallery.framework.abilities.graphiceditor.R$color;
import com.oplus.gallery.framework.abilities.graphiceditor.R$dimen;
import com.oplus.gallery.framework.abilities.graphiceditor.R$string;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: StreetWatermarkDrawEngineImpl.kt */
/* loaded from: classes9.dex */
public final class ydl extends ub8 {
    public final w5f d;
    public float e;
    public float f;
    public a g;
    public Paint h = new Paint();
    public String i = "";
    public String j = "";

    /* compiled from: StreetWatermarkDrawEngineImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final float f12518a;
        public final Resources b;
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
        public final float m;

        public a(float f, Resources resources) {
            Intrinsics.checkNotNullParameter(resources, "resources");
            this.f12518a = f;
            this.b = resources;
            this.c = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_street_filter_device_text_size)) * f;
            this.d = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_street_shooting_text_size)) * f;
            this.e = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_street_padding_left)) * f;
            this.f = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_street_padding_right)) * f;
            this.g = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_street_first_line_y)) * f;
            this.h = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_street_second_line_y)) * f;
            this.i = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_street_logo_filter_gap_x)) * f;
            this.j = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_street_circle_radius)) * f;
            this.k = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_street_circle_stroke_width)) * f;
            this.l = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_street_first_circle_y)) * f;
            this.m = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_street_second_circle_y)) * f;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Float.compare(this.f12518a, aVar.f12518a) == 0 && Intrinsics.areEqual(this.b, aVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (Float.hashCode(this.f12518a) * 31);
        }

        public final String toString() {
            return "StreetParameters(scale=" + this.f12518a + ", resources=" + this.b + ')';
        }
    }

    public ydl(w5f w5f) {
        Intrinsics.checkNotNullParameter(w5f, "phoneInfo");
        this.d = w5f;
    }

    @Override // com.oplus.aiunit.vision.cqa
    public final void b(jsn jsn, float f, Canvas canvas, int i, int i2) {
        String str;
        String str2;
        boolean z;
        String str3;
        boolean z2;
        boolean z3;
        boolean z4;
        a aVar;
        zrn zrn;
        boolean z5;
        boolean z6;
        pjk pjk;
        Intrinsics.checkNotNullParameter(jsn, "watermarkInfo");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.f10738a = getWatermarkHeight(d(), f);
        boolean z7 = false;
        Rect rect = new Rect(0, 0, i, i2);
        opn opn = jsn.e;
        if (opn != null) {
            str = opn.b;
        } else {
            str = null;
        }
        if (opn == null || (pjk = opn.e) == null) {
            str2 = null;
        } else {
            str2 = pjk.a();
        }
        boolean z8 = true;
        if (str2 == null || str2.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        String str4 = "";
        if (z) {
            kg8.e("StreetWatermarkDrawEngineImpl", "[addWatermark] getShootingInfo shootingInfo is null", null);
        } else {
            String substring = str2.substring(StringsKt__StringsKt.lastIndexOf$default(str2, ExifInterface.TAG_RW2_ISO, 0, false, 6, (Object) null) + 3);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            String obj = StringsKt.trim((CharSequence) substring).toString();
            if (obj.length() == 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                kg8.e("StreetWatermarkDrawEngineImpl", "[addWatermark] getShootingInfo iso is null", null);
            } else {
                StringBuffer stringBuffer = new StringBuffer(str2);
                StringBuffer stringBuffer2 = new StringBuffer();
                List list = StringsKt__StringsKt.split$default(stringBuffer, new String[]{SysPerformanceCollector.APP_CPU_INFO_SEPARATOR}, false, 0, 6, (Object) null);
                int size = list.size();
                int i3 = 0;
                while (i3 < size) {
                    if (((CharSequence) list.get(i3)).length() > 0) {
                        z6 = z8;
                    } else {
                        z6 = z7;
                    }
                    if (z6) {
                        if (StringsKt.endsWith((String) list.get(i3), "s", z8)) {
                            stringBuffer2.append((String) list.get(i3));
                            stringBuffer2.append("  ");
                        } else if (StringsKt__StringsJVMKt.startsWith$default((String) list.get(i3), "f", false, 2, null)) {
                            stringBuffer2.append(StringsKt__StringsJVMKt.replace$default((String) list.get(i3), "/", str4, false, 4, (Object) null));
                            stringBuffer2.append("  ");
                            z8 = true;
                        } else {
                            z8 = true;
                            if (i3 == list.size() - 1) {
                                stringBuffer2.append("ISO ");
                                stringBuffer2.append(obj);
                            } else {
                                stringBuffer2.append((String) list.get(i3));
                                stringBuffer2.append("  ");
                            }
                        }
                    }
                    i3++;
                    z7 = false;
                }
                str4 = stringBuffer2.toString();
                Intrinsics.checkNotNullExpressionValue(str4, "toString(...)");
            }
        }
        lgi lgi = jsn.g;
        if (lgi == null || (zrn = lgi.f6758a) == null) {
            str3 = null;
        } else {
            str3 = zrn.f13113a;
        }
        Resources resources = d().getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        this.g = new a(f, resources);
        this.e = ((float) rect.height()) - this.f10738a;
        boolean z9 = false;
        canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        this.h = new Paint();
        a aVar2 = this.g;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parameters");
            aVar2 = null;
        }
        float f2 = aVar2.e;
        a aVar3 = this.g;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parameters");
            aVar3 = null;
        }
        float f3 = f2 + aVar3.i;
        a aVar4 = this.g;
        if (aVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parameters");
            aVar4 = null;
        }
        float f4 = (float) 2;
        this.f = (aVar4.j * f4) + f3;
        this.h.setTypeface(c2n.a("'wght' 850"));
        this.h.setColor(d().getColor(R$color.graphiceditorability_street_text_color));
        Paint paint = this.h;
        a aVar5 = this.g;
        if (aVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parameters");
            aVar5 = null;
        }
        paint.setTextSize(aVar5.c);
        if (str3 == null || str3.length() == 0) {
            z2 = z8;
        } else {
            z2 = false;
        }
        if (z2) {
            str3 = d().getResources().getString(R$string.graphiceditorability_filter_street);
            Intrinsics.checkNotNull(str3);
        }
        this.j = str3;
        if (str == null || str.length() == 0) {
            z3 = z8;
        } else {
            z3 = false;
        }
        if (z3) {
            str = this.d.f11569a;
        }
        this.i = str;
        String str5 = this.j;
        float f5 = this.f;
        float f6 = this.e;
        a aVar6 = this.g;
        if (aVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parameters");
            aVar6 = null;
        }
        canvas.drawText(str5, f5, f6 + aVar6.g, this.h);
        String str6 = this.i;
        float width = (float) rect.width();
        a aVar7 = this.g;
        if (aVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parameters");
            aVar7 = null;
        }
        float measureText = (width - aVar7.f) - this.h.measureText(this.i);
        float f7 = this.e;
        a aVar8 = this.g;
        if (aVar8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parameters");
            aVar8 = null;
        }
        canvas.drawText(str6, measureText, f7 + aVar8.g, this.h);
        if (str4.length() > 0) {
            z4 = z8;
        } else {
            z4 = false;
        }
        if (z4) {
            Paint paint2 = this.h;
            a aVar9 = this.g;
            if (aVar9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parameters");
                aVar9 = null;
            }
            paint2.setTextSize(aVar9.d);
            float f8 = this.f;
            float f9 = this.e;
            a aVar10 = this.g;
            if (aVar10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parameters");
                aVar10 = null;
            }
            canvas.drawText(str4, f8, f9 + aVar10.h, this.h);
            aVar = null;
        } else {
            aVar = null;
            kg8.e("StreetWatermarkDrawEngineImpl", "[addStreetWatermarkInternal] shootingInfo is empty", null);
        }
        this.h.setColor(d().getColor(R$color.graphiceditorability_street_circle_color));
        Paint paint3 = this.h;
        a aVar11 = this.g;
        if (aVar11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parameters");
            aVar11 = aVar;
        }
        paint3.setStrokeWidth(aVar11.k);
        a aVar12 = this.g;
        if (aVar12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parameters");
            aVar12 = aVar;
        }
        float f10 = aVar12.e;
        a aVar13 = this.g;
        if (aVar13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parameters");
            aVar13 = aVar;
        }
        float f11 = f10 + aVar13.j;
        float f12 = this.e;
        a aVar14 = this.g;
        if (aVar14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parameters");
            aVar14 = aVar;
        }
        float f13 = f12 + aVar14.l;
        a aVar15 = this.g;
        if (aVar15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parameters");
            aVar15 = aVar;
        }
        canvas.drawCircle(f11, f13, aVar15.j, this.h);
        if (str4.length() > 0) {
            z9 = z8;
        }
        if (z9) {
            this.h.setStyle(Paint.Style.STROKE);
            a aVar16 = this.g;
            if (aVar16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parameters");
                aVar16 = aVar;
            }
            float f14 = aVar16.e;
            a aVar17 = this.g;
            if (aVar17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parameters");
                aVar17 = aVar;
            }
            float f15 = f14 + aVar17.j;
            float f16 = this.e;
            a aVar18 = this.g;
            if (aVar18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parameters");
                aVar18 = aVar;
            }
            float f17 = f16 + aVar18.m;
            a aVar19 = this.g;
            if (aVar19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parameters");
                aVar19 = aVar;
            }
            float f18 = aVar19.j;
            a aVar20 = this.g;
            if (aVar20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parameters");
                aVar20 = aVar;
            }
            canvas.drawCircle(f15, f17, f18 - (aVar20.k / f4), this.h);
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
