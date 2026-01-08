package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;

/* compiled from: CloudAllowListTable.java */
/* loaded from: classes9.dex */
public final class od3 implements rw1, eyj {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f7992a = {"_dir_name", "_dir_path", "_meta_data", "_dir_display_name"};

    @Override // com.oplus.aiunit.vision.eyj
    public final String[] a() {
        return f7992a;
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.K("g_db.CloudAllowListTable", cfi.a("downDatabase oldVersion: ", i, ", newVersion: ", i2), null);
    }

    @Override // com.oplus.aiunit.vision.eyj
    public final String c(ContentValues contentValues, String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case 331329628:
                if (str.equals("_dir_name")) {
                    c = 0;
                    break;
                }
                break;
            case 331389430:
                if (str.equals("_dir_path")) {
                    c = 1;
                    break;
                }
                break;
            case 1736280101:
                if (str.equals("_meta_data")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return gm5.f4648a.a(contentValues.getAsString(str));
            case 1:
                return que.b.a(contentValues.getAsString(str));
            case 2:
                return f87.f(contentValues.getAsString(str));
            default:
                return contentValues.getAsString(str);
        }
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.e("g_db.CloudAllowListTable", cfi.a("updateDatabase oldVersion: ", i, ", newVersion: ", i2), null);
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS cloud_allow_list (_id INTEGER PRIMARY KEY AUTOINCREMENT,_dir_name TEXT NOT NULL COLLATE NOCASE,_dir_path TEXT NOT NULL UNIQUE COLLATE NOCASE,_dir_type INTEGER,_dir_file_count INTEGER DEFAULT 0,_dir_content_type INTEGER DEFAULT 50,_create_time INTEGER DEFAULT 0,_update_time INTEGER DEFAULT 0,_modify_time INTEGER DEFAULT 0,_switch_state INTEGER DEFAULT 1,_configStatus INTEGER,_operation INTEGER DEFAULT 0,_global_id TEXT,_meta_data TEXT);");
        if (i < 804) {
            try {
                sQLiteDatabase.execSQL("ALTER TABLE cloud_allow_list ADD COLUMN _dir_display_name TEXT DEFAULT NULL");
            } catch (Exception e) {
                kg8.o("g_db.CloudAllowListTable", "addColumnDirDisplayName: ", e);
            }
            try {
                sQLiteDatabase.execSQL("ALTER TABLE cloud_allow_list ADD COLUMN _sys_version INTEGER DEFAULT 0");
            } catch (Exception e2) {
                kg8.o("g_db.CloudAllowListTable", "addColumnSysVersion: ", e2);
            }
        }
        if (i < 805) {
            kg8.e("g_db.CloudAllowListTable", "updateDatabase clearCloudAllowConfigTable", null);
            try {
                sQLiteDatabase.execSQL("DELETE FROM cloud_allow_list");
            } catch (Exception e3) {
                kg8.o("g_db.CloudAllowListTable", "clearCloudAllowConfigTable: ", e3);
            }
        }
    }
}
