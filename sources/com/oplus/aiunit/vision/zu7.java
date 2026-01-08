package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FileInfoTable.kt */
/* loaded from: classes9.dex */
public final class zu7 implements rw1 {
    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        Intrinsics.checkNotNullParameter(sQLiteDatabase, "db");
        kg8.K("g_db.FileInfoTable", "downDatabase oldVersion: " + i + ", newVersion: " + i2, null);
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        Intrinsics.checkNotNullParameter(sQLiteDatabase, "db");
        kg8.e("g_db.FileInfoTable", "updateDatabase oldVersion: " + i + ", newVersion: " + i2, null);
        sQLiteDatabase.execSQL("CREATE  TABLE IF NOT EXISTS file_info (_id INTEGER PRIMARY KEY AUTOINCREMENT,_data TEXT NOT NULL UNIQUE COLLATE NOCASE,invalid INTEGER DEFAULT 0,is_recycled INTEGER DEFAULT 0,highlight_info TEXT DEFAULT NULL ) ");
        sQLiteDatabase.execSQL("DROP TRIGGER IF EXISTS  file_info_update_by_recycle_media_insert ");
        sQLiteDatabase.execSQL("DROP TRIGGER IF EXISTS  file_info_update_by_recycled0  ");
        sQLiteDatabase.execSQL("DROP TRIGGER IF EXISTS  file_info_update_by_local_media_update_data ");
        ruc.a(sQLiteDatabase, "DROP TRIGGER IF EXISTS  file_info_update_by_local_media_update_invalid ", "CREATE TRIGGER IF NOT EXISTS  file_info_data_sync_with_gallery_media_original_data  AFTER UPDATE OF _original_data ON local_media BEGIN  UPDATE file_info SET _data = new._original_data WHERE _data = old._original_data; END", "CREATE TRIGGER IF NOT EXISTS  file_info_invalid_sync_with_gallery_media_original_data  AFTER UPDATE OF invalid ON local_media BEGIN  UPDATE file_info SET invalid = new.invalid WHERE _data = new._original_data; END", "CREATE TRIGGER IF NOT EXISTS  file_info_is_recycled_sync_with_gallery_media_is_trashed  AFTER UPDATE OF is_trashed ON local_media BEGIN  UPDATE file_info SET is_recycled = new.is_trashed WHERE _data = new._original_data; END");
    }
}
