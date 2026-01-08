package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;

/* compiled from: LocalMediaTable.java */
/* loaded from: classes9.dex */
public final class twb implements rw1, eyj {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f10557a = {"_data", "relative_path", GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, "title", GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, "primary_directory", "secondary_directory", "latitude", "longitude", "_upload_data"};

    @Override // com.oplus.aiunit.vision.eyj
    public final String[] a() {
        return f10557a;
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.K("g_db.LocalMediaTable", cfi.a("downDatabase oldVersion: ", i, ", newVersion: ", i2), null);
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
            case -1165864931:
                if (str.equals(GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME)) {
                    c = 1;
                    break;
                }
                break;
            case -488395321:
                if (str.equals(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME)) {
                    c = 2;
                    break;
                }
                break;
            case 90810505:
                if (str.equals("_data")) {
                    c = 3;
                    break;
                }
                break;
            case 110371416:
                if (str.equals("title")) {
                    c = 4;
                    break;
                }
                break;
            case 137365935:
                if (str.equals("longitude")) {
                    c = 5;
                    break;
                }
                break;
            case 1584270448:
                if (str.equals("primary_directory")) {
                    c = 6;
                    break;
                }
                break;
            case 1655523682:
                if (str.equals("secondary_directory")) {
                    c = 7;
                    break;
                }
                break;
            case 2114191800:
                if (str.equals("relative_path")) {
                    c = '\b';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 5:
                Double asDouble = contentValues.getAsDouble(str);
                if (asDouble != null) {
                    return String.valueOf(ai8.b(asDouble.doubleValue()));
                }
                return null;
            case 1:
            case 2:
            case 4:
            case 6:
            case 7:
                return gm5.f4648a.a(contentValues.getAsString(str));
            case 3:
            case '\b':
                return que.b.a(contentValues.getAsString(str));
            default:
                return contentValues.getAsString(str);
        }
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.e("g_db.LocalMediaTable", cfi.a("updateDatabase from ", i, " to ", i2), null);
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS local_media (_id INTEGER PRIMARY KEY AUTOINCREMENT ,media_id INTEGER NOT NULL,_data TEXT NOT NULL UNIQUE COLLATE NOCASE,_size INTEGER,date_added INTEGER,date_modified INTEGER,datetaken INTEGER,mime_type TEXT,title TEXT,description TEXT,_display_name TEXT,orientation INTEGER,latitude DOUBLE DEFAULT NAN,longitude DOUBLE DEFAULT NAN,bucket_id INTEGER,bucket_display_name TEXT,duration INTEGER,resolution TEXT,media_type INTEGER,width INTEGER,height INTEGER,is_pending INTEGER DEFAULT 0,primary_directory TEXT DEFAULT NULL,secondary_directory TEXT DEFAULT NULL,relative_path TEXT DEFAULT NULL,volume_name TEXT DEFAULT NULL,invalid INTEGER DEFAULT 0,cshot_id INTEGER DEFAULT 0,tagflags INTEGER DEFAULT 0,sync_status INTEGER DEFAULT 0,is_favorite INTEGER DEFAULT 0,gps_key LONG DEFAULT 0,media_score FLOAT DEFAULT 0,year TEXT,month TEXT,day TEXT);");
        m65.i(sQLiteDatabase, "DROP INDEX IF EXISTS date_modified_sort_idx");
        m65.i(sQLiteDatabase, "DROP INDEX IF EXISTS datetaken_sort_idx");
        m65.i(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS datetaken_sort_idx on local_media(datetaken DESC ,_id DESC )");
        m65.i(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS date_modified_sort_idx on local_media(date_modified DESC ,_id DESC )");
        m65.i(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS date_modified_sort_asc_idx on local_media(date_modified ASC ,_id ASC )");
        m65.i(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS datetaken_sort_asc_idx on local_media(datetaken ASC ,_id ASC )");
        m65.i(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS _display_name_sort_idx on local_media(_display_name DESC ,_id DESC )");
        m65.i(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS _display_name_sort_asc_idx on local_media(_display_name ASC ,_id ASC )");
        m65.i(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS local_media_media_id_idx on local_media(media_id)");
        m65.i(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS local_media__id_idx on local_media(_id)");
        m65.i(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS local_media__data_idx on local_media(_data)");
        m65.i(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS local_media__display_name_idx on local_media(_display_name)");
        m65.i(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS local_media_bucket_id_idx on local_media(bucket_id)");
        m65.i(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS local_media_relative_path_idx on local_media(relative_path)");
        m65.i(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS local_media_volume_name_idx on local_media(volume_name)");
        m65.i(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS local_media_cshot_id_idx on local_media(cshot_id)");
        m65.i(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS local_media_gps_key_idx on local_media(gps_key)");
        m65.i(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS local_media_year_idx on local_media(year)");
        m65.i(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS local_media_month_idx on local_media(month)");
        m65.i(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS local_media_day_idx on local_media(day)");
        m65.i(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS local_media_date_modified_idx on local_media(date_modified)");
        m65.i(sQLiteDatabase, "CREATE TRIGGER IF NOT EXISTS  year_month_day_add  AFTER INSERT ON local_media WHEN new.datetaken IS NOT NULL BEGIN  UPDATE local_media SET year = STRFTIME('%Y', datetaken / 1000,'unixepoch','localtime'),month = STRFTIME('%Y%m', datetaken / 1000,'unixepoch','localtime'),day = STRFTIME('%Y%m%d', datetaken / 1000,'unixepoch','localtime') WHERE _id = new._id; END");
        m65.i(sQLiteDatabase, "CREATE TRIGGER IF NOT EXISTS  year_month_day_update  AFTER UPDATE OF datetaken ON local_media WHEN new.datetaken IS NOT NULL BEGIN  UPDATE local_media SET year = STRFTIME('%Y', datetaken / 1000,'unixepoch','localtime'),month = STRFTIME('%Y%m', datetaken / 1000,'unixepoch','localtime'),day = STRFTIME('%Y%m%d', datetaken / 1000,'unixepoch','localtime') WHERE _id = new._id; END");
        m65.i(sQLiteDatabase, "CREATE TRIGGER IF NOT EXISTS  original_data_update_with_data  AFTER UPDATE OF _data ON local_media WHEN new.is_trashed = 0 AND new._data != old._data BEGIN  UPDATE local_media SET _original_data = new._data WHERE _id = new._id; END");
        if (i < 802) {
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN bit_format INTEGER DEFAULT -1");
        }
        if (i < 841) {
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN scan_error INTEGER DEFAULT 0");
        }
        if (i < 1202) {
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN card_case_type LONG DEFAULT 0");
        }
        if (i < 1203) {
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN card_case_type LONG DEFAULT 0");
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN quality_score FLOAT");
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN quality_version INTEGER");
        }
        if (i < 1300) {
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN crop_rect TEXT");
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN crop_rect_version INTEGER");
        }
        if (i < 1302) {
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN operation_time LONG DEFAULT 0");
        }
        if (i < 1303) {
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN ext_tag_flags INTEGER DEFAULT 0");
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN scan_state INTEGER DEFAULT 0");
        }
        if (i < 1305) {
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN codec_type TEXT");
        }
        if (i < 1307) {
            m65.i(sQLiteDatabase, " UPDATE local_media SET tagflags = tagflags & (~(1<<16||1<<17)),sync_status = 1 WHERE (media_type==1 AND tagflags>32768 AND (tagflags&(1<<17)!=0 ||tagflags&(1<<16)!=0)) ");
        }
        if (i < 1321) {
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN _global_id TEXT");
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN _file_id TEXT");
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN _md5 TEXT");
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN cloud_size INTEGER");
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN cloud_width INTEGER");
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN cloud_height INTEGER");
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN _file_md5_changed INTEGER DEFAULT 0");
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN _upload_data TEXT");
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN _file_download_status INTEGER DEFAULT 0");
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN _file_upload_status INTEGER DEFAULT 0");
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN _file_sync_count INTEGER");
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN _file_sync_time INTEGER");
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN _operation INTEGER DEFAULT 0");
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN _sync_percent DOUBLE DEFAULT 0");
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN _latest_file_usage_time INTEGER DEFAULT 0");
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN local_file_status INTEGER DEFAULT 8");
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN _is_support_compressed INTEGER DEFAULT 0");
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN _auto_download_origin INTEGER DEFAULT 0");
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN _sys_version LONG");
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN _file_check_payload TEXT");
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN _original_data TEXT NOT NULL COLLATE NOCASE DEFAULT ''");
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN date_recycled INTEGER");
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN is_trashed INTEGER DEFAULT 0");
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN is_recycle_data_updated INTEGER DEFAULT 0");
            m65.i(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS local_media__original_data_idx on local_media(_original_data)");
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN generation_modified INTEGER DEFAULT 0");
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN _cloud_data_status INTEGER");
            m65.i(sQLiteDatabase, "CREATE VIEW IF NOT EXISTS filter_local_view AS  SELECT  *  FROM local_media WHERE " + m65.v(4) + Constants.DataMigration.SPLIT_TAG);
        }
        if (i < 1505) {
            m65.i(sQLiteDatabase, " UPDATE local_media SET _operation = 2 WHERE is_trashed==1 AND invalid==1");
        }
        if (i < 1516) {
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN extra_msg TEXT");
        }
        if (i < 1523) {
            m65.i(sQLiteDatabase, "ALTER TABLE local_media ADD COLUMN extra_msg TEXT");
            m65.i(sQLiteDatabase, " UPDATE local_media SET _operation = 2 WHERE is_trashed==1 AND invalid==1");
        }
    }
}
