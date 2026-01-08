package com.oplus.aiunit.vision;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.Locale;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;

/* compiled from: ViewPagerAdapter.kt */
@SourceDebugExtension({"SMAP\nViewPagerAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewPagerAdapter.kt\ncom/oplus/gallery/videoeditorpage/video/business/caption/adapter/ViewPagerAdapterKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,935:1\n1#2:936\n*E\n"})
/* loaded from: classes11.dex */
public final class pmn implements lom {
    public static final String c(float f, String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "<this>");
        boolean z2 = true;
        if (0.0f > f || f > 100.0f) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if (StringsKt__StringsJVMKt.startsWith$default(str, "#", false, 2, null)) {
                str = str.substring(1);
                Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
            }
            if (!(str.length() == 6 || str.length() == 8)) {
                z2 = false;
            }
            if (z2) {
                String num = Integer.toString(RangesKt.coerceIn((int) ((f / 100.0f) * ((float) 255)), 0, 255), CharsKt.checkRadix(16));
                Intrinsics.checkNotNullExpressionValue(num, "toString(...)");
                String str2 = StringsKt___StringsKt.takeLast(StringsKt__StringsKt.padStart(num, 2, '0'), 2);
                if (str.length() == 8) {
                    str = str.substring(2);
                    Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
                }
                String upperCase = if3.a("#", str2, str).toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                return upperCase;
            }
            throw new IllegalArgumentException("hexColorString的长度为 6 或 8 个字符串 (RRGGBB or AARRGGBB)".toString());
        }
        throw new IllegalArgumentException("Alpha 必须设置在 0 - 100".toString());
    }

    @JvmStatic
    public static final File d(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "dirPath");
        Intrinsics.checkNotNullParameter(str2, "fileName");
        File file = new File(vdo.a(wdo.a(str), File.separator, str2));
        File parentFile = file.getParentFile();
        boolean z = false;
        if (parentFile != null && !parentFile.exists()) {
            z = true;
        }
        if (z) {
            parentFile.mkdirs();
        }
        if (file.exists() && !file.delete()) {
            Log.e("FileUtil", "[createNewFile] exists and failed to delete!");
        }
        try {
            if (!file.createNewFile()) {
                Log.e("FileUtil", "[createNewFile] failed to createNewFile!");
            }
        } catch (IOException e) {
            Log.e("FileUtil", "[createNewFile] error", e);
        }
        return file;
    }

    public static final int e(String str) {
        int length;
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (!(StringsKt__StringsJVMKt.startsWith$default(str, "#", false, 2, null)) || (length = str.length()) == 7 || length != 9) {
            return 100;
        }
        String substring = str.substring(1, 3);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return MathKt.roundToInt((((float) Integer.parseInt(substring, CharsKt.checkRadix(16))) / ((float) 255)) * 100.0f);
    }

    @Override // com.oplus.aiunit.vision.lom
    public boolean b() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.lom
    public void a(long j) {
    }
}
