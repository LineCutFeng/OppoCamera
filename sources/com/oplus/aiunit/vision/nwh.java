package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: PrivacyAllowList.kt */
/* loaded from: classes4.dex */
public final class nwh {

    /* renamed from: a  reason: collision with root package name */
    public final owh f7814a;
    public final Lazy b = LazyKt.lazy(new mwh(this));

    public nwh(Context context) {
        owh owh = new owh(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(owh, "parser");
        this.f7814a = owh;
    }

    public final String a(String str) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        String a2 = ax7.a(str);
        if (a2 != null) {
            String b = b(1, a2);
            Intrinsics.checkNotNullParameter(str, "filePath");
            Intrinsics.checkNotNullParameter(a2, "relativePath");
            Intrinsics.checkNotNullParameter(b, "validRelativePath");
            String substring = str.substring(0, StringsKt__StringsKt.indexOf(str, a2, 0, true));
            Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            String stringPlus = Intrinsics.stringPlus(substring, b);
            if (!(StringsKt__StringsJVMKt.endsWith$default(stringPlus, "/", false, 2, null))) {
                stringPlus = Intrinsics.stringPlus(stringPlus, "/");
            }
            if (stringPlus != null) {
                return stringPlus;
            }
        }
        return "";
    }

    public final String b(int i, String str) {
        String str2;
        String str3;
        boolean z;
        boolean z2;
        String str4;
        String str5;
        boolean z3;
        if (i > 5) {
            return "others/";
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        boolean contains = ((Set) this.b.getValue()).contains(lowerCase);
        Integer num = null;
        if (contains) {
            str2 = str;
        } else {
            str2 = null;
        }
        if (str2 == null) {
            str3 = null;
        } else {
            str3 = str;
        }
        if (str3 != null) {
            return str3;
        }
        Pattern pattern = ax7.f2129a;
        Intrinsics.checkNotNullParameter(str, "str");
        if (str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z || !(StringsKt__StringsJVMKt.endsWith$default(str, "/", false, 2, null))) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            str4 = str;
        } else {
            str4 = null;
        }
        if (str4 == null) {
            str5 = str;
        } else {
            str5 = str.substring(0, str.length() - 1);
            Intrinsics.checkNotNullExpressionValue(str5, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        Integer valueOf = Integer.valueOf(StringsKt__StringsKt.lastIndexOf$default(str5, "/", 0, false, 6, (Object) null));
        if (valueOf.intValue() > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            num = valueOf;
        }
        if (num == null) {
            return "others/";
        }
        String substring = str.substring(0, num.intValue() + 1);
        Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return b(i + 1, substring);
    }

    public final boolean c(String str) {
        Intrinsics.checkNotNullParameter(str, "dirPath");
        String a2 = ax7.a(str);
        if (a2 == null) {
            return false;
        }
        String lowerCase = a2.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return ((Set) this.b.getValue()).contains(lowerCase);
    }
}
