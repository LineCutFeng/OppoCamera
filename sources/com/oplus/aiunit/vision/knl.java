package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;

/* compiled from: SyncOcrTable.java */
/* loaded from: classes9.dex */
public final class knl implements rw1 {
    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.K("g_db.SyncOcrTable", cfi.a("downDatabase oldVersion: ", i, ", newVersion: ", i2), null);
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.e("g_db.SyncOcrTable", cfi.a("updateDatabase oldVersion: ", i, ", newVersion: ", i2), null);
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS sync_ocr (_id INTEGER PRIMARY KEY AUTOINCREMENT,_data TEXT,md5 TEXT,added_time INTEGER,version INTEGER,ocr TEXT);");
    }
}
