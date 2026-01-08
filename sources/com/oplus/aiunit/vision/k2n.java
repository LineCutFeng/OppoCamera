package com.oplus.aiunit.vision;

import android.graphics.Typeface;
import com.coui.appcompat.textutil.COUIChangeTextUtil;

/* compiled from: TypefaceUtil.java */
/* loaded from: classes12.dex */
public final class k2n {
    static {
        a("'wght' 700");
        a("'wght' 850");
        Typeface typeface = Typeface.DEFAULT;
        try {
            Typeface.createFromFile("/system/fonts/XType-Regular.otf");
        } catch (Exception e) {
            yge.b(e, new StringBuilder("[createXTypeRegular] fail: "), "TypefaceUtil", null);
        }
        Typeface typeface2 = Typeface.DEFAULT;
        try {
            Typeface.createFromFile("/system/fonts/XType-Bold.otf");
        } catch (Exception e2) {
            yge.b(e2, new StringBuilder("[createXTypeBold] fail: "), "TypefaceUtil", null);
        }
        Typeface typeface3 = Typeface.DEFAULT;
        try {
            Typeface.create(COUIChangeTextUtil.MEDIUM_FONT, 0);
        } catch (Exception e3) {
            yge.b(e3, new StringBuilder("[createSansSerifMedium] failed: "), "TypefaceUtil", null);
        }
        Typeface typeface4 = Typeface.DEFAULT;
        try {
            Typeface.create("sans-serif-regular", 0);
        } catch (Exception e4) {
            yge.b(e4, new StringBuilder("[createSansSerifRegular] failed: "), "TypefaceUtil", null);
        }
        Typeface typeface5 = Typeface.DEFAULT;
        try {
            Typeface.create("sys-sans-en", 0);
        } catch (Exception e5) {
            yge.b(e5, new StringBuilder("[createSansSerifMedium] failed: "), "TypefaceUtil", null);
        }
        Typeface typeface6 = Typeface.DEFAULT;
        try {
            Typeface.create("sys-sans-en", 1);
        } catch (Exception e6) {
            yge.b(e6, new StringBuilder("[createSansSerifMedium] failed: "), "TypefaceUtil", null);
        }
        Typeface.Builder builder = new Typeface.Builder("/system/fonts/SysSans-En-Regular.ttf");
        builder.setFontVariationSettings("'wght' 750");
        builder.build();
    }

    public static void a(String str) {
        Typeface typeface = Typeface.DEFAULT;
        try {
            Typeface.Builder builder = new Typeface.Builder("/system/fonts/SysSans-En-Regular.ttf");
            builder.setFontVariationSettings(str);
            builder.build();
        } catch (Exception e) {
            yge.b(e, new StringBuilder("[createSansByWeight] failed: "), "TypefaceUtil", null);
        }
    }

    public static Typeface b() {
        Typeface typeface = Typeface.DEFAULT;
        try {
            Typeface.Builder builder = new Typeface.Builder("/system/fonts/SysSans-En-Regular.ttf");
            builder.setFontVariationSettings("'wght' 1000");
            return builder.build();
        } catch (Exception e) {
            yge.b(e, new StringBuilder("[createSansCustomLarge] failed: "), "TypefaceUtil", null);
            return typeface;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x006f, code lost:
        if (r1 != false) goto L_0x0071;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.graphics.Typeface c(android.content.Context r6, java.lang.String r7) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.Locale r1 = com.oplus.aiunit.vision.wxb.a(r6)
            java.lang.String r1 = r1.toLanguageTag()
            java.lang.String r2 = "languageTag"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.String r3 = "zh-Hans"
            boolean r3 = kotlin.text.StringsKt.e(r1, r3)
            r4 = 0
            r5 = 1
            if (r3 != 0) goto L_0x003a
            java.lang.String r3 = "zh-CN"
            boolean r3 = kotlin.text.StringsKt.k(r1, r3)
            if (r3 != 0) goto L_0x003a
            java.lang.String r3 = "zh-SG"
            boolean r3 = kotlin.text.StringsKt.k(r1, r3)
            if (r3 != 0) goto L_0x003a
            java.lang.String r3 = "zh-MY"
            boolean r1 = kotlin.text.StringsKt.k(r1, r3)
            if (r1 == 0) goto L_0x0038
            goto L_0x003a
        L_0x0038:
            r1 = r4
            goto L_0x003b
        L_0x003a:
            r1 = r5
        L_0x003b:
            if (r1 != 0) goto L_0x0071
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.Locale r1 = com.oplus.aiunit.vision.wxb.a(r6)
            java.lang.String r1 = r1.toLanguageTag()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.String r2 = "zh-Hant"
            boolean r2 = kotlin.text.StringsKt.e(r1, r2)
            if (r2 != 0) goto L_0x006e
            java.lang.String r2 = "zh-HK"
            boolean r2 = kotlin.text.StringsKt.k(r1, r2)
            if (r2 != 0) goto L_0x006e
            java.lang.String r2 = "zh-TW"
            boolean r2 = kotlin.text.StringsKt.k(r1, r2)
            if (r2 != 0) goto L_0x006e
            java.lang.String r2 = "zh-MO"
            boolean r1 = kotlin.text.StringsKt.k(r1, r2)
            if (r1 == 0) goto L_0x006c
            goto L_0x006e
        L_0x006c:
            r1 = r4
            goto L_0x006f
        L_0x006e:
            r1 = r5
        L_0x006f:
            if (r1 == 0) goto L_0x0072
        L_0x0071:
            r4 = r5
        L_0x0072:
            if (r4 != 0) goto L_0x008b
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.Locale r6 = com.oplus.aiunit.vision.wxb.a(r6)
            java.lang.String r6 = r6.getLanguage()
            java.lang.String r0 = "en"
            boolean r6 = kotlin.text.StringsKt.k(r6, r0)
            if (r6 == 0) goto L_0x0088
            goto L_0x008b
        L_0x0088:
            java.lang.String r6 = "/system/fonts/Roboto-Regular.ttf"
            goto L_0x008d
        L_0x008b:
            java.lang.String r6 = "/system/fonts/SysSans-En-Regular.ttf"
        L_0x008d:
            android.graphics.Typeface r0 = android.graphics.Typeface.DEFAULT
            android.graphics.Typeface$Builder r1 = new android.graphics.Typeface$Builder     // Catch: Exception -> 0x009c
            r1.<init>(r6)     // Catch: Exception -> 0x009c
            r1.setFontVariationSettings(r7)     // Catch: Exception -> 0x009c
            android.graphics.Typeface r0 = r1.build()     // Catch: Exception -> 0x009c
            goto L_0x00aa
        L_0x009c:
            r6 = move-exception
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r1 = "createSansByWeight failed: "
            r7.<init>(r1)
            java.lang.String r1 = "TypefaceUtil"
            r2 = 0
            com.oplus.aiunit.vision.yge.b(r6, r7, r1, r2)
        L_0x00aa:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.k2n.c(android.content.Context, java.lang.String):android.graphics.Typeface");
    }
}
