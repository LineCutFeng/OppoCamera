package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.preference.PreferenceManager;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HeifHelper.kt */
/* loaded from: classes8.dex */
public final class ax9 {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f2130a = false;
    public static boolean b = true;
    public static boolean c;
    public static final String d = tcd.b("use_enable_heif_convert", "boolean");
    public static boolean e = true;

    public static void a() {
        if (!f2130a) {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            b(context);
        }
    }

    public static void b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!((Boolean) ps7.u0.getValue()).booleanValue()) {
            kg8.e("HeifUtils", "initHeifStatus  isSupportCameraHeif = false", null);
            c = false;
            tcd.d(Boolean.FALSE, "pref_heif_convert_enable");
            b = false;
            SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(context).edit();
            edit.putBoolean("pref_heif_edit_enable", false);
            edit.putBoolean("pref_heif_scan_enable", true);
            e = true;
            edit.apply();
        } else {
            kg8.e("HeifUtils", "initHeifStatus  isSupportCameraHeif = true", null);
            if (tcd.b("pref_heif_convert_enable", "boolean") == null) {
                kg8.e("HeifUtils", "initHeifPreference  MultiProcessSpUtil.queryValue(PREFERENCE_HEIF_CONVERT_ENABLE, TYPE_BOOLEAN) == null", null);
                tcd.d(Boolean.TRUE, "pref_heif_convert_enable");
            }
            boolean booleanValue = ((Boolean) ps7.s0.getValue()).booleanValue();
            String str = d;
            if (str != null) {
                booleanValue = Intrinsics.areEqual(str, GalleryOpenProvider.STRING_TRUE);
            }
            c = booleanValue;
            b = tcd.a("pref_heif_convert_enable", true);
            kg8.e("HeifUtils", "initHeifStatus  isHeifConvertEnable = " + b, null);
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
            defaultSharedPreferences.getBoolean("pref_heif_edit_enable", true);
            e = defaultSharedPreferences.getBoolean("pref_heif_scan_enable", true);
        }
        f2130a = true;
    }

    @JvmStatic
    public static final boolean c() {
        a();
        return b;
    }

    @JvmStatic
    public static final boolean d() {
        a();
        return e;
    }

    @JvmStatic
    public static final boolean e() {
        a();
        return c;
    }
}
