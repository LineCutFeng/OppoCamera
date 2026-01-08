package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;

/* compiled from: AlbumNameMultiLangTable.java */
/* loaded from: classes9.dex */
public final class eh0 implements rw1, eyj {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f3681a = {"folder_path", "name_en", "name_ch", "name_tw", "custom_name", "rename_time"};

    @Override // com.oplus.aiunit.vision.eyj
    public final String[] a() {
        return f3681a;
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.K("g_db.AlbumNameMultiLangTable", cfi.a("downDatabase oldVersion: ", i, ", newVersion: ", i2), null);
    }

    @Override // com.oplus.aiunit.vision.eyj
    public final String c(ContentValues contentValues, String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1777719655:
                if (str.equals("custom_name")) {
                    c = 0;
                    break;
                }
                break;
            case 110662998:
                if (str.equals("folder_path")) {
                    c = 1;
                    break;
                }
                break;
            case 1721951897:
                if (str.equals("name_ch")) {
                    c = 2;
                    break;
                }
                break;
            case 1721951965:
                if (str.equals("name_en")) {
                    c = 3;
                    break;
                }
                break;
            case 1721952439:
                if (str.equals("name_tw")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 2:
            case 3:
            case 4:
                return gm5.f4648a.a(contentValues.getAsString(str));
            case 1:
                return que.b.a(contentValues.getAsString(str));
            default:
                return contentValues.getAsString(str);
        }
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.e("g_db.AlbumNameMultiLangTable", cfi.a("updateDatabase oldVersion: ", i, ", newVersion: ", i2), null);
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS album_name_multi_language (_id INTEGER PRIMARY KEY AUTOINCREMENT,folder_path TEXT,bucket_id INTEGER NOT NULL, name_en TEXT,name_ch TEXT,name_tw TEXT);");
        if (i < 804) {
            try {
                sQLiteDatabase.execSQL("ALTER TABLE album_name_multi_language ADD COLUMN custom_name TEXT DEFAULT NULL");
                sQLiteDatabase.execSQL("ALTER TABLE album_name_multi_language ADD COLUMN rename_time LONG DEFAULT 0");
            } catch (Exception e) {
                kg8.o("g_db.AlbumNameMultiLangTable", "updateDatabase: ", e);
            }
        }
    }
}
