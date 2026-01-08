package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;

/* compiled from: GeoConfigTable.java */
/* loaded from: classes9.dex */
public final class mw8 implements rw1, eyj {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f7356a = {"name", "matchs", "match_levels", "transforms", "block", "copy", "move"};

    @Override // com.oplus.aiunit.vision.eyj
    public final String[] a() {
        return f7356a;
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.K("g_db.GeoConfigTable", cfi.a("downDatabase oldVersion: ", i, ", newVersion: ", i2), null);
    }

    @Override // com.oplus.aiunit.vision.eyj
    public final String c(ContentValues contentValues, String str) {
        return contentValues.getAsString(str);
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.e("g_db.GeoConfigTable", cfi.a("updateDatabase oldVersion: ", i, ", newVersion: ", i2), null);
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS geo_config_list (_id INTEGER PRIMARY KEY AUTOINCREMENT,name TEXT NOT NULL UNIQUE,matchs TEXT NOT NULL, match_levels TEXT NOT NULL, transforms TEXT,block TEXT,copy TEXT,move TEXT,keep_show TEXT);");
    }
}
