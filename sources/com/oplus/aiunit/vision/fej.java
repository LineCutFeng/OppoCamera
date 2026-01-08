package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;

/* compiled from: ScanLabelTable.java */
/* loaded from: classes9.dex */
public final class fej implements rw1 {
    public static void a(SQLiteDatabase sQLiteDatabase, boolean z) {
        String str;
        if (z) {
            str = "scan_label_backup";
        } else {
            str = "scan_label";
        }
        try {
            sQLiteDatabase.execSQL("ALTER TABLE " + str + " ADD COLUMN is_manual INTEGER DEFAULT 0");
        } catch (Exception e) {
            k85.b("addColumn, e: ", e, "g_db.ScanLabelTable");
        }
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.K("g_db.ScanLabelTable", cfi.a("downDatabase oldVersion: ", i, ", newVersion: ", i2), null);
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.e("g_db.ScanLabelTable", cfi.a("updateDatabase oldVersion: ", i, ", newVersion: ", i2), null);
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS scan_label (_id INTEGER PRIMARY KEY AUTOINCREMENT,_data TEXT,media_type INTEGER,invalid INTEGER DEFAULT 0,is_recycled INTEGER DEFAULT 0,scene_id INTEGER,score FLOAT,is_sync INTEGER);");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS scan_label_backup (_id INTEGER PRIMARY KEY AUTOINCREMENT,_data TEXT,media_type INTEGER,invalid INTEGER DEFAULT 0,is_recycled INTEGER DEFAULT 0,scene_id INTEGER,score FLOAT,is_sync INTEGER);");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS scan_label__data_idx on scan_label(_data)");
        ruc.a(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS scan_label_scene_id_idx on scan_label(scene_id)", "DROP TRIGGER IF EXISTS  label_update_by_invalid ", "DROP TRIGGER IF EXISTS  label_update_by_recycled1 ", "DROP TRIGGER IF EXISTS  label_update_by_recycled0 ");
        sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS  label_invalid_sync_with_gallery_media_invalid  AFTER UPDATE OF invalid ON local_media BEGIN  UPDATE scan_label SET invalid = new.invalid WHERE _data = new._original_data; END");
        sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS  label_is_recycled_sync_with_gallery_media_is_trashed  AFTER UPDATE OF is_trashed ON local_media BEGIN  UPDATE scan_label SET is_recycled = new.is_trashed WHERE _data = new._original_data; END");
        if (i < 842) {
            a(sQLiteDatabase, false);
            a(sQLiteDatabase, true);
        }
    }
}
