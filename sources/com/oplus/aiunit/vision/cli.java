package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;

/* compiled from: RecycleMediaTable.java */
@Deprecated
/* loaded from: classes9.dex */
public final class cli implements rw1, eyj {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f2839a = {"_recycle_data", "_data", "title", GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, "latitude", "longitude", GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, "primary_directory", "secondary_directory", "relative_path"};

    @Override // com.oplus.aiunit.vision.eyj
    public final String[] a() {
        return f2839a;
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.K("g_db.RecycleMediaTable", cfi.a("downDatabase oldVersion: ", i, ", newVersion: ", i2), null);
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
            case 1772962741:
                if (str.equals("_recycle_data")) {
                    c = '\b';
                    break;
                }
                break;
            case 2114191800:
                if (str.equals("relative_path")) {
                    c = '\t';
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
                return gm5.f4648a.a(contentValues.getAsString(str));
            case 3:
            case 6:
            case 7:
            case '\b':
            case '\t':
                return que.b.a(contentValues.getAsString(str));
            default:
                return contentValues.getAsString(str);
        }
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.K("g_db.RecycleMediaTable", cfi.a("updateDatabase oldVersion: ", i, ", newVersion: ", i2), null);
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS recycle_media (_id INTEGER PRIMARY KEY AUTOINCREMENT,_recycle_data TEXT UNIQUE COLLATE NOCASE,date_recycled INTEGER,recycle_type INTEGER DEFAULT 0,_data TEXT COLLATE NOCASE,_size INTEGER,date_added INTEGER,date_modified INTEGER,datetaken INTEGER,mime_type TEXT,title TEXT,description TEXT,_display_name TEXT,orientation INTEGER,latitude DOUBLE DEFAULT NAN,longitude DOUBLE DEFAULT NAN,bucket_id INTEGER,bucket_display_name TEXT,duration INTEGER,resolution TEXT,media_type INTEGER,width INTEGER,height INTEGER,is_pending INTEGER DEFAULT 0,primary_directory TEXT DEFAULT NULL,secondary_directory TEXT DEFAULT NULL,relative_path TEXT DEFAULT NULL,volume_name TEXT DEFAULT NULL,invalid INTEGER DEFAULT 0,cshot_id INTEGER DEFAULT 0,tagflags INTEGER DEFAULT 0,sync_status INTEGER DEFAULT 0,is_favorite INTEGER DEFAULT 0,gps_key LONG,media_score FLOAT);");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS recycle_media__recycle_data_idx on recycle_media(_recycle_data)");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS recycle_media_date_recycled_idx on recycle_media(date_recycled)");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS recycle_media__data_idx on recycle_media(_data)");
        if (i < 801) {
            ruc.a(sQLiteDatabase, "ALTER TABLE recycle_media ADD COLUMN media_id INTEGER DEFAULT 0", "ALTER TABLE recycle_media ADD COLUMN is_trashed INTEGER DEFAULT 0", "ALTER TABLE recycle_media ADD COLUMN is_recycle_data_updated INTEGER DEFAULT 0", "CREATE INDEX IF NOT EXISTS recycle_media_media_id_idx on recycle_media(media_id)");
            sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS recycle_media_is_trashed_idx on recycle_media(is_trashed)");
            sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS recycle_media_is_recycle_data_updated_idx on recycle_media(is_recycle_data_updated)");
        }
        if (i < 802) {
            sQLiteDatabase.execSQL("ALTER TABLE recycle_media ADD COLUMN bit_format INTEGER DEFAULT -1");
        }
        if (i < 841) {
            try {
                sQLiteDatabase.execSQL("ALTER TABLE recycle_media ADD COLUMN scan_error INTEGER DEFAULT 0");
            } catch (SQLException e) {
                kg8.o("g_db.RecycleMediaTable", "addScanError, e: " + e, null);
            }
        }
        if (i < 1202) {
            try {
                sQLiteDatabase.execSQL("ALTER TABLE recycle_media ADD COLUMN card_case_type LONG DEFAULT 0");
            } catch (Exception e2) {
                k85.b("addAdditionalCardType, e: ", e2, "g_db.RecycleMediaTable");
            }
        }
        if (i < 1203) {
            try {
                sQLiteDatabase.execSQL("ALTER TABLE recycle_media ADD COLUMN card_case_type LONG DEFAULT 0");
            } catch (Exception e3) {
                k85.b("addAdditionalCardType, e: ", e3, "g_db.RecycleMediaTable");
            }
        }
        if (i < 1300) {
            ruc.a(sQLiteDatabase, "ALTER TABLE recycle_media ADD COLUMN quality_score FLOAT", "ALTER TABLE recycle_media ADD COLUMN quality_version INTEGER", "ALTER TABLE recycle_media ADD COLUMN crop_rect TEXT", "ALTER TABLE recycle_media ADD COLUMN crop_rect_version INTEGER");
        }
        if (i < 1303) {
            sQLiteDatabase.execSQL("ALTER TABLE recycle_media ADD COLUMN ext_tag_flags INTEGER DEFAULT 0");
            sQLiteDatabase.execSQL("ALTER TABLE recycle_media ADD COLUMN scan_state INTEGER DEFAULT 0");
        }
        if (i < 1305) {
            sQLiteDatabase.execSQL("ALTER TABLE recycle_media ADD COLUMN codec_type TEXT");
        }
        if (i < 1307) {
            sQLiteDatabase.execSQL(" UPDATE recycle_media SET tagflags = tagflags & (~(1<<16||1<<17)),sync_status = 1 WHERE (media_type==1 AND tagflags>32768 AND (tagflags&(1<<17)!=0 ||tagflags&(1<<16)!=0)) ");
        }
    }
}
