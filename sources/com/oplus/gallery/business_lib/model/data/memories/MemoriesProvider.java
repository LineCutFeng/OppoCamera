package com.oplus.gallery.business_lib.model.data.memories;

import android.content.ContentProvider;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.content.res.Configuration;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import android.text.TextUtils;
import com.oplus.aiunit.vision.cfi;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mtl;
import com.oplus.aiunit.vision.ouc;
import com.oplus.aiunit.vision.ovc;
import com.oplus.aiunit.vision.puc;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.ruc;
import com.oplus.aiunit.vision.v83;
import com.oplus.aiunit.vision.w90;
import com.oplus.aiunit.vision.wsl;
import com.oplus.aiunit.vision.zxh;
import com.oplus.gallery.business_lib.model.data.memories.MemoriesProvider;
import com.oplus.gallery.business_lib.model.data.memories.a;
import com.oplus.gallery.foundation.gstartup.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes8.dex */
public class MemoriesProvider extends ContentProvider {
    private static final int MEDIA_META = 1;
    private static final int MEDIA_META_ID = 2;
    private static final int MEMORIES_NAME_ID = 11;
    private static final int SET = 3;
    private static final int SET_ID = 4;
    private static final int SET_MAP = 5;
    private static final int SET_MAP_ID = 6;
    private static final int SET_MAP_VIEW = 9;
    private static final int SET_MAP_VIEW_ID = 10;
    private static final int SET_VIEW = 7;
    private static final int SET_VIEW_ID = 8;
    public static final String TAG = "MemoriesProvider";
    private static final UriMatcher URI_MATCHER;
    private a mDatabase;
    private boolean mIsFirstRefreshTravel = true;

    /* loaded from: classes8.dex */
    public static final class a extends SQLiteOpenHelper {
        public a(Context context) {
            super(context, "memories.db", (SQLiteDatabase.CursorFactory) null, 5);
        }

