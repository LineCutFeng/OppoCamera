package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PetTable.kt */
/* loaded from: classes9.dex */
public final class t5f implements rw1 {

    /* compiled from: PetTable.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $newVersion;
        final /* synthetic */ int $oldVersion;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, int i2) {
            super(0);
            this.$oldVersion = i;
            this.$newVersion = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "downDatabase oldVersion:  " + this.$oldVersion + " , newVersion:  " + this.$newVersion;
        }
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.c("PetTable", 3, new a(i, i2));
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS pet (_id INTEGER PRIMARY KEY AUTOINCREMENT,_data TEXT,media_type INTEGER,invalid INTEGER DEFAULT 0,is_recycled INTEGER DEFAULT 0,thumb_width INTEGER,thumb_height INTEGER,group_id INTEGER,group_name TEXT,relation_type INTEGER,custom_relation TEXT,is_hide INTEGER DEFAULT 0,feature BLOB,score FLOAT,final_score FLOAT,appear_mul INTEGER,pet_cover_score FLOAT,pet_cover_weight FLOAT,rect_left INTEGER,rect_top INTEGER,rect_right INTEGER,rect_bottom INTEGER,is_default_cover INTEGER,is_chosen INTEGER,scan_date INTEGER,group_date INTEGER,is_manual INTEGER,manual_date INTEGER,model_version TEXT);");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS pet__data_idx on pet(_data)");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS pet_group_id_idx on pet(group_id)");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS pet_group_name_idx on pet(group_name)");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS pet_final_score_idx on pet(final_score)");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS pet_update_by_local_media_invalid AFTER UPDATE OF invalid ON local_media BEGIN  UPDATE pet SET invalid = new.invalid WHERE _data = new._original_data; END");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS pet_is_recycled_sync_with_gallery_media_is_trashed AFTER UPDATE OF is_trashed ON local_media BEGIN  UPDATE pet SET is_recycled = new.is_trashed WHERE _data = new._original_data; END");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS pet_delete_after_local_delete AFTER DELETE ON local_media BEGIN  DELETE FROM pet WHERE _data = old._original_data; END");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE VIEW IF NOT EXISTS pet_view AS  SELECT pet._id AS _id,media_id,date_modified,datetaken,pet.media_type AS media_type,crop_rect,codec_type,thumb_width,thumb_height,group_id,feature,final_score,rect_left,rect_top,rect_right,rect_bottom,is_chosen,is_default_cover,local_media._id AS local_id FROM pet INNER JOIN local_media ON local_media._data = pet._data WHERE " + m65.m("pet") + " AND is_recycled = 0  AND is_hide = 0  AND group_id > 2 AND media_id > 0 ;");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE VIEW IF NOT EXISTS person_pet_list_view AS  SELECT  *  FROM ( SELECT group_id,group_name,is_manual,manual_date,relation_type,custom_relation,pet.media_type AS media_type,'pet' AS role_type,count(DISTINCT (pet._data)) AS num_all_faces,count(DISTINCT ( CASE  WHEN (pet.media_type = 1 ) THEN media_id END)) AS num_image_faces,count(DISTINCT ( CASE  WHEN (pet.media_type= 3) THEN media_id END)) AS num_video_faces FROM pet INNER JOIN local_media ON local_media._data = pet._data WHERE pet.invalid = 0  AND pet.is_recycled = 0  AND is_hide = 0  AND group_id > 2 AND media_id > 0  GROUP BY group_id UNION ALL  SELECT group_id,group_name,is_manual,manual_date,relation_type,custom_relation,scan_face.media_type AS media_type,'person' AS role_type,count(DISTINCT (scan_face._data)) AS num_all_faces,count(DISTINCT ( CASE  WHEN (scan_face.media_type = 1 ) THEN media_id END)) AS num_image_faces,count(DISTINCT ( CASE  WHEN (scan_face.media_type= 3) THEN media_id END)) AS num_video_faces FROM scan_face INNER JOIN local_media ON local_media._data = scan_face._data WHERE scan_face.invalid = 0  AND scan_face.is_recycled = 0  AND is_hide = 0  AND no_face = 0  AND face_visible = 1  AND group_id > 2 AND media_id > 0  GROUP BY group_id);");
        }
    }
}
