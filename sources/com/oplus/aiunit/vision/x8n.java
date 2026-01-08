package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UserConfigUtils.kt */
/* loaded from: classes8.dex */
public final class x8n {

    /* renamed from: a  reason: collision with root package name */
    public static final HashMap<String, Boolean> f12014a;

    static {
        HashMap<String, Boolean> hashMap = new HashMap<>();
        f12014a = hashMap;
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        SharedPreferences d = zn4.d(context);
        Intrinsics.checkNotNull(d);
        b(hashMap, d, "need_update_filter_tips", false);
        b(hashMap, d, "first_enter_double_exposure_album", true);
        b(hashMap, d, "first_using_ai_filter_inner_style", true);
        b(hashMap, d, "first_using_hdr_transform", false);
        b(hashMap, d, "first_using_filter_jiangwen_number_one", true);
        b(hashMap, d, "first_using_filter_jiangwen_number_two", true);
        b(hashMap, d, "first_using_rename_file", false);
        b(hashMap, d, "first_using_highlight", true);
        SharedPreferences f = r8j.f(context, null);
        b(hashMap, f, "pref_first_enter_rotate_clip_state", true);
        b(hashMap, f, "pref_first_enter_senior_editor", true);
    }

    @JvmStatic
    public static final boolean a(String str) {
        Intrinsics.checkNotNullParameter(str, "function");
        HashMap<String, Boolean> hashMap = f12014a;
        if (!hashMap.containsKey(str)) {
            return false;
        }
        Boolean bool = hashMap.get(str);
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        return bool.booleanValue();
    }

    @JvmStatic
    public static final void b(HashMap<String, Boolean> hashMap, SharedPreferences sharedPreferences, String str, boolean z) {
        hashMap.put(str, Boolean.valueOf(sharedPreferences.getBoolean(str, z)));
    }

    @JvmStatic
    public static final void c(String str, boolean z) {
        SharedPreferences.Editor edit;
        Intrinsics.checkNotNullParameter(str, "function");
        HashMap<String, Boolean> hashMap = f12014a;
        if (hashMap.containsKey(str) && !Intrinsics.areEqual(hashMap.get(str), Boolean.valueOf(z))) {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            SharedPreferences d = zn4.d(context);
            if (d == null || (edit = d.edit()) == null) {
                kg8.e("UserConfigUtils", "setFirstUsingStatus failed", null);
                return;
            }
            hashMap.put(str, Boolean.valueOf(z));
            edit.putBoolean(str, z);
            edit.apply();
        }
    }
}
