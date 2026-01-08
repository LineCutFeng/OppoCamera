package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;

/* compiled from: SyncFaceTable.java */
/* loaded from: classes9.dex */
public final class lml implements rw1 {
    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.K("g_db.SyncFaceTable", cfi.a("downDatabase oldVersion: ", i, ", newVersion: ", i2), null);
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.e("g_db.SyncFaceTable", cfi.a("updateDatabase oldVersion: ", i, ", newVersion: ", i2), null);
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS sync_face_request (_id INTEGER PRIMARY KEY AUTOINCREMENT,_data TEXT,no_face INTEGER,thumb_width INTEGER,thumb_height INTEGER,group_id LONG,group_name TEXT,group_visible INTEGER,is_manual INTEGER,manual_date INTEGER,rect_left INTEGER,rect_top INTEGER,rect_right INTEGER,rect_bottom INTEGER,is_chosen INTEGER);");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS scan_face_response (_id INTEGER PRIMARY KEY AUTOINCREMENT,_data TEXT,no_face INTEGER,thumb_width INTEGER,thumb_height INTEGER,group_id LONG,group_name TEXT,group_visible INTEGER,is_manual INTEGER,manual_date INTEGER,rect_left INTEGER,rect_top INTEGER,rect_right INTEGER,rect_bottom INTEGER,is_chosen INTEGER);");
    }
}
