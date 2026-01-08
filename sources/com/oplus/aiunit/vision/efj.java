package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SceneCrashTable.kt */
/* loaded from: classes9.dex */
public final class efj implements rw1 {
    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        Intrinsics.checkNotNullParameter(sQLiteDatabase, "db");
        kg8.K("g_db.SceneCrashTable", "downDatabase oldVersion: " + i + ", newVersion: " + i2, null);
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        Intrinsics.checkNotNullParameter(sQLiteDatabase, "db");
        kg8.e("g_db.SceneCrashTable", "updateDatabase oldVersion: " + i + ", newVersion: " + i2, null);
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS scene_crash (_id INTEGER PRIMARY KEY AUTOINCREMENT,scene TEXT,carried_msg TEXT,crash_time LONG,strerror TEXT,backtrace TEXT,si_signo INTEGER,si_errno INTEGER,si_code INTEGER,si_tid INTEGER,si_overrun INTEGER,si_pid INTEGER,si_uid INTEGER,si_status INTEGER,si_band LONG,si_fd INTEGER);");
    }
}
