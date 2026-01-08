package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* compiled from: MultiAppUtils.kt */
@SourceDebugExtension({"SMAP\nMultiAppUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiAppUtils.kt\ncom/oplus/gallery/standard_lib/app/multiapp/MultiAppUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,73:1\n1#2:74\n*E\n"})
/* loaded from: classes10.dex */
public final class tad {
    @JvmStatic
    public static final String a(String str) {
        String str2;
        if (str == null) {
            return str;
        }
        if (c(str, true)) {
            str2 = str;
        } else {
            str2 = null;
        }
        if (str2 == null) {
            return str;
        }
        String str3 = OplusEnvironment.f14065a;
        Intrinsics.checkNotNullExpressionValue("/storage/emulated/999", "SYSTEM_MULTI_APP_PATH");
        String replaceFirst = new Regex("/storage/emulated/999").replaceFirst(str2, "/storage/emulated/999");
        if (replaceFirst != null) {
            return replaceFirst;
        }
        return str;
    }

    @JvmStatic
    public static final String b(String str) {
        String str2;
        if (str == null) {
            return str;
        }
        if (c(str, false)) {
            str2 = str;
        } else {
            str2 = null;
        }
        if (str2 == null) {
            return str;
        }
        Regex regex = new Regex("/storage/emulated/999");
        String str3 = OplusEnvironment.f14065a;
        Intrinsics.checkNotNullExpressionValue("/storage/emulated/999", "SYSTEM_MULTI_APP_PATH");
        String replaceFirst = regex.replaceFirst(str2, "/storage/emulated/999");
        if (replaceFirst != null) {
            return replaceFirst;
        }
        return str;
    }

    @JvmStatic
    public static final boolean c(String str, boolean z) {
        boolean z2;
        if (!ps7.m()) {
            return false;
        }
        if (str == null) {
            z2 = false;
        } else if (z) {
            String str2 = OplusEnvironment.f14065a;
            Intrinsics.checkNotNullExpressionValue("/storage/emulated/999", "SYSTEM_MULTI_APP_PATH");
            z2 = StringsKt.K(str, "/storage/emulated/999");
        } else {
            z2 = StringsKt.K(str, "/storage/emulated/999");
        }
        if (z2) {
            return true;
        }
        return false;
    }
}
