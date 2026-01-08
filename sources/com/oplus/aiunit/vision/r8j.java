package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.preference.PreferenceManager;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SPUtils.kt */
@SourceDebugExtension({"SMAP\nSPUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SPUtils.kt\ncom/oplus/gallery/foundation/util/storage/SPUtils\n+ 2 SharedPreferences.kt\nandroidx/core/content/SharedPreferencesKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,121:1\n39#2,6:122\n45#2,6:130\n1855#3,2:128\n*S KotlinDebug\n*F\n+ 1 SPUtils.kt\ncom/oplus/gallery/foundation/util/storage/SPUtils\n*L\n102#1:122,6\n102#1:130,6\n103#1:128,2\n*E\n"})
/* loaded from: classes9.dex */
public final class r8j {
    @JvmStatic
    public static final boolean a(Context context, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str2, "name");
        return f(context, str).contains(str2);
    }

    @JvmStatic
    public static final boolean b(Context context, String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str2, "key");
        return f(context, str).getBoolean(str2, z);
    }

    @JvmStatic
    public static final float c(Context context, String str, String str2, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        return f(context, str).getFloat(str2, f);
    }

    @JvmStatic
    public static final int d(Context context, String str, String str2, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str2, "key");
        return f(context, str).getInt(str2, i);
    }

    @JvmStatic
    public static final long e(Context context, String str, String str2, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str2, "key");
        return f(context, str).getLong(str2, j);
    }

    @JvmStatic
    public static final SharedPreferences f(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null) {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
            Intrinsics.checkNotNull(defaultSharedPreferences);
            return defaultSharedPreferences;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        Intrinsics.checkNotNull(sharedPreferences);
        return sharedPreferences;
    }

    @JvmStatic
    public static final String g(Context context, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str2, "key");
        return f(context, str).getString(str2, str3);
    }

    @JvmStatic
    public static final void h(Context context, String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str2, "key");
        f(context, str).edit().putBoolean(str2, z).apply();
    }

    @JvmStatic
    public static final void i(Context context, String str, String str2, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str2, "key");
        f(context, str).edit().putFloat(str2, f).apply();
    }

    @JvmStatic
    public static final void j(Context context, String str, String str2, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str2, "key");
        f(context, str).edit().putInt(str2, i).apply();
    }

    @JvmStatic
    public static final void k(Context context, String str, String str2, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str2, "key");
        f(context, str).edit().putLong(str2, j).apply();
    }

    @JvmStatic
    public static final void l(Context context, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str2, "key");
        f(context, str).edit().putString(str2, str3).apply();
    }
}
