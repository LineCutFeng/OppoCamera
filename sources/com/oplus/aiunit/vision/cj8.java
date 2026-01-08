package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;

/* compiled from: GalleryBlockListTable.java */
/* loaded from: classes9.dex */
public final class cj8 implements rw1 {
    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.K("g_db.GalleryBlockListTable", cfi.a("downDatabase oldVersion: ", i, ", newVersion: ", i2), null);
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.e("g_db.GalleryBlockListTable", cfi.a("updateDatabase oldVersion: ", i, ", newVersion: ", i2), null);
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS gallery_block_list (_id INTEGER PRIMARY KEY AUTOINCREMENT,folder_path TEXT,bucket_id INTEGER NOT NULL,is_force INTEGER,date_modified INTEGER);");
    }
}
