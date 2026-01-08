package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;

/* compiled from: ComponentPrefUtils.java */
/* loaded from: classes8.dex */
public final class zn4 {
    public static void a(Context context) {
        SharedPreferences.Editor edit = r8j.f(context, "pref_component").edit();
        edit.remove("label_component_version");
        edit.remove("label_list_version");
        edit.remove("label_list_md5");
        edit.remove("label_model_md5");
        edit.remove("label_main_db_md5");
        edit.remove("label_name_zip_md5");
        edit.remove("rejected_label_component_version");
        edit.remove("updating_label_component_version");
        edit.remove("rejected_label_list_version");
        edit.remove("updating_label_list_version");
        edit.remove("updating_label_list_md5");
        edit.remove("updating_label_model_md5");
        edit.remove("updating_label_main_db_md5");
        edit.remove("updating_label_name_zip_md5");
        edit.remove("updating_label_so_md5");
        edit.remove("updating_label_jni_md5");
        edit.remove("need_update_label_feature");
        edit.remove("has_label_data_update_success");
        edit.remove("has_label_list_change");
        edit.remove("has_label_component_version_degrade");
        edit.remove("has_label_list_version_degrade");
        edit.remove("label_init_failed_time");
        edit.remove("label_list_init_failed_time");
        edit.apply();
    }

    public static boolean b(Context context, String str, boolean z) {
        return r8j.b(context, "pref_component", str, z);
    }

    public static int c(Context context, String str, int i) {
        return r8j.d(context, "pref_component", str, i);
    }

    public static SharedPreferences d(Context context) {
        return r8j.f(context, "pref_component");
    }

    public static void e(Context context, String str, boolean z) {
        r8j.h(context, "pref_component", str, z);
    }

    public static void f(Context context, String str, int i) {
        r8j.j(context, "pref_component", str, i);
    }
}
