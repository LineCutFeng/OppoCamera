package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;

/* compiled from: MigrateManager.java */
/* loaded from: classes9.dex */
public final class p0d {
    public static final p0d c = new p0d();

    /* renamed from: a  reason: collision with root package name */
    public int f8301a;
    public boolean b = false;

    public p0d() {
        this.f8301a = 0;
        int a2 = r0d.a(zt4.f13129a, "pref_db_migrate_version", 0);
        this.f8301a = a2;
        if (a2 == 0 && zt4.f13129a.getSharedPreferences("pref_migrate", 0).getBoolean("pref_db_migrate_done", false)) {
            this.f8301a = 1;
            SharedPreferences.Editor edit = zt4.f13129a.getSharedPreferences("pref_migrate", 0).edit();
            edit.putInt("pref_db_migrate_version", 1);
            edit.apply();
        }
    }

    public final void a(Context context) {
        boolean z;
        if (context == null) {
            kg8.l("g_db.MigrateManager", 5, "[checkMigrate] context is null", null);
            return;
        }
        while (true) {
            try {
                if (this.f8301a == 5) {
                    z = true;
                } else {
                    z = false;
                }
                kg8.e("g_db.MigrateManager", "needMigrate, migrateDone: " + z, null);
                if (!z) {
                    this.b = true;
                    b(context);
                } else {
                    return;
                }
            } catch (Exception e) {
                kg8.l("g_db.MigrateManager", 5, "[checkMigrate] doMigrate failed, e: " + e, null);
                return;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:47:0x01ea  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(android.content.Context r21) {
        /*
        // Method dump skipped, instructions count: 722
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.p0d.b(android.content.Context):void");
    }
}
