package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;

/* compiled from: AlbumGroupTable.kt */
/* loaded from: classes9.dex */
public final class og0 implements rw1 {
    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE  TABLE IF NOT EXISTS album_group (group_id INTEGER PRIMARY KEY AUTOINCREMENT,group_name TEXT DEFAULT NULL,group_sort INTEGER DEFAULT 0,group_display INTEGER DEFAULT 1 ) ");
        }
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
