package com.oplus.aiunit.vision;

import kotlin.jvm.JvmStatic;

/* compiled from: RecyclePrefUtils.java */
/* loaded from: classes10.dex */
public final class yli {
    @JvmStatic
    public static void a(boolean z) {
        zt4.f13129a.getSharedPreferences("globle_read_shared_preference", 0).edit().putBoolean("pref_recycle_restore_status_key", z).apply();
    }
}
