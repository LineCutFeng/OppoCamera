package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;

/* compiled from: AlbumCountTable.kt */
/* loaded from: classes9.dex */
public final class yd0 implements rw1 {
    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE  TABLE IF NOT EXISTS album_count (_id INTEGER PRIMARY KEY AUTOINCREMENT,bucket_id INTEGER NOT NULL,bucket_path TEXT DEFAULT NULL,count INTEGER NOT NULL,image INTEGER DEFAULT 0,local_image INTEGER DEFAULT 0,local_video INTEGER DEFAULT 0,gif INTEGER DEFAULT 0,jpeg INTEGER DEFAULT 0,heif INTEGER DEFAULT 0 ) ");
        }
        kg8.e("AlbumCountTable", nx9.a("updateDatabase oldVersion: ", i, ", newVersion: ", i2, ", sql = CREATE  TABLE IF NOT EXISTS album_count (_id INTEGER PRIMARY KEY AUTOINCREMENT,bucket_id INTEGER NOT NULL,bucket_path TEXT DEFAULT NULL,count INTEGER NOT NULL,image INTEGER DEFAULT 0,local_image INTEGER DEFAULT 0,local_video INTEGER DEFAULT 0,gif INTEGER DEFAULT 0,jpeg INTEGER DEFAULT 0,heif INTEGER DEFAULT 0 ) "), null);
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
