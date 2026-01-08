package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;

/* compiled from: PhotoAllowListTable.java */
/* loaded from: classes9.dex */
public final class j6f implements rw1, eyj {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f5776a = {"folder_path"};

    @Override // com.oplus.aiunit.vision.eyj
    public final String[] a() {
        return f5776a;
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.K("g_db.PhotoAllowListTable", cfi.a("downDatabase oldVersion: ", i, ", newVersion: ", i2), null);
    }

    @Override // com.oplus.aiunit.vision.eyj
    public final String c(ContentValues contentValues, String str) {
        str.getClass();
        if (!str.equals("folder_path")) {
            return contentValues.getAsString(str);
        }
        return que.b.a(contentValues.getAsString(str));
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.e("g_db.PhotoAllowListTable", cfi.a("updateDatabase oldVersion: ", i, ", newVersion: ", i2), null);
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS photo_allow_list (_id INTEGER PRIMARY KEY AUTOINCREMENT,folder_path TEXT,media_type INTEGER);");
    }
}
