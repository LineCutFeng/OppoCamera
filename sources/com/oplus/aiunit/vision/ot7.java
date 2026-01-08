package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;

/* compiled from: FestivalTable.java */
/* loaded from: classes9.dex */
public final class ot7 implements rw1 {
    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.K("g_db.FestivalTable", cfi.a("downDatabase oldVersion: ", i, ", newVersion: ", i2), null);
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.e("g_db.FestivalTable", cfi.a("updateDatabase oldVersion: ", i, ", newVersion: ", i2), null);
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS festival (_id INTEGER PRIMARY KEY AUTOINCREMENT,is_force INTEGER,date TEXT,festival_name TEXT,level INTEGER,festival_nick_name TEXT,type INTEGER,country_name TEXT,country_nick_name TEXT,region TEXT,filterType INTEGER DEFAULT 0);");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS festival_date_idx on festival(date)");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS festival_region_idx on festival(region)");
        if (i < 1319) {
            m65.i(sQLiteDatabase, "ALTER TABLE festival ADD COLUMN filterType INTEGER DEFAULT 0");
        }
    }
}
