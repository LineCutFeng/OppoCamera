package com.oplus.aiunit.vision;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: P3ColorGamutConvertUtil.kt */
@SourceDebugExtension({"SMAP\nP3ColorGamutConvertUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 P3ColorGamutConvertUtil.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/utils/P3ColorGamutConvertUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,152:1\n1#2:153\n*E\n"})
/* loaded from: classes9.dex */
public final class ooe {
    @JvmStatic
    public static final String a(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        int i = StringsKt__StringsKt.lastIndexOf$default(str, ".", 0, false, 6, (Object) null);
        if (i == -1) {
            return eq.a(str, "_p3");
        }
        String substring = str.substring(0, i);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        String substring2 = str.substring(i);
        Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
        return fq.a(substring, "_p3", substring2);
    }

    @JvmStatic
    public static final boolean b(String str, String str2) {
        String d;
        String d2;
        if (str == null || (d = d(str)) == null || str2 == null || (d2 = d(str2)) == null) {
            return false;
        }
        return Intrinsics.areEqual(d, d2);
    }

    @JvmStatic
    public static final String c(String str, boolean z) {
        boolean z2;
        String str2;
        Intrinsics.checkNotNullParameter(str, "value");
        if (str == null || (str2 = StringsKt__StringsKt.substringBeforeLast(str, ".", str)) == null) {
            z2 = false;
        } else {
            z2 = StringsKt__StringsJVMKt.endsWith$default(str2, "_p3", false, 2, null);
        }
        if (z) {
            if (z2) {
                return str;
            }
            return a(str);
        } else if (z) {
            throw new NoWhenBranchMatchedException();
        } else if (z2) {
            return d(str);
        } else {
            return str;
        }
    }

    @JvmStatic
    public static final String d(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        int i = StringsKt__StringsKt.lastIndexOf$default(str, "_p3", 0, false, 6, (Object) null);
        int i2 = StringsKt__StringsKt.lastIndexOf$default(str, ".", 0, false, 6, (Object) null);
        if (i == -1) {
            return str;
        }
        if (i2 != -1 && i >= i2) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        String substring = str.substring(0, i);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        sb.append(substring);
        String substring2 = str.substring(i + 3);
        Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
        sb.append(substring2);
        return sb.toString();
    }
}
