package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;

/* compiled from: AlbumHideOnTimeLinePageTable.kt */
/* loaded from: classes9.dex */
public final class ah0 implements rw1 {
    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS album_hide_on_time_line_page (_id INTEGER PRIMARY KEY AUTOINCREMENT,album_id INTEGER,relative_path TEXT DEFAULT NULL);");
        }
        kg8.b("AlbumHideOnTimeLinePageTable", 3, nx9.a("updateDatabase oldVersion: ", i, ", newVersion: ", i2, ", sql = CREATE TABLE IF NOT EXISTS album_hide_on_time_line_page (_id INTEGER PRIMARY KEY AUTOINCREMENT,album_id INTEGER,relative_path TEXT DEFAULT NULL);"));
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
