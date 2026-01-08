package com.oplus.aiunit.vision;

import android.util.Log;

/* compiled from: GammaEvaluator.java */
/* loaded from: classes7.dex */
public final class pu8 {
    public static float a(float f) {
        if (f <= 0.04045f) {
            return f / 12.92f;
        }
        return (float) Math.pow((double) ((f + 0.055f) / 1.055f), 2.4000000953674316d);
    }

    public static float b(float f) {
        if (f <= 0.0031308f) {
            return f * 12.92f;
        }
        return (float) ((Math.pow((double) f, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    public static void c(String str) {
        String str2;
        StringBuilder sb = new StringBuilder("EnvCheck_");
        StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[4];
        if (stackTraceElement == null) {
            str2 = "EnvCheck";
        } else {
            String className = stackTraceElement.getClassName();
            str2 = String.format("%s.%s(Line:%d)", className.substring(className.lastIndexOf(".") + 1), stackTraceElement.getMethodName(), Integer.valueOf(stackTraceElement.getLineNumber()));
        }
        sb.append(str2);
        Log.e(sb.toString(), str);
    }

    public static int d(float f, int i, int i2) {
        if (i == i2) {
            return i;
        }
        float f2 = ((float) ((i >> 24) & 255)) / 255.0f;
        float a2 = a(((float) ((i >> 16) & 255)) / 255.0f);
        float a3 = a(((float) ((i >> 8) & 255)) / 255.0f);
        float a4 = a(((float) (i & 255)) / 255.0f);
        float a5 = a(((float) ((i2 >> 16) & 255)) / 255.0f);
        float a6 = a(((float) ((i2 >> 8) & 255)) / 255.0f);
        float a7 = a(((float) (i2 & 255)) / 255.0f);
        float a8 = kw5.a(((float) ((i2 >> 24) & 255)) / 255.0f, f2, f, f2);
        float a9 = kw5.a(a5, a2, f, a2);
        float a10 = kw5.a(a6, a3, f, a3);
        float a11 = kw5.a(a7, a4, f, a4);
        int round = Math.round(b(a9) * 255.0f) << 16;
        return Math.round(b(a11) * 255.0f) | round | (Math.round(a8 * 255.0f) << 24) | (Math.round(b(a10) * 255.0f) << 8);
    }
}
