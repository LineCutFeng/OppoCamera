package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;

/* compiled from: LockedPicturesTable.java */
/* loaded from: classes9.dex */
public final class jzb implements rw1, eyj {
    @Override // com.oplus.aiunit.vision.eyj
    public final String[] a() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.e("g_db.LockedPicturesTable", cfi.a("downDatabase oldVersion: ", i, ", newVersion: ", i2), null);
    }

    @Override // com.oplus.aiunit.vision.eyj
    public final String c(ContentValues contentValues, String str) {
        return contentValues.getAsString(str);
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.e("g_db.LockedPicturesTable", cfi.a("updateDatabase oldVersion: ", i, ", newVersion: ", i2), null);
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS locked_pictures (_id INTEGER PRIMARY KEY AUTOINCREMENT,media_id INTEGER UNIQUE);");
    }
}