        public static void a(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            kg8.b(MemoriesProvider.TAG, 3, cfi.a("updateDatabase, fromVersion = ", i, ",toVersion=", i2));
            if (i < i2) {
                if (i <= 1) {
                    ruc.a(sQLiteDatabase, "DROP TABLE IF EXISTS mediameta", "DROP TABLE IF EXISTS metaset", "DROP TABLE IF EXISTS setmap", "DROP VIEW IF EXISTS setmapview");
                    sQLiteDatabase.execSQL("DROP VIEW IF EXISTS setview");
                }
                ruc.a(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS mediameta (_id INTEGER PRIMARY KEY,_data TEXT UNIQUE,date_taken INTEGER,invalid INTEGER DEFAULT 0,is_recycled INTEGER DEFAULT 0,media_type INTEGER,score FLOAT);", "CREATE TABLE IF NOT EXISTS metaset (_id INTEGER PRIMARY KEY,m_name TEXT,m_type INTEGER,m_taken INTEGER,m_is_deleted INTEGER DEFAULT 0,m_group_id TEXT,m_country TEXT,m_city TEXT,m_is_foreign INTEGER,m_start_time INTEGER,m_end_time INTEGER,m_cover_path TEXT,m_theme TEXT,m_music TEXT);", "CREATE TABLE IF NOT EXISTS setmap (media_id INTEGER,set_id INTEGER,is_cover INTEGER,in_video INTEGER,tag_id INTEGER);", "CREATE INDEX IF NOT EXISTS _data_idx on mediameta(_data);");
                ruc.a(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS invalid_idx on mediameta(invalid);", "CREATE INDEX IF NOT EXISTS is_recycled_idx on mediameta(is_recycled);", "CREATE INDEX IF NOT EXISTS media_type_idx on mediameta(media_type);", "CREATE INDEX IF NOT EXISTS m_name_idx on metaset(m_name);");
                ruc.a(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS m_type_idx on metaset(m_type);", "CREATE INDEX IF NOT EXISTS m_taken_idx on metaset(m_taken);", "CREATE INDEX IF NOT EXISTS m_is_deleted_idx on metaset(m_is_deleted);", "CREATE INDEX IF NOT EXISTS m_group_id_idx on metaset(m_group_id);");
                ruc.a(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS m_country_idx on metaset(m_country);", "CREATE INDEX IF NOT EXISTS m_city_idx on metaset(m_city);", "CREATE INDEX IF NOT EXISTS m_is_foreign_idx on metaset(m_is_foreign);", "CREATE INDEX IF NOT EXISTS m_start_time_idx on metaset(m_start_time);");
                ruc.a(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS m_end_time_idx on metaset(m_end_time);", "CREATE INDEX IF NOT EXISTS m_cover_path_idx on metaset(m_cover_path);", "CREATE INDEX IF NOT EXISTS m_theme_idx on metaset(m_theme);", "CREATE INDEX IF NOT EXISTS m_music_idx on metaset(m_music);");
                ruc.a(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS media_id_idx on setmap(media_id);", "CREATE INDEX IF NOT EXISTS set_id_idx on setmap(set_id);", "CREATE INDEX IF NOT EXISTS is_cover_idx on setmap(is_cover);", "CREATE INDEX IF NOT EXISTS in_video_idx on setmap(in_video);");
                ruc.a(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS tag_id_idx on setmap(tag_id);", "CREATE VIEW IF NOT EXISTS setmapview AS SELECT media_id, set_id, _data, date_taken, media_type, score, setmap.is_cover AS is_cover, setmap.in_video AS in_video, setmap.tag_id AS tag_id FROM setmap INNER JOIN mediameta ON setmap.media_id=mediameta._id where invalid != 1 AND is_recycled != 1", "CREATE VIEW IF NOT EXISTS setview AS SELECT metaset._id AS _id, m_name, m_type, m_taken, m_is_deleted, m_group_id, m_country, m_city, m_is_foreign, m_start_time, m_end_time, m_cover_path, m_theme, m_music, COUNT(*) AS number_of_meta FROM metaset INNER JOIN setmapview ON metaset._id=setmapview.set_id group by metaset._id", "CREATE TRIGGER IF NOT EXISTS metaset_clean DELETE ON metaset BEGIN DELETE from setmap where set_id=old._id;END");
                sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS mediameta_clean DELETE ON mediameta BEGIN DELETE from setmap where media_id=old._id;END");
                if (i <= 2) {
                    sQLiteDatabase.execSQL("ALTER TABLE mediameta ADD COLUMN is_single_face INTEGER DEFAULT 0;");
                    sQLiteDatabase.execSQL("DROP VIEW IF EXISTS setmapview;");
                    sQLiteDatabase.execSQL("CREATE VIEW IF NOT EXISTS setmapview AS SELECT media_id, set_id, _data, date_taken, media_type, score, setmap.is_cover AS is_cover, setmap.in_video AS in_video, setmap.tag_id AS tag_id,is_single_face FROM setmap INNER JOIN mediameta ON setmap.media_id=mediameta._id where invalid != 1 AND is_recycled != 1");
                }
                if (i <= 3) {
                    ruc.a(sQLiteDatabase, "ALTER TABLE metaset ADD COLUMN latitude DOUBLE;", "ALTER TABLE metaset ADD COLUMN longitude DOUBLE;", "ALTER TABLE metaset ADD COLUMN name_type INTEGER;", "DROP VIEW IF EXISTS setview;");
                    sQLiteDatabase.execSQL("CREATE VIEW IF NOT EXISTS setview AS SELECT metaset._id AS _id, m_name, m_type, m_taken, m_is_deleted, m_group_id, m_country, m_city, m_is_foreign, m_start_time, m_end_time, m_cover_path, m_theme, m_music, m_latitude, m_longitude, m_name_type, COUNT(*) AS number_of_meta FROM metaset INNER JOIN setmapview ON metaset._id=setmapview.set_id group by metaset._id");
                }
                if (i <= 4) {
                    sQLiteDatabase.execSQL("ALTER TABLE metaset ADD COLUMN is_notice INTEGER DEFAULT 0;");
                    sQLiteDatabase.execSQL("DROP VIEW IF EXISTS setview;");
                    sQLiteDatabase.execSQL("CREATE VIEW IF NOT EXISTS setview AS SELECT metaset._id AS _id, m_name, m_type, m_taken, m_is_deleted, m_group_id, m_country, m_city, m_is_foreign, m_start_time, m_end_time, m_cover_path, m_theme, m_music, m_latitude, m_longitude, m_name_type,m_is_notice, COUNT(*) AS number_of_meta FROM metaset INNER JOIN setmapview ON metaset._id=setmapview.set_id group by metaset._id");
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onCreate(SQLiteDatabase sQLiteDatabase) {
            a(sQLiteDatabase, 0, 5);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            kg8.b(MemoriesProvider.TAG, 3, cfi.a("downDatabase, fromVersion = ", i, "toVersion=", i2));
            if (i > i2) {
                ruc.a(sQLiteDatabase, "DROP TABLE IF EXISTS mediameta", "DROP TABLE IF EXISTS metaset", "DROP TABLE IF EXISTS setmap", "DROP VIEW IF EXISTS setmapview");
                sQLiteDatabase.execSQL("DROP VIEW IF EXISTS setview");
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            a(sQLiteDatabase, i, i2);
        }
    }

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        URI_MATCHER = uriMatcher;
        String str = a.f13588a;
        uriMatcher.addURI(str, "mediameta", 1);
        uriMatcher.addURI(str, "mediameta/#", 2);
        uriMatcher.addURI(str, "metaset", 3);
        uriMatcher.addURI(str, "metaset/#", 4);
        uriMatcher.addURI(str, "setmap", 5);
        uriMatcher.addURI(str, "setmap/#", 6);
        uriMatcher.addURI(str, "setview", 7);
        uriMatcher.addURI(str, "setview/#", 8);
        uriMatcher.addURI(str, "setmapview", 9);
        uriMatcher.addURI(str, "setmapview/#", 10);
        uriMatcher.addURI(str, "memoriesname", 11);
    }

    private String[] combine(List<String> list, String[] strArr) {
        int i;
        int size = list.size();
        if (size == 0) {
            return strArr;
        }
        if (strArr != null) {
            i = strArr.length;
        } else {
            i = 0;
        }
        String[] strArr2 = new String[size + i];
        for (int i2 = 0; i2 < size; i2++) {
            strArr2[i2] = list.get(i2);
        }
        for (int i3 = 0; i3 < i; i3++) {
            strArr2[size + i3] = strArr[i3];
        }
        return strArr2;
    }

    private Uri insertInternal(Uri uri, ContentValues contentValues) {
        int match = URI_MATCHER.match(uri);
        SQLiteDatabase writableDatabase = this.mDatabase.getWritableDatabase();
        if (writableDatabase == null) {
            throw new IllegalStateException(zxh.a("Couldn't open database for ", uri));
        } else if (match == 1) {
            return insertSpecial(writableDatabase, uri, "mediameta", contentValues);
        } else {
            if (match == 3) {
                return insertSpecial(writableDatabase, uri, "metaset", contentValues);
            }
            if (match == 5) {
                return insertSpecial(writableDatabase, uri, "setmap", contentValues);
            }
            throw new IllegalStateException("Unknown URL: " + uri.toString());
        }
    }

    private Uri insertSpecial(SQLiteDatabase sQLiteDatabase, Uri uri, String str, ContentValues contentValues) {
        long insert = sQLiteDatabase.insert(str, null, new ContentValues(contentValues));
        if (insert > 0) {
            return ContentUris.withAppendedId(uri, insert);
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(Context context, wsl wsl, int i) {
        this.mIsFirstRefreshTravel = false;
        ovc.r(context);
    }

    /* JADX INFO: finally extract failed */
    @Override // android.content.ContentProvider
    public int bulkInsert(Uri uri, ContentValues[] contentValuesArr) {
        SQLiteDatabase writableDatabase = this.mDatabase.getWritableDatabase();
        if (writableDatabase != null) {
            writableDatabase.beginTransaction();
            try {
                int length = contentValuesArr.length;
                for (ContentValues contentValues : contentValuesArr) {
                    if (contentValues != null) {
                        insertInternal(uri, contentValues);
                    }
                }
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
                getContext().getContentResolver().notifyChange(uri, null);
                return length;
            } catch (Throwable th) {
                writableDatabase.endTransaction();
                throw th;
            }
        } else {
            throw new IllegalStateException(zxh.a("Couldn't open database for ", uri));
        }
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        String str2;
        Uri uri2;
        int i;
        String str3;
        int match = URI_MATCHER.match(uri);
        SQLiteDatabase writableDatabase = this.mDatabase.getWritableDatabase();
        if (writableDatabase != null) {
            String str4 = "mediameta";
            switch (match) {
                case 1:
                    uri2 = uri;
                    str2 = null;
                    break;
                case 2:
                    str3 = "_id=" + uri.getPathSegments().get(1);
                    uri2 = uri;
                    str2 = str3;
                    break;
                case 3:
                    uri2 = uri;
                    str2 = null;
                    str4 = "metaset";
                    break;
                case 4:
                    str3 = "_id=" + uri.getPathSegments().get(1);
                    str4 = "metaset";
                    uri2 = uri;
                    str2 = str3;
                    break;
                case 5:
                    uri2 = uri;
                    str2 = null;
                    str4 = "setmap";
                    break;
                case 6:
                    str3 = "_id=" + uri.getPathSegments().get(1);
                    str4 = "setmap";
                    uri2 = uri;
                    str2 = str3;
                    break;
                case 7:
                    uri = a.C0666a.a();
                    uri2 = uri;
                    str2 = null;
                    str4 = "metaset";
                    break;
                case 8:
                    str2 = "_id=" + uri.getPathSegments().get(1);
                    uri2 = a.C0666a.a();
                    str4 = "metaset";
                    break;
                case 9:
                    uri = a.b.a();
                    uri2 = uri;
                    str2 = null;
                    str4 = "setmap";
                    break;
                case 10:
                    str2 = "_id=" + uri.getPathSegments().get(1);
                    uri2 = a.b.a();
                    str4 = "setmap";
                    break;
                default:
                    throw new IllegalStateException("Unknown URL: " + uri.toString());
            }
            if (TextUtils.isEmpty(str)) {
                str = str2;
            } else if (!TextUtils.isEmpty(str2)) {
                str = v83.a(str2, " AND (", str, ")");
            }
            try {
                i = writableDatabase.delete(str4, str, strArr);
            } catch (Throwable th) {
                kg8.j(3, TAG, "delete error:" + th);
                i = 0;
            }
            getContext().getContentResolver().notifyChange(uri2, null);
            return i;
        }
        throw new IllegalStateException(zxh.a("Couldn't open database for ", uri));
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        Uri insertInternal = insertInternal(uri, contentValues);
        getContext().getContentResolver().notifyChange(uri, null);
        return insertInternal;
    }

    @Override // android.content.ContentProvider, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.mIsFirstRefreshTravel) {
            kg8.G(3, TAG, "onConfigurationChanged, first enter, return");
        } else {
            ovc.r(getContext());
        }
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        qi8.d("MemoriesProvider.onCreate");
        Context context = getContext();
        this.mDatabase = new a(context);
        com.oplus.gallery.foundation.gstartup.a.b(new a.c(context) { // from class: com.oplus.aiunit.vision.quc
            public final /* synthetic */ Context b;

            {
                this.b = r2;
            }

            @Override // com.oplus.gallery.foundation.gstartup.a.c
            public final void a(mtl.b bVar, int i) {
                MemoriesProvider.a(MemoriesProvider.this, this.b, bVar, i);
            }
        });
        qi8.g();
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Cursor cursor;
        String str3;
        IllegalStateException e;
        int match = URI_MATCHER.match(uri);
        SQLiteDatabase readableDatabase = this.mDatabase.getReadableDatabase();
        String queryParameter = uri.getQueryParameter("limit");
        ArrayList arrayList = new ArrayList();
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        w90.l(uri, sQLiteQueryBuilder);
        switch (match) {
            case 1:
                cursor = null;
                sQLiteQueryBuilder.setTables("mediameta");
                break;
            case 2:
                cursor = null;
                sQLiteQueryBuilder.setTables("mediameta");
                sQLiteQueryBuilder.appendWhere("_id=?");
                arrayList.add(uri.getPathSegments().get(1));
                break;
            case 3:
                cursor = null;
                sQLiteQueryBuilder.setTables("metaset");
                break;
            case 4:
                cursor = null;
                sQLiteQueryBuilder.setTables("metaset");
                sQLiteQueryBuilder.appendWhere("_id=?");
                arrayList.add(uri.getPathSegments().get(1));
                break;
            case 5:
                cursor = null;
                sQLiteQueryBuilder.setTables("setmap");
                break;
            case 6:
                cursor = null;
                sQLiteQueryBuilder.setTables("setmap");
                sQLiteQueryBuilder.appendWhere("_id=?");
                arrayList.add(uri.getPathSegments().get(1));
                break;
            case 7:
                cursor = null;
                sQLiteQueryBuilder.setTables("setview");
                break;
            case 8:
                cursor = null;
                sQLiteQueryBuilder.setTables("setview");
                sQLiteQueryBuilder.appendWhere("_id=?");
                arrayList.add(uri.getPathSegments().get(1));
                break;
            case 9:
                cursor = null;
                sQLiteQueryBuilder.setTables("setmapview");
                break;
            case 10:
                cursor = null;
                sQLiteQueryBuilder.setTables("setmapview");
                sQLiteQueryBuilder.appendWhere("_id=?");
                arrayList.add(uri.getPathSegments().get(1));
                break;
            case 11:
                if (strArr2 == null) {
                    cursor = null;
                    break;
                } else {
                    try {
                        ouc ouc = new ouc();
                        HashMap<String, String> hashMap = ouc.f8229a;
                        String str4 = strArr2[0];
                        int parseInt = Integer.parseInt(strArr2[1]);
                        long parseLong = Long.parseLong(strArr2[2]);
                        long parseLong2 = Long.parseLong(strArr2[3]);
                        hashMap.put("memories_title", puc.b(getContext(), str4, parseLong, parseInt));
                        hashMap.put("memories_sub_title", ovc.j(getContext(), parseLong, parseLong2, Integer.parseInt(strArr2[4])));
                        ouc.close();
                        return ouc;
                    } catch (Exception e2) {
                        kg8.l(TAG, 3, "query memories name error", e2);
                        return null;
                    }
                }
            default:
                throw new IllegalStateException("Unknown URL: " + uri.toString());
        }
        try {
            String[] combine = combine(arrayList, strArr2);
            str3 = TAG;
            try {
                return sQLiteQueryBuilder.query(readableDatabase, strArr, str, combine, null, null, str2, queryParameter);
            } catch (IllegalStateException e3) {
                e = e3;
                kg8.l(str3, 3, "query: Exception!", e);
                return cursor;
            }
        } catch (IllegalStateException e4) {
            e = e4;
            str3 = TAG;
        }
    }

    @Override // android.content.ContentProvider
    public void shutdown() {
        super.shutdown();
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        String str2;
        Uri uri2;
        String str3;
        int match = URI_MATCHER.match(uri);
        SQLiteDatabase writableDatabase = this.mDatabase.getWritableDatabase();
        if (writableDatabase != null) {
            String str4 = "mediameta";
            switch (match) {
                case 1:
                    uri2 = uri;
                    str2 = null;
                    break;
                case 2:
                    str3 = "_id=" + uri.getPathSegments().get(1);
                    uri2 = uri;
                    str2 = str3;
                    break;
                case 3:
                    uri2 = uri;
                    str2 = null;
                    str4 = "metaset";
                    break;
                case 4:
                    str3 = "_id=" + uri.getPathSegments().get(1);
                    str4 = "metaset";
                    uri2 = uri;
                    str2 = str3;
                    break;
                case 5:
                    uri2 = uri;
                    str2 = null;
                    str4 = "setmap";
                    break;
                case 6:
                    str3 = "_id=" + uri.getPathSegments().get(1);
                    str4 = "setmap";
                    uri2 = uri;
                    str2 = str3;
                    break;
                case 7:
                    uri = a.C0666a.a();
                    uri2 = uri;
                    str2 = null;
                    str4 = "metaset";
                    break;
                case 8:
                    str2 = "_id=" + uri.getPathSegments().get(1);
                    uri2 = a.C0666a.a();
                    str4 = "metaset";
                    break;
                case 9:
                    uri = a.b.a();
                    uri2 = uri;
                    str2 = null;
                    str4 = "setmap";
                    break;
                case 10:
                    str2 = "_id=" + uri.getPathSegments().get(1);
                    uri2 = a.b.a();
                    str4 = "setmap";
                    break;
                default:
                    throw new IllegalStateException("Unknown URL: " + uri.toString());
            }
            if (TextUtils.isEmpty(str)) {
                str = str2;
            } else if (!TextUtils.isEmpty(str2)) {
                str = v83.a(str2, " AND (", str, ")");
            }
            int update = writableDatabase.update(str4, contentValues, str, strArr);
            if (update > 0 && !writableDatabase.inTransaction()) {
                getContext().getContentResolver().notifyChange(uri2, null);
            }
            return update;
        }
        throw new IllegalStateException(zxh.a("Couldn't open database for ", uri));
    }
}
