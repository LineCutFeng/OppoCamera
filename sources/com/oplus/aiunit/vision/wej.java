package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ScanTravelTable.kt */
/* loaded from: classes9.dex */
public final class wej implements rw1 {

    /* compiled from: ScanTravelTable.kt */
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
            return "downDatabase, oldVersion=" + this.$oldVersion + ", newVersion=" + this.$newVersion;
        }
    }

    /* compiled from: ScanTravelTable.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $newVersion;
        final /* synthetic */ int $oldVersion;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, int i2) {
            super(0);
            this.$oldVersion = i;
            this.$newVersion = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateDatabase, oldVersion: " + this.$oldVersion + ", newVersion: " + this.$newVersion;
        }
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.c("ScanTravelTable", 3, new a(i, i2));
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.c("ScanTravelTable", 3, new b(i, i2));
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS scan_travel (_id INTEGER PRIMARY KEY AUTOINCREMENT,_data TEXT,media_type INTEGER,invalid INTEGER DEFAULT 0,is_trashed INTEGER DEFAULT 0,order_type INTEGER DEFAULT 0,travel_destination TEXT,travel_start_time LONG,travel_end_time LONG,travel_id TEXT,score FLOAT DEFAULT 0,is_default_cover INTEGER DEFAULT 0,is_current_cover INTEGER DEFAULT 0,model_version TEXT);");
            if (i < 1525) {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS scan_travel;");
                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS scan_travel (_id INTEGER PRIMARY KEY AUTOINCREMENT,_data TEXT,media_type INTEGER,invalid INTEGER DEFAULT 0,is_trashed INTEGER DEFAULT 0,order_type INTEGER DEFAULT 0,travel_destination TEXT,travel_start_time LONG,travel_end_time LONG,travel_id TEXT,score FLOAT DEFAULT 0,is_default_cover INTEGER DEFAULT 0,is_current_cover INTEGER DEFAULT 0,model_version TEXT);");
            }
            ruc.a(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS scan_travel__data_idx on scan_travel(_data)", "CREATE INDEX IF NOT EXISTS scan_travel_travel_destination_idx on scan_travel(travel_destination)", "CREATE INDEX IF NOT EXISTS scan_travel_travel_start_time_idx on scan_travel(travel_start_time)", "CREATE INDEX IF NOT EXISTS scan_travel_travel_end_time_idx on scan_travel(travel_end_time)");
            ruc.a(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS scan_travel_travel_id_idx on scan_travel(travel_id)", "CREATE INDEX IF NOT EXISTS scan_travel_score_idx on scan_travel(score)", "CREATE INDEX IF NOT EXISTS scan_travel_is_default_cover_idx on scan_travel(is_default_cover)", "CREATE INDEX IF NOT EXISTS scan_travel_is_current_cover_idx on scan_travel(is_current_cover)");
            ruc.a(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS scan_travel_model_version_idx on scan_travel(model_version)", "CREATE TRIGGER IF NOT EXISTS scan_travel_update_sync_local_media_data AFTER UPDATE OF _original_data ON local_media BEGIN  UPDATE scan_travel SET _data = new._original_data WHERE _data = old._original_data; END", "CREATE TRIGGER IF NOT EXISTS scan_travel_update_sync_local_media_invalid AFTER UPDATE OF invalid ON local_media BEGIN  UPDATE scan_travel SET invalid = new.invalid WHERE _data = new._original_data; END", "CREATE TRIGGER IF NOT EXISTS scan_travel_update_sync_local_media_is_trashed AFTER UPDATE OF is_trashed ON local_media BEGIN  UPDATE scan_travel SET is_trashed = new.is_trashed WHERE _data = new._original_data; END");
            ruc.a(sQLiteDatabase, "CREATE TRIGGER IF NOT EXISTS scan_travel_delete_sync_local_media_delete_item AFTER DELETE ON local_media BEGIN  DELETE FROM scan_travel WHERE _data = old._original_data; END", "CREATE TRIGGER IF NOT EXISTS scan_travel_insert_sync_current_cover BEFORE INSERT ON scan_travel FOR EACH ROW  WHEN new.is_current_cover = 1  BEGIN  UPDATE scan_travel SET is_current_cover = 0  WHERE travel_id = new.travel_id AND is_current_cover = 1 ; END", "CREATE TRIGGER IF NOT EXISTS scan_travel_update_sync_current_cover BEFORE UPDATE ON scan_travel FOR EACH ROW  WHEN new.is_current_cover = 1  AND old.is_current_cover != 1  BEGIN  UPDATE scan_travel SET is_current_cover = 0  WHERE travel_id = new.travel_id AND is_current_cover = 1  AND _id != new._id; END", "CREATE VIEW IF NOT EXISTS scan_travel_view AS  SELECT travel._id,local._data,local.media_id,travel.media_type,local.datetaken,local.date_modified,local.title,travel.order_type,travel.travel_destination,travel.travel_start_time,travel.travel_end_time,travel.travel_id,travel.score,travel.is_default_cover,travel.is_current_cover,local.is_favorite,travel_group.count,travel_group.image_count,travel_group.video_count FROM scan_travel travel INNER JOIN local_media local ON travel._data = local._data INNER JOIN ( SELECT travel.travel_id,count(DISTINCT travel._data) AS count,count(DISTINCT  CASE  WHEN travel.media_type = 1  THEN local.media_id END) AS image_count,count(DISTINCT  CASE  WHEN travel.media_type = 3  THEN local.media_id END) AS video_count FROM scan_travel travel INNER JOIN local_media local ON travel._data = local._data WHERE travel.invalid = 0  AND travel.is_trashed = 0  AND local.media_id > 0  GROUP BY travel.travel_id) travel_group ON travel.travel_id = travel_group.travel_id WHERE travel.invalid = 0  AND travel.is_trashed = 0  AND local.media_id > 0 ;");
            if (i < 1525) {
                sQLiteDatabase.execSQL("DROP VIEW IF EXISTS scan_travel_view;");
                sQLiteDatabase.execSQL("CREATE VIEW IF NOT EXISTS scan_travel_view AS  SELECT travel._id,local._data,local.media_id,travel.media_type,local.datetaken,local.date_modified,local.title,travel.order_type,travel.travel_destination,travel.travel_start_time,travel.travel_end_time,travel.travel_id,travel.score,travel.is_default_cover,travel.is_current_cover,local.is_favorite,travel_group.count,travel_group.image_count,travel_group.video_count FROM scan_travel travel INNER JOIN local_media local ON travel._data = local._data INNER JOIN ( SELECT travel.travel_id,count(DISTINCT travel._data) AS count,count(DISTINCT  CASE  WHEN travel.media_type = 1  THEN local.media_id END) AS image_count,count(DISTINCT  CASE  WHEN travel.media_type = 3  THEN local.media_id END) AS video_count FROM scan_travel travel INNER JOIN local_media local ON travel._data = local._data WHERE travel.invalid = 0  AND travel.is_trashed = 0  AND local.media_id > 0  GROUP BY travel.travel_id) travel_group ON travel.travel_id = travel_group.travel_id WHERE travel.invalid = 0  AND travel.is_trashed = 0  AND local.media_id > 0 ;");
            }
        }
    }
}
