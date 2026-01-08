package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PersonPetGroupTable.kt */
/* loaded from: classes9.dex */
public final class o2f implements rw1 {

    /* compiled from: PersonPetGroupTable.kt */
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

    public static void a(SQLiteDatabase sQLiteDatabase, String str) {
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("ALTER TABLE person_pet_group ADD COLUMN " + str + " INTEGER");
        }
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.c("PersonPetGroupTable", 3, new a(i, i2));
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS person_pet_group (_id INTEGER PRIMARY KEY AUTOINCREMENT,_data TEXT,media_type INTEGER,invalid INTEGER DEFAULT 0,is_recycled INTEGER DEFAULT 0,merge_group_create_date INTEGER,merge_group_create_type INTEGER,merge_group_name TEXT,merge_group_id INTEGER,person_group_ids INTEGER,pet_group_ids TEXT,score FLOAT,is_default_cover INTEGER,is_chosen INTEGER,is_disband INTEGER DEFAULT 0);");
        }
        if (i < 1526) {
            a(sQLiteDatabase, "thumb_width");
            a(sQLiteDatabase, "thumb_height");
            a(sQLiteDatabase, "rect_left");
            a(sQLiteDatabase, "rect_top");
            a(sQLiteDatabase, "rect_right");
            a(sQLiteDatabase, "rect_bottom");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS person_pet_group__data_idx on person_pet_group(_data)");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS person_pet_group_merge_group_id_idx on person_pet_group(merge_group_id)");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS person_pet_group_merge_group_name_idx on person_pet_group(merge_group_name)");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS person_pet_group_score_idx on person_pet_group(score)");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS person_pet_update_by_local_media_invalid AFTER UPDATE OF invalid ON local_media BEGIN  UPDATE person_pet_group SET invalid = new.invalid WHERE _data = new._original_data; END");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS person_pet_is_recycled_sync_with_gallery_media_is_trashed AFTER UPDATE OF is_trashed ON local_media BEGIN  UPDATE person_pet_group SET is_recycled = new.is_trashed WHERE _data = new._original_data; END");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS person_pet_delete_after_local_delete AFTER DELETE ON local_media BEGIN  DELETE FROM person_pet_group WHERE _data = old._original_data; END");
        }
        if (i < 1526 && sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("DROP VIEW IF EXISTS person_pet_group_detail_view");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE VIEW IF NOT EXISTS person_pet_group_detail_view AS  SELECT person_pet_group._id AS _id,media_id,date_modified,datetaken,person_pet_group.media_type AS media_type,crop_rect,codec_type,merge_group_id,merge_group_name,score,is_chosen,is_default_cover,thumb_width,thumb_height,rect_left,rect_top,rect_right,rect_bottom,local_media._id AS local_id FROM person_pet_group INNER JOIN local_media ON local_media._data = person_pet_group._data WHERE " + m65.m("person_pet_group") + " AND is_disband = 0  AND is_recycled = 0  AND media_id > 0 ;");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE VIEW IF NOT EXISTS person_pet_group_list_view AS  SELECT merge_group_id,merge_group_name,person_group_ids,pet_group_ids,merge_group_create_type,merge_group_create_date,media_type, 0  AS num_all_faces, 0  AS num_image_faces, 0  AS num_video_faces FROM person_pet_group WHERE (_data IS NULL OR _data IS '') AND is_disband = 0  GROUP BY merge_group_id UNION ALL  SELECT merge_group_id,merge_group_name,person_group_ids,pet_group_ids,merge_group_create_type,merge_group_create_date,person_pet_group.media_type,count(DISTINCT (person_pet_group._data)) AS num_all_faces,count(DISTINCT ( CASE  WHEN (person_pet_group.media_type = 1 ) THEN media_id END)) AS num_image_faces,count(DISTINCT ( CASE  WHEN (person_pet_group.media_type = 3) THEN media_id END)) AS num_video_faces FROM person_pet_group INNER JOIN local_media ON local_media._data = person_pet_group._data WHERE person_pet_group.invalid = 0  AND person_pet_group.is_recycled = 0  AND is_disband = 0  AND media_id > 0  GROUP BY merge_group_id;");
        }
    }
}
