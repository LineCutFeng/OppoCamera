package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;

/* compiled from: LocalInsertStateUtils.java */
@Deprecated
/* loaded from: classes9.dex */
public final class awb {

    /* renamed from: a  reason: collision with root package name */
    public static volatile SharedPreferences f2120a = null;
    public static volatile boolean b = false;

    public static void a(boolean z) {
        if (b != z) {
            Context context = zt4.f13129a;
            if (f2120a == null) {
                synchronized (awb.class) {
                    if (f2120a == null) {
                        f2120a = context.getSharedPreferences("gallery_cloud_config_info", 0);
                    }
                }
            }
            SharedPreferences.Editor edit = f2120a.edit();
            edit.putBoolean("key_sync_insert_data_close_switch", z);
            edit.apply();
            b = z;
        }
    }
}
