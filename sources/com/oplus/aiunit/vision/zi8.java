package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;

/* compiled from: GalleryAllowListTable.java */
/* loaded from: classes9.dex */
public final class zi8 implements rw1 {
    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.K("g_db.GalleryAllowListTable", cfi.a("downDatabase oldVersion: ", i, ", newVersion: ", i2), null);
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.e("g_db.GalleryAllowListTable", cfi.a("updateDatabase oldVersion: ", i, ", newVersion: ", i2), null);
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS gallery_allow_list (_id INTEGER PRIMARY KEY AUTOINCREMENT,folder_path TEXT,bucket_id INTEGER NOT NULL,is_force INTEGER,media_type INTEGER,album_type INTEGER,set_order INTEGER,fix_show INTEGER,merge_flag INTEGER);");
    }
}
