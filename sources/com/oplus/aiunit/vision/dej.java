package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;

/* compiled from: ScanFaceTable.java */
/* loaded from: classes9.dex */
public final class dej implements rw1 {
    public static void a(SQLiteDatabase sQLiteDatabase, boolean z) {
        String str;
        if (z) {
            str = "scan_face_backup";
        } else {
            str = "scan_face";
        }
        c(sQLiteDatabase, str, "face_landmark", " TEXT");
        c(sQLiteDatabase, str, "face_landmark_visible", " BLOB");
        c(sQLiteDatabase, str, "face_quality", " INTEGER");
        c(sQLiteDatabase, str, "eye_open_width", " FLOAT");
        c(sQLiteDatabase, str, "face_pixel_mean", " FLOAT");
        c(sQLiteDatabase, str, "face_expression_score", " FLOAT");
        c(sQLiteDatabase, str, "happy_score", " FLOAT");
        c(sQLiteDatabase, str, "expression_detail", " INTEGER");
        c(sQLiteDatabase, str, "emotion", " INTEGER");
    }

    public static void c(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3) {
        m65.i(sQLiteDatabase, k73.b("ALTER TABLE ", str, " ADD COLUMN ", str2, str3));
    }

    public static void e(SQLiteDatabase sQLiteDatabase, boolean z) {
        String str;
        if (z) {
            str = "scan_face_backup";
        } else {
            str = "scan_face";
        }
        try {
            c(sQLiteDatabase, str, "face_cover_score", " FLOAT");
            c(sQLiteDatabase, str, "face_cover_expression", " FLOAT");
        } catch (Exception e) {
            kg8.l("g_db.ScanFaceTable", 3, "addCoverScoreColumn, e: " + e, null);
        }
    }

