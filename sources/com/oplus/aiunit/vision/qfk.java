package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;
import com.oplus.backup.sdk.common.utils.Constants;

/* compiled from: SharedAlbumTable.kt */
/* loaded from: classes9.dex */
public final class qfk implements rw1, eyj {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f8976a = {"album_creator", "album_cover_file", "user_id", "album_user_id", Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH};

    @Override // com.oplus.aiunit.vision.eyj
    public final String[] a() {
        return f8976a;
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.e("SharedAlbumTable", cfi.a("downDatabase oldVersion:  ", i, " , newVersion:  ", i2), null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0049, code lost:
        if (r2.equals("album_cover_file") == false) goto L_0x0057;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
        return com.oplus.aiunit.vision.gm5.f4648a.a(r1.getAsString(r2));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0019, code lost:
        if (r2.equals("album_creator") == false) goto L_0x0057;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0023, code lost:
        if (r2.equals("user_id") == false) goto L_0x0057;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x002c, code lost:
        if (r2.equals("album_user_id") != false) goto L_0x004c;
     */
    @Override // com.oplus.aiunit.vision.eyj
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String c(android.content.ContentValues r1, java.lang.String r2) {
        /*
            r0 = this;
            java.lang.String r0 = "values"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r0 = r2.hashCode()
            switch(r0) {
                case -1413029676: goto L_0x0043;
                case -1316408056: goto L_0x002f;
                case -392022977: goto L_0x0026;
                case -147132913: goto L_0x001c;
                case 783664732: goto L_0x0013;
                default: goto L_0x0012;
            }
        L_0x0012:
            goto L_0x0057
        L_0x0013:
            java.lang.String r0 = "album_creator"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x004c
            goto L_0x0057
        L_0x001c:
            java.lang.String r0 = "user_id"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x004c
            goto L_0x0057
        L_0x0026:
            java.lang.String r0 = "album_user_id"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L_0x0057
            goto L_0x004c
        L_0x002f:
            java.lang.String r0 = "file_path"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x0038
            goto L_0x0057
        L_0x0038:
            com.oplus.aiunit.vision.que r0 = com.oplus.aiunit.vision.que.b
            java.lang.String r1 = r1.getAsString(r2)
            java.lang.String r0 = r0.a(r1)
            goto L_0x005b
        L_0x0043:
            java.lang.String r0 = "album_cover_file"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x004c
            goto L_0x0057
        L_0x004c:
            com.oplus.aiunit.vision.gm5 r0 = com.oplus.aiunit.vision.gm5.f4648a
            java.lang.String r1 = r1.getAsString(r2)
            java.lang.String r0 = r0.a(r1)
            goto L_0x005b
        L_0x0057:
            java.lang.String r0 = r1.getAsString(r2)
        L_0x005b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qfk.c(android.content.ContentValues, java.lang.String):java.lang.String");
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.e("SharedAlbumTable", cfi.a("updateDatabase oldVersion:  ", i, " , newVersion:  ", i2), null);
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS shared_album (_id TEXT PRIMARY KEY,album_name TEXT,album_creator TEXT,is_album_creator INTEGER,album_type INTEGER,album_cover_file TEXT,album_count_map TEXT,album_file_count INTEGER,change_name INTEGER,change_cover INTEGER,invite_other INTEGER,upload_file INTEGER,save_time LONG,priority INTEGER);");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS shared_media (_id TEXT PRIMARY KEY,global_id TEXT,album_id TEXT,album_user_id TEXT,user_id TEXT,md5 TEXT,file_id TEXT,file_path TEXT,media_type INTEGER,duration LONG,height INTEGER,width INTEGER,file_size LONG,file_check INTEGER,create_time LONG,upload_time LONG,orientation INTEGER,is_delete INTEGER,retry_count INTEGER,check_payload TEXT,extra_info TEXT,year INTEGER,month INTEGER,day INTEGER);");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS shared_invite (_id TEXT PRIMARY KEY,display_name TEXT,update_time LONG);");
            if (i < 1320) {
                sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS  shared_year_month_day_add  AFTER INSERT ON shared_media WHEN new.upload_time IS NOT NULL BEGIN  UPDATE shared_media SET year = STRFTIME('%Y', upload_time / 1000,'unixepoch','localtime'),month = STRFTIME('%Y%m', upload_time / 1000,'unixepoch','localtime'),day = STRFTIME('%Y%m%d', upload_time / 1000,'unixepoch','localtime') WHERE _id = new._id; END");
                sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS  shared_year_month_day_update  AFTER UPDATE OF upload_time ON shared_media WHEN new.upload_time IS NOT NULL BEGIN  UPDATE shared_media SET year = STRFTIME('%Y', upload_time / 1000,'unixepoch','localtime'),month = STRFTIME('%Y%m', upload_time / 1000,'unixepoch','localtime'),day = STRFTIME('%Y%m%d', upload_time / 1000,'unixepoch','localtime') WHERE _id = new._id; END");
            }
        }
    }
}
