package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;

/* compiled from: SyncLabelTable.java */
/* loaded from: classes9.dex */
public final class qml implements rw1 {
    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.K("g_db.SyncLabelTable", cfi.a("downDatabase oldVersion: ", i, ", newVersion: ", i2), null);
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.e("g_db.SyncLabelTable", cfi.a("updateDatabase oldVersion: ", i, ", newVersion: ", i2), null);
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS sync_label (_id INTEGER PRIMARY KEY AUTOINCREMENT,_data TEXT,md5 TEXT,added_time INTEGER,version INTEGER,label TEXT);");
    }
}
