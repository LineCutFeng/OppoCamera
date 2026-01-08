package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WidgetTable.kt */
/* loaded from: classes9.dex */
public final class f3o implements rw1, eyj {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f3956a = {"last_display_data", "_data"};

    @Override // com.oplus.aiunit.vision.eyj
    public final String[] a() {
        return f3956a;
    }

    @Override // com.oplus.aiunit.vision.eyj
    public final String c(ContentValues contentValues, String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(contentValues, "values");
        Intrinsics.checkNotNullParameter(str, "key");
        if (Intrinsics.areEqual(str, "last_display_data")) {
            z = true;
        } else {
            z = Intrinsics.areEqual(str, "_data");
        }
        if (z) {
            return que.b.a(contentValues.getAsString(str));
        }
        return contentValues.getAsString(str);
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.e("g_db.WidgetTable", cfi.a("updateDatabase oldVersion: ", i, ", newVersion: ", i2), null);
        if (i == 1204) {
            if (sQLiteDatabase != null) {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS widget_set");
            }
            if (sQLiteDatabase != null) {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS widget_display_list");
            }
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS widget_set (_id INTEGER PRIMARY KEY AUTOINCREMENT,widget_code TEXT UNIQUE,mode INTEGER DEFAULT 0,last_display_data TEXT,dirty INTEGER DEFAULT 0,display_count_info TEXT);");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS widget_display_list (_id INTEGER PRIMARY KEY AUTOINCREMENT,_data TEXT,display_list_id TEXT,invalid INTEGER DEFAULT 0);");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL(nr4.a("widget_set", "widget_code"));
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL(nr4.a("widget_display_list", "_data"));
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("DROP TRIGGER IF EXISTS  widget_update_by_local_media_update_data ");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("DROP TRIGGER IF EXISTS  widget_update_by_local_media_update_orientation ");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("DROP TRIGGER IF EXISTS  widget_update_by_local_media_update_size ");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("DROP TRIGGER IF EXISTS  widget_update_by_local_media_invalid ");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("DROP TRIGGER IF EXISTS  widget_update_by_local_media_delete ");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS  widget_last_display_data_and_data_sycn_with_gallery_media_original_data  AFTER UPDATE OF _original_data ON local_media BEGIN  UPDATE widget_set SET last_display_data = new._original_data WHERE last_display_data = old._original_data; UPDATE widget_display_list SET _data = new._original_data WHERE _data = old._original_data; END");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS  widget_set_dirty_by_gallery_media_update_orientation  AFTER UPDATE OF orientation ON local_media BEGIN  UPDATE widget_set SET dirty = 1  WHERE last_display_data = new._original_data; END");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS  widget_set_dirty_by_gallery_media_update_size  AFTER UPDATE OF _size ON local_media BEGIN  UPDATE widget_set SET dirty = 1  WHERE last_display_data = new._original_data; END");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS  widget_update_by_gallery_media_invalid  AFTER UPDATE OF invalid ON local_media BEGIN  UPDATE widget_set SET dirty = 1  WHERE new.invalid != 0 AND last_display_data = new._original_data; UPDATE widget_display_list SET invalid = 1 WHERE new.invalid != 0 AND _data = new._original_data AND invalid != 2; END");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS  widget_update_by_galley_media_delete  AFTER DELETE ON local_media BEGIN  UPDATE widget_set SET dirty = 1  WHERE last_display_data = old._original_data; UPDATE widget_display_list SET invalid = 1 WHERE _data = old._original_data AND invalid != 2; END");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS  widght_update_by_gallery_media_is_trashed  AFTER UPDATE OF is_trashed ON local_media WHEN new.is_trashed = 1 BEGIN  UPDATE widget_set SET dirty = 1  WHERE last_display_data = old._original_data; UPDATE widget_display_list SET invalid = 1 WHERE _data = old._original_data AND invalid != 2; END");
        }
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