    public static void f(SQLiteDatabase sQLiteDatabase, boolean z) {
        String str;
        if (z) {
            str = "scan_face_backup";
        } else {
            str = "scan_face";
        }
        try {
            c(sQLiteDatabase, str, "relation_type", " INTEGER DEFAULT 1");
            c(sQLiteDatabase, str, "custom_relation", " TEXT");
            c(sQLiteDatabase, str, "is_hide", " INTEGER DEFAULT 0");
        } catch (Exception e) {
            kg8.l("g_db.ScanFaceTable", 3, "addRelationColumn, e: " + e, null);
        }
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.K("g_db.ScanFaceTable", cfi.a("downDatabase oldVersion: ", i, ", newVersion: ", i2), null);
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.e("g_db.ScanFaceTable", cfi.a("updateDatabase oldVersion: ", i, ", newVersion: ", i2), null);
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS scan_face (_id INTEGER PRIMARY KEY AUTOINCREMENT,_data TEXT,media_type INTEGER,invalid INTEGER DEFAULT 0,is_recycled INTEGER DEFAULT 0,no_face INTEGER,thumb_width INTEGER,thumb_height INTEGER,group_id INTEGER,group_name TEXT,group_visible INTEGER,has_big_face INTEGER,feature BLOB,score FLOAT,yaw FLOAT,pitch FLOAT,roll FLOAT,eye_dist FLOAT,age INTEGER,sex INTEGER,race INTEGER,skin INTEGER,luminance FLOAT,rect_left INTEGER,rect_top INTEGER,rect_right INTEGER,rect_bottom INTEGER,best_score FLOAT,is_chosen INTEGER,is_default_cover INTEGER,is_small_face INTEGER,is_single_face INTEGER,face_scan_date INTEGER,group_date INTEGER,is_manual INTEGER,manual_date INTEGER,model_version INTEGER,is_group_on_cloud INTEGER DEFAULT 0,face_visible INTEGER DEFAULT 1,face_removable INTEGER DEFAULT 0,handle_state INTEGER DEFAULT 0);");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS scan_face_backup (_id INTEGER PRIMARY KEY AUTOINCREMENT,_data TEXT,media_type INTEGER,invalid INTEGER DEFAULT 0,is_recycled INTEGER DEFAULT 0,no_face INTEGER,thumb_width INTEGER,thumb_height INTEGER,group_id INTEGER,group_name TEXT,group_visible INTEGER,has_big_face INTEGER,feature BLOB,score FLOAT,yaw FLOAT,pitch FLOAT,roll FLOAT,eye_dist FLOAT,age INTEGER,sex INTEGER,race INTEGER,skin INTEGER,luminance FLOAT,rect_left INTEGER,rect_top INTEGER,rect_right INTEGER,rect_bottom INTEGER,best_score FLOAT,is_chosen INTEGER,is_default_cover INTEGER,is_small_face INTEGER,is_single_face INTEGER,face_scan_date INTEGER,group_date INTEGER,is_manual INTEGER,manual_date INTEGER,model_version INTEGER,is_group_on_cloud INTEGER DEFAULT 0,face_visible INTEGER DEFAULT 1,face_removable INTEGER DEFAULT 0,handle_state INTEGER DEFAULT 0);");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS scan_face__data_idx on scan_face(_data)");
        ruc.a(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS scan_face_group_id_idx on scan_face(group_id)", "CREATE INDEX IF NOT EXISTS scan_face_group_name_idx on scan_face(group_name)", "CREATE INDEX IF NOT EXISTS scan_face_score_idx on scan_face(score)", "CREATE INDEX IF NOT EXISTS scan_face_age_idx on scan_face(age)");
        ruc.a(sQLiteDatabase, "DROP TRIGGER IF EXISTS  face_update_by_recycled0 ", "DROP TRIGGER IF EXISTS  face_update_by_recycled1 ", "DROP TRIGGER IF EXISTS  face_update_by_invalid ", "CREATE TRIGGER IF NOT EXISTS  face_update_by_local_media_invalid  AFTER UPDATE OF invalid ON local_media BEGIN  UPDATE scan_face SET invalid = new.invalid WHERE _data = new._original_data; END");
        sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS  face_is_recycled_sync_with_gallery_media_is_trashed  AFTER UPDATE OF is_trashed ON local_media BEGIN  UPDATE scan_face SET is_recycled = new.is_trashed WHERE _data = new._original_data; END");
        sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS  face_delete_after_local_delete  AFTER DELETE ON local_media BEGIN  DELETE FROM scan_face WHERE _data = old._original_data; END");
        if (i < 1524) {
            a(sQLiteDatabase, false);
            a(sQLiteDatabase, true);
            kg8.e("g_db.ScanFaceTable", "updateTable, update end", null);
        }
        if (i < 1524) {
            f(sQLiteDatabase, false);
            f(sQLiteDatabase, true);
            e(sQLiteDatabase, false);
            e(sQLiteDatabase, true);
            kg8.e("g_db.ScanFaceTable", "addCoverScoreColumn, update end", null);
        }
        if (i < 1524) {
            kg8.b("g_db.ScanFaceTable", 3, "DROP VIEW scan_face_view.");
            sQLiteDatabase.execSQL("DROP VIEW IF EXISTS scan_face_view");
        }
        sQLiteDatabase.execSQL("CREATE VIEW IF NOT EXISTS scan_face_view AS SELECT scan_face._id AS _id,media_id,date_modified,datetaken,scan_face.media_type AS media_type,crop_rect,codec_type,thumb_width,thumb_height,group_id,feature,score,yaw,pitch,roll,eye_dist,age,rect_left,rect_top,rect_right,rect_bottom,best_score,is_chosen,is_default_cover,is_small_face, face_cover_score,face_cover_expression,local_media._id AS local_id FROM scan_face INNER JOIN local_media ON local_media._data = scan_face._data WHERE " + m65.m("scan_face") + " AND is_hide = 0  AND is_recycled = 0  AND no_face = 0  AND group_id > 2 AND media_id > 0 ;");
        if (i < 1524) {
            kg8.b("g_db.ScanFaceTable", 3, "DROP VIEW scan_face_group_view");
            sQLiteDatabase.execSQL("DROP VIEW IF EXISTS scan_face_group_view");
        }
        sQLiteDatabase.execSQL("CREATE VIEW IF NOT EXISTS scan_face_group_view AS SELECT group_visible, has_big_face, group_name, group_id, is_single_face, is_manual, manual_date, scan_face.media_type AS media_type, COUNT(DISTINCT(scan_face._data)) AS num_all_faces, COUNT(DISTINCT(CASE WHEN (scan_face.media_type = 1) THEN media_id END)) AS num_image_faces,  COUNT(DISTINCT(CASE WHEN (scan_face.media_type = 3) THEN media_id END)) AS num_video_faces,  SUM(CASE WHEN (is_small_face=0) THEN 1 ELSE 0 END) AS num_big_faces,  AVG(age) AS avg_age,relation_type,custom_relation FROM scan_face INNER JOIN local_media ON local_media._data = scan_face._data WHERE scan_face.invalid = 0  AND scan_face.is_recycled = 0  AND is_hide = 0  AND no_face = 0  AND face_visible = 1  AND group_id > 2 AND media_id > 0  GROUP BY group_id;");
    }
}
