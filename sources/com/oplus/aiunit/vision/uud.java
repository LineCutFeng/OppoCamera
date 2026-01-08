package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;

/* compiled from: OcrPagesTable.java */
/* loaded from: classes9.dex */
public final class uud implements rw1 {
    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.K("g_db.OcrPagesTable", cfi.a("downDatabase oldVersion: ", i, ", newVersion: ", i2), null);
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.e("g_db.OcrPagesTable", cfi.a("updateDatabase oldVersion: ", i, ", newVersion: ", i2), null);
        sQLiteDatabase.execSQL("CREATE  VIRTUAL  TABLE IF NOT EXISTS ocr_pages_v2 USING fts4 (_data,invalid,is_recycled,content,is_sync,model_version,tokenize=icu zh_CN);");
        sQLiteDatabase.execSQL("DROP TRIGGER IF EXISTS  ocr_update_by_invalid ");
        sQLiteDatabase.execSQL("DROP TRIGGER IF EXISTS  ocr_update_by_recycled1 ");
        sQLiteDatabase.execSQL("DROP TRIGGER IF EXISTS  ocr_update_by_recycled0  ");
        sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS  orc_invalid_sync_with_gallery_media_invalid  AFTER UPDATE OF invalid ON local_media BEGIN  UPDATE ocr_pages_v2 SET invalid = new.invalid WHERE _data = new._original_data; END");
        sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS  ocr_is_recycled_sync_with_gallery_media_is_trashed  AFTER UPDATE OF is_trashed ON local_media BEGIN  UPDATE ocr_pages_v2 SET is_recycled = new.is_trashed WHERE _data = new._original_data; END");
    }
}
