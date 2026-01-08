package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Build;
import com.oplus.gallery.foundation.util.R$string;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPattern;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: WatermarkInfo.kt */
/* loaded from: classes9.dex */
public final class ssn {

    /* compiled from: WatermarkInfo.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f10065a;

        static {
            int[] iArr = new int[WatermarkPattern.values().length];
            try {
                iArr[WatermarkPattern.PATTERN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WatermarkPattern.PATTERN_FRAME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WatermarkPattern.PATTERN_STREET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WatermarkPattern.PATTERN_LONELY_PLANET.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WatermarkPattern.PATTERN_COLOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[WatermarkPattern.PATTERN_PRIVACY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[WatermarkPattern.PATTERN_SPRING_FESTIVAL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f10065a = iArr;
        }
    }

    public static final boolean a(WatermarkPattern watermarkPattern) {
        int i;
        if (watermarkPattern == null) {
            i = -1;
        } else {
            i = a.f10065a[watermarkPattern.ordinal()];
        }
        switch (i) {
            case 1:
            case 6:
                return true;
            case 2:
            case 3:
            case 4:
            case 5:
            case 7:
            default:
                return false;
        }
    }

    public static final boolean b(WatermarkPattern watermarkPattern) {
        int i;
        if (watermarkPattern == null) {
            i = -1;
        } else {
            i = a.f10065a[watermarkPattern.ordinal()];
        }
        if (i == 2 || i == 3 || i == 4 || i == 5 || i == 7) {
            return true;
        }
        return false;
    }

    public static final boolean c(opn opn, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = opn.f8158a;
        if (str == null) {
            str = Build.BRAND;
        }
        Intrinsics.checkNotNull(str);
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String string = context.getResources().getString(R$string.common_oneplus_brand_exp);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String lowerCase2 = string.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        return StringsKt__StringsKt.contains$default(lowerCase, lowerCase2, false, 2, (Object) null);
    }

    public static final boolean d(opn opn, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = opn.f8158a;
        if (str == null) {
            str = Build.BRAND;
        }
        Intrinsics.checkNotNull(str);
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String string = context.getResources().getString(R$string.common_oppo_brand_exp);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String lowerCase2 = string.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        return StringsKt__StringsKt.contains$default(lowerCase, lowerCase2, false, 2, (Object) null);
    }

    public static final boolean e(opn opn, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = opn.f8158a;
        if (str == null) {
            str = Build.BRAND;
        }
        Intrinsics.checkNotNull(str);
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String string = context.getResources().getString(R$string.common_realme_brand_exp);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String lowerCase2 = string.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        return StringsKt__StringsKt.contains$default(lowerCase, lowerCase2, false, 2, (Object) null);
    }
}
