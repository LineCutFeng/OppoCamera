package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;
import kotlin.Unit;

/* compiled from: SeniorMediaTable.kt */
/* loaded from: classes9.dex */
public final class zwj implements rw1 {
    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.K("SeniorMediaTable", cfi.a("downDatabase oldVersion: ", i, ", newVersion: ", i2), null);
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        Unit unit;
        kg8.K("SeniorMediaTable", cfi.a("updateDatabase oldVersion: ", i, ", newVersion: ", i2), null);
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS senior_media (_id INTEGER PRIMARY KEY AUTOINCREMENT,_data TEXT NOT NULL UNIQUE,senior_score FLOAT,similar_group_id INTEGER,version INTEGER);");
            sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS senior_media__data_idx on senior_media(_data)");
            if (i < 1308) {
                ruc.a(sQLiteDatabase, "ALTER TABLE senior_media ADD COLUMN ssa_quality_score FLOAT", "ALTER TABLE senior_media ADD COLUMN ssa_quality_score_version INTEGER", "ALTER TABLE senior_media ADD COLUMN senior_top_label_id INTEGER", "ALTER TABLE senior_media ADD COLUMN senior_result INTEGER");
                sQLiteDatabase.execSQL("ALTER TABLE senior_media ADD COLUMN senior_result_version TEXT");
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.K("SeniorMediaTable", "updateDatabase db is null.", null);
        }
    }
}
