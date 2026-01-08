package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;

/* compiled from: DownloadUrlTable.java */
/* loaded from: classes9.dex */
public final class zt5 implements rw1, eyj {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f13130a = {"_data"};

    @Override // com.oplus.aiunit.vision.eyj
    public final String[] a() {
        return f13130a;
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.K("g_db.DownloadUrlTable", cfi.a("downDatabase oldVersion: ", i, ", newVersion: ", i2), null);
    }

    @Override // com.oplus.aiunit.vision.eyj
    public final String c(ContentValues contentValues, String str) {
        str.getClass();
        if (!str.equals("_data")) {
            return contentValues.getAsString(str);
        }
        return que.b.a(contentValues.getAsString(str));
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.e("g_db.DownloadUrlTable", cfi.a("updateDatabase oldVersion: ", i, ", newVersion: ", i2), null);
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS download_url (_id INTEGER PRIMARY KEY AUTOINCREMENT,_size INTEGER DEFAULT 0,content_url INTEGER,_data INTEGER,etag INTEGER,hash_code INTEGER,last_access INTEGER,last_updated INTEGER);");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS download_url_hash_code_idx on download_url(hash_code)");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS download_url_last_access_idx on download_url(last_access)");
    }
}
