package com.oplus.aiunit.vision;

import android.graphics.Paint;
import android.util.Size;
import com.ocs.ipu.watermark.R$dimen;
import com.oplus.aiunit.vision.spn;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig;
import java.util.ArrayList;
import java.util.function.Supplier;

/* compiled from: WatermarkHelper.java */
/* loaded from: classes11.dex */
public final class fsn {
    public static void a(a0o a0o, int i, String str) {
        if (i < a0o.e()) {
            int i2 = !str.isEmpty();
            int i3 = 0;
            while (true) {
                ArrayList<String> arrayList = a0o.m;
                if (i3 < arrayList.size()) {
                    if (i3 != i2) {
                        i = (int) (((float) ((int) (((float) ((int) (((float) (i - a0o.f(i3))) - a0o.f1744a))) - a0o.b))) - a0o.c);
                    }
                    i3++;
                } else {
                    arrayList.add(i2, b(arrayList.remove(i2), a0o.n, i, BaseDrawConfig.ELLIPSIS));
                    return;
                }
            }
        }
    }

    public static String b(String str, Paint paint, int i, String str2) {
        boolean z;
        int i2;
        String str3;
        float f = (float) i;
        if (paint.measureText(str) > f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return str;
        }
        int measureText = (int) paint.measureText(str2);
        int i3 = 0;
        while (true) {
            if (i3 >= str.length()) {
                i3 = 0;
                break;
            } else if (str.charAt(i3) != ' ') {
                break;
            } else {
                i3++;
            }
        }
        if (str.startsWith(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR)) {
            i2 = (int) paint.measureText(str, 0, i3);
        } else {
            i2 = 0;
        }
        int measureText2 = (int) paint.measureText(str, i3, i3 + 1);
        int i4 = (i - measureText) - i2;
        int i5 = (i4 / measureText2) + i3;
        String str4 = "";
        if (i5 > 0) {
            str3 = str.substring(0, i5);
        } else {
            str3 = str4;
        }
        if (i5 >= str3.length()) {
            i5 = str3.length();
        }
        String concat = str3.concat(str2);
        int measureText3 = (int) ((f - paint.measureText(concat)) / ((float) measureText2));
        int i6 = i5 + measureText3;
        if (i6 > 0) {
            str4 = str.substring(0, i6);
        }
        String a2 = eq.a(str4, str2);
        m0c.b("WatermarkHelper", new Supplier(measureText, i4, i6, i, measureText3, concat, str2, a2) { // from class: com.oplus.aiunit.vision.esn

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f3831a;
            public final /* synthetic */ String b;
            public final /* synthetic */ int c;
            public final /* synthetic */ int d;
            public final /* synthetic */ int e;
            public final /* synthetic */ int f;
            public final /* synthetic */ int g;
            public final /* synthetic */ String h;

            {
                this.f3831a = r6;
                this.b = r7;
                this.c = r1;
                this.d = r2;
                this.e = r3;
                this.f = r4;
                this.g = r5;
                this.h = r8;
            }

            @Override // java.util.function.Supplier
            public final Object get() {
                return "createSplitString, inputString: " + this.f3831a + ", endSymbol:" + this.b + ", endSymbolWidth: " + this.c + ", remainingWidth: " + this.d + ", contentSize: " + this.e + ", limit: " + this.f + ", deviationSize: " + this.g + ", outputString: " + this.h;
            }
        });
        return a2;
    }

    public static float c(Size size) {
        return (((float) Math.min(size.getHeight(), size.getWidth())) * 1.0f) / 656.0f;
    }

    public static float d(float f, String str, boolean z) {
        int i;
        if ("Large".equals(str)) {
            if (z) {
                i = spn.a.f10036a.a(R$dimen.watermark_text_device_large);
            } else {
                i = spn.a.f10036a.a(R$dimen.watermark_text_large_rl);
            }
        } else if ("Medium".equals(str)) {
            if (z) {
                i = spn.a.f10036a.a(R$dimen.watermark_text_device_default);
            } else {
                i = spn.a.f10036a.a(R$dimen.watermark_text_default_rl);
            }
        } else if (z) {
            i = spn.a.f10036a.a(R$dimen.watermark_text_device_small);
        } else {
            i = spn.a.f10036a.a(R$dimen.watermark_text_small_rl);
        }
        return eab.a(i) * f;
    }
}
