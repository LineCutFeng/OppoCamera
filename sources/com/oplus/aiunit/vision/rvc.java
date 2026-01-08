package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;

/* compiled from: MemoriesTable.java */
/* loaded from: classes9.dex */
public final class rvc implements rw1, eyj {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f9646a = {"name", "cover_path", "latitude DOUBLE", "longitude", "_data"};

    @Override // com.oplus.aiunit.vision.eyj
    public final String[] a() {
        return f9646a;
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.K("g_db.MemoriesTable", cfi.a("downDatabase oldVersion: ", i, ", newVersion: ", i2), null);
    }

    @Override // com.oplus.aiunit.vision.eyj
    public final String c(ContentValues contentValues, String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1439978388:
                if (str.equals("latitude")) {
                    c = 0;
                    break;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    c = 1;
                    break;
                }
                break;
            case 90810505:
                if (str.equals("_data")) {
                    c = 2;
                    break;
                }
                break;
            case 137365935:
                if (str.equals("longitude")) {
                    c = 3;
                    break;
                }
                break;
            case 1252688813:
                if (str.equals("cover_path")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 3:
                Double asDouble = contentValues.getAsDouble(str);
                if (asDouble != null) {
                    return String.valueOf(ai8.b(asDouble.doubleValue()));
                }
                return null;
            case 1:
                return gm5.f4648a.a(contentValues.getAsString(str));
            case 2:
            case 4:
                return que.b.a(contentValues.getAsString(str));
            default:
                return contentValues.getAsString(str);
        }
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.e("g_db.MemoriesTable", cfi.a("updateDatabase oldVersion: ", i, ", newVersion: ", i2), null);
        if (i < 1502) {
            sQLiteDatabase.execSQL("DROP TRIGGER IF EXISTS  num_of_meta_add ");
        }
        if (i < 16003003) {
            sQLiteDatabase.execSQL("DROP VIEW IF EXISTS memories_setmap_view");
        }
        ruc.a(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS memories_set (_id INTEGER PRIMARY KEY AUTOINCREMENT,name TEXT ,type INTEGER ,taken INTEGER ,is_deleted INTEGER DEFAULT 0 ,group_id TEXT,country TEXT,city TEXT,is_foreign INTEGER,start_time INTEGER,end_time INTEGER,cover_path TEXT,theme TEXT,music TEXT,latitude DOUBLE,longitude DOUBLE,name_type INTEGER,is_notice INTEGER DEFAULT 0,num_of_meta INTEGER DEFAULT 0);", "CREATE INDEX IF NOT EXISTS memories_set_name_idx on memories_set(name)", "CREATE INDEX IF NOT EXISTS memories_set_taken_idx on memories_set(taken)", "CREATE INDEX IF NOT EXISTS memories_set_start_time_idx on memories_set(start_time)");
        ruc.a(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS memories_set_end_time_idx on memories_set(end_time)", "CREATE INDEX IF NOT EXISTS memories_set_cover_path_idx on memories_set(cover_path)", "CREATE INDEX IF NOT EXISTS memories_set_num_of_meta_idx on memories_set(num_of_meta)", "CREATE TABLE IF NOT EXISTS memories_setmap (_data TEXT NOT NULL COLLATE NOCASE,invalid INTEGER DEFAULT 0,is_recycled INTEGER DEFAULT 0,set_id INTEGER,is_cover INTEGER,in_video INTEGER,tag_id INTEGER);");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS memories_setmap__data_idx on memories_setmap(_data)");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS memories_setmap_set_id_idx on memories_setmap(set_id)");
        if (i < 16003003) {
            m65.i(sQLiteDatabase, "ALTER TABLE memories_setmap ADD COLUMN is_big_cover INTEGER DEFAULT 0");
        }
        sQLiteDatabase.execSQL("CREATE VIEW IF NOT EXISTS memories_setmap_view AS SELECT media_id,memories_setmap._data as _data,datetaken,media_type,media_score,(CASE WHEN (is_single_face is null) THEN 0 END) AS is_single_face,set_id,is_big_cover,is_cover,in_video,tag_id FROM memories_setmap LEFT JOIN (SELECT _data,is_single_face FROM scan_face GROUP BY _data) AS scan_face ON memories_setmap._data = scan_face._data INNER JOIN local_media ON memories_setmap._data = local_media._data WHERE " + m65.m("memories_setmap") + " AND memories_setmap.is_recycled = 0 ;");
        sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS  num_of_meta_add  AFTER INSERT ON memories_setmap BEGIN  UPDATE memories_set SET num_of_meta = num_of_meta +  1  WHERE _id = new.set_id AND new.is_recycled = 0 ; END");
        sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS  num_of_meta_delete  AFTER DELETE ON memories_setmap BEGIN  UPDATE memories_set SET num_of_meta = num_of_meta - 1 WHERE _id = old.set_id; END");
        if (i < 841) {
            try {
                sQLiteDatabase.execSQL(" UPDATE memories_set SET num_of_meta = ( SELECT count(*) FROM memories_setmap WHERE memories_set._id = memories_setmap.set_id AND memories_setmap.is_recycled =  0 )");
                sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS  num_of_meta_update  AFTER UPDATE OF is_recycled ON memories_setmap BEGIN  UPDATE memories_set SET num_of_meta = num_of_meta - 1 WHERE _id = old.set_id AND old.is_recycled = 0 AND new.is_recycled = 1; UPDATE memories_set SET num_of_meta = num_of_meta + 1 WHERE _id = old.set_id AND old.is_recycled = 1 AND new.is_recycled = 0; END;");
            } catch (Exception e) {
                mq1.b("createMemoriesSetTrigger, e: ", e, "g_db.MemoriesTable", null);
            }
        }
        ruc.a(sQLiteDatabase, "DROP TRIGGER IF EXISTS  setmap_update_by_invalid ", "DROP TRIGGER IF EXISTS  setmap_update_by_recycled1 ", "DROP TRIGGER IF EXISTS  setmap_update_by_recycled0 ", "CREATE TRIGGER IF NOT EXISTS  setmap_item_delete  AFTER DELETE ON memories_set BEGIN  DELETE FROM memories_setmap WHERE set_id = old._id; END");
        ruc.a(sQLiteDatabase, "CREATE TRIGGER IF NOT EXISTS  memoried_set_invalid_sync_with_gallery_media_invalid  AFTER UPDATE OF invalid ON local_media BEGIN  UPDATE memories_setmap SET invalid = new.invalid WHERE _data = new._original_data; END", "CREATE TRIGGER IF NOT EXISTS  memoried_set_is_recycled_sync_with_gallery_media_is_trashed  AFTER UPDATE OF is_trashed ON local_media BEGIN  UPDATE memories_setmap SET is_recycled = new.is_trashed WHERE _data = new._original_data; END", "DROP TRIGGER IF EXISTS  memoried_set_original_data_with_gallery_original_data ", "CREATE TRIGGER IF NOT EXISTS  memoried_set_original_data_with_gallery_original_data  AFTER UPDATE OF _original_data ON local_media BEGIN  UPDATE memories_setmap SET _data = new._original_data WHERE _data = old._original_data; UPDATE memories_set SET cover_path = new._original_data WHERE cover_path = old._original_data; END");
    }
}
