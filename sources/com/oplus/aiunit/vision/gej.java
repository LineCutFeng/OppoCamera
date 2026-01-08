package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;

/* compiled from: ScanMultiModalTable.kt */
/* loaded from: classes9.dex */
public final class gej implements rw1 {
    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.K("g_db.ScanMultiModalTable", cfi.a("downDatabase oldVersion: ", i, ", newVersion: ", i2), null);
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.e("g_db.ScanMultiModalTable", nx9.a("updateDatabase oldVersion: ", i, ", newVersion: ", i2, ", sql = CREATE  TABLE IF NOT EXISTS scan_multi_modal (_id INTEGER PRIMARY KEY AUTOINCREMENT,media_id INTEGER UNIQUE,local_media_table_id LONG,_data TEXT,media_type INTEGER,invalid INTEGER DEFAULT 0,is_recycled INTEGER DEFAULT 0,version TEXT,scan_state INTEGER,datetaken LONG);"), null);
        if (sQLiteDatabase != null) {
            ruc.a(sQLiteDatabase, "CREATE  TABLE IF NOT EXISTS scan_multi_modal (_id INTEGER PRIMARY KEY AUTOINCREMENT,media_id INTEGER UNIQUE,local_media_table_id LONG,_data TEXT,media_type INTEGER,invalid INTEGER DEFAULT 0,is_recycled INTEGER DEFAULT 0,version TEXT,scan_state INTEGER,datetaken LONG);", "CREATE INDEX IF NOT EXISTS scan_multi_modal__data_idx on scan_multi_modal(_data)", "CREATE INDEX IF NOT EXISTS scan_multi_modal_media_id_idx on scan_multi_modal(media_id)", "CREATE INDEX IF NOT EXISTS scan_multi_modal_local_media_table_id_idx on scan_multi_modal(local_media_table_id)");
            ruc.a(sQLiteDatabase, "DROP TRIGGER IF EXISTS  multimodal_update_by_local_media_update_data ", "DROP TRIGGER IF EXISTS  multimodal_update_by_local_media_update_data_update_by_local_media_update_invalid ", "DROP TRIGGER IF EXISTS  multimodal_update_by_local_media_update_data_update_by_recycle_media_insert ", "DROP TRIGGER IF EXISTS  multimodal_update_by_local_media_update_data_update_by_recycled0 ");
            sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS  multimodal_data_sync_with_gallery_media_original_data  AFTER UPDATE OF _original_data ON local_media BEGIN  UPDATE scan_multi_modal SET _data = new._original_data WHERE _data = old._original_data; END");
            sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS  multimodal_invalid_sync_with_gallery_media_invalid  AFTER UPDATE OF invalid ON local_media BEGIN  UPDATE scan_multi_modal SET invalid = new.invalid WHERE _data = new._original_data; END");
            sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS  multimodal_is_recycled_sync_with_gallery_media_is_trashed  AFTER UPDATE OF is_trashed ON local_media BEGIN  UPDATE scan_multi_modal SET is_recycled = new.is_trashed WHERE _data = new._original_data; END");
        }
    }
}
