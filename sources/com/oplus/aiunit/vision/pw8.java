package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;

/* compiled from: GeoPreUtils.java */
/* loaded from: classes8.dex */
public final class pw8 {

    /* renamed from: a  reason: collision with root package name */
    public static volatile SharedPreferences f8719a;

    public static SharedPreferences a(Context context) {
        if (f8719a == null) {
            synchronized (pw8.class) {
                if (f8719a == null) {
                    f8719a = context.getSharedPreferences("geo_table_configs", 0);
                }
            }
        }
        return f8719a;
    }

    public static void b(Context context, String str, String str2) {
        SharedPreferences.Editor edit = a(context).edit();
        edit.putString(str, str2);
        edit.apply();
    }
}
