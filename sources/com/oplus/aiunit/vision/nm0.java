package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;

/* compiled from: AlbumShortcutTable.kt */
/* loaded from: classes9.dex */
public final class nm0 implements rw1 {
    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE  TABLE IF NOT EXISTS album_shortcut (shortcut_id INTEGER PRIMARY KEY AUTOINCREMENT,shortcut_album_id INTEGER UNIQUE,shortcut_flags INTEGER DEFAULT 0,shortcut_sort INTEGER DEFAULT 0,shortcut_album_name TEXT DEFAULT NULL ) ");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("DROP TRIGGER IF EXISTS  tg_delete_shortcut_album_name  ");
            sQLiteDatabase.execSQL("DROP TRIGGER IF EXISTS  tg_update_shortcut_album_name  ");
        }
        StringBuilder sb = new StringBuilder("CREATE TRIGGER IF NOT EXISTS tg_delete_shortcut_album_name  AFTER DELETE ON album FOR EACH ROW  BEGIN  DELETE FROM album_shortcut");
        sb.append(" WHERE shortcut_album_id = old.album_id AND shortcut_album_id != " + pr4.s() + " AND shortcut_flags & 1 != 1");
        sb.append("; END");
        String sb2 = sb.toString();
        m65.i(sQLiteDatabase, sb2);
        kg8.c("AlbumShortcutTable", 3, new mm0(sb2));
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
