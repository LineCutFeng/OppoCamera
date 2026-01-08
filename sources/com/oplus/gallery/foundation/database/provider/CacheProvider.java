package com.oplus.gallery.foundation.database.provider;

import android.annotation.SuppressLint;
import android.content.ContentProvider;
import android.content.ContentProviderOperation;
import android.content.ContentProviderResult;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.cfi;
import com.oplus.aiunit.vision.dfb;
import com.oplus.aiunit.vision.eu2;
import com.oplus.aiunit.vision.k85;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.m65;
import com.oplus.aiunit.vision.nm0;
import com.oplus.aiunit.vision.og0;
import com.oplus.aiunit.vision.rm0;
import com.oplus.aiunit.vision.rw1;
import com.oplus.aiunit.vision.sm0;
import com.oplus.aiunit.vision.w90;
import com.oplus.aiunit.vision.yd0;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class CacheProvider extends ContentProvider {
    private static final int ALBUM_COUNT = 3;
    private static final int ALBUM_COUNT_ID = 4;
    private static final int ALBUM_GROUP = 10;
    private static final int ALBUM_GROUP_ID = 11;
    private static final int ALBUM_LIST = 1;
    private static final int ALBUM_LIST_ID = 2;
    private static final int ALBUM_SET_SCENE_QUERY = 5;
    private static final int ALBUM_SET_SCENE_QUERY_ID = 6;
    private static final int ALBUM_SHORTCUT = 12;
    private static final int ALBUM_SHORTCUT_ID = 13;
    private static final int DATABASE_OFFSET_VERSION = 1401;
    private static final int DATABASE_VERSION = 16006006;
    private static final int DATABASE_VERSION_1401 = 1401;
    private static final int DATABASE_VERSION_1402 = 1402;
    private static final int DATABASE_VERSION_1600 = 1600;
    private static final int DATABASE_VERSION_1601 = 1601;
    private static final int DATABASE_VERSION_1602 = 1602;
    private static final int KEY_VALUE_STORE = 8;
    private static final int KEY_VALUE_STORE_ID = 9;
    private static final int RAW_QUERY = 7;
    private static final String TAG = "g_db.CacheProvider";
    private static final UriMatcher URI_MATCHER;
    private static final int VERSION_1400 = 1400;
    private a mDatabase;

    /* loaded from: classes9.dex */
    public static final class a extends SQLiteOpenHelper {
        public a(Context context) {
            super(context, "cache.db", (SQLiteDatabase.CursorFactory) null, (int) CacheProvider.DATABASE_VERSION);
        }

        public static ArrayList a() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new yd0());
            arrayList.add(new rm0());
            arrayList.add(new dfb());
            arrayList.add(new og0());
            arrayList.add(new nm0());
            return arrayList;
        }

        public static void c(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            kg8.K(CacheProvider.TAG, cfi.a("updateDatabase, from = ", i, ", to = ", i2), null);
            if (i < i2) {
                Iterator it = a().iterator();
                while (it.hasNext()) {
                    try {
                        ((rw1) it.next()).d(sQLiteDatabase, i, i2);
                    } catch (Exception e) {
                        kg8.o(CacheProvider.TAG, "updateDatabase, e: ", e);
                    }
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
            super.onConfigure(sQLiteDatabase);
            eu2.f3847a.getClass();
            Intrinsics.checkNotNullParameter(sQLiteDatabase, "db");
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onCreate(SQLiteDatabase sQLiteDatabase) {
            c(sQLiteDatabase, 0, CacheProvider.DATABASE_VERSION);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            kg8.K(CacheProvider.TAG, cfi.a("downDatabase, from = ", i, ", to = ", i2), null);
            m65.f(sQLiteDatabase);
            if (i > i2) {
                Iterator it = a().iterator();
                while (it.hasNext()) {
                    try {
                        ((rw1) it.next()).b(sQLiteDatabase, i, i2);
                    } catch (Exception e) {
                        kg8.o(CacheProvider.TAG, "dispatchDatabaseDown, e: ", e);
                    }
                }
            }
            c(sQLiteDatabase, 0, i2);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onOpen(SQLiteDatabase sQLiteDatabase) {
            super.onOpen(sQLiteDatabase);
            sQLiteDatabase.enableWriteAheadLogging();
            sQLiteDatabase.execSQL("PRAGMA synchronous = NORMAL");
            kg8.d(CacheProvider.TAG, "onOpen, is wal = " + sQLiteDatabase.isWriteAheadLoggingEnabled());
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            c(sQLiteDatabase, i, i2);
        }
    }

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        URI_MATCHER = uriMatcher;
        uriMatcher.addURI("com.oplus.gallery.database.provider.cache", "albumTable", 1);
        uriMatcher.addURI("com.oplus.gallery.database.provider.cache", "albumTable/#", 2);
        uriMatcher.addURI("com.oplus.gallery.database.provider.cache", "albumCountTab", 3);
        uriMatcher.addURI("com.oplus.gallery.database.provider.cache", "albumCountTab/#", 4);
        uriMatcher.addURI("com.oplus.gallery.database.provider.cache", "albumSceneTable", 5);
        uriMatcher.addURI("com.oplus.gallery.database.provider.cache", "albumSceneTable/#", 6);
        uriMatcher.addURI("com.oplus.gallery.database.provider.cache", "raw_query", 7);
        uriMatcher.addURI("com.oplus.gallery.database.provider.cache", "key_value_store", 8);
        uriMatcher.addURI("com.oplus.gallery.database.provider.cache", "key_value_store/#", 9);
        uriMatcher.addURI("com.oplus.gallery.database.provider.cache", "albumGroup", 10);
        uriMatcher.addURI("com.oplus.gallery.database.provider.cache", "albumGroup/#", 11);
        uriMatcher.addURI("com.oplus.gallery.database.provider.cache", "albumShortcut", 12);
        uriMatcher.addURI("com.oplus.gallery.database.provider.cache", "albumShortcut/#", 13);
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

    private String getMatchTable(Uri uri) {
        switch (URI_MATCHER.match(uri)) {
            case 1:
            case 2:
            case 5:
            case 6:
                return FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM;
            case 3:
            case 4:
                return "album_count";
            case 7:
            default:
                return null;
            case 8:
            case 9:
                return "key_value_store";
            case 10:
            case 11:
                return "album_group";
            case 12:
            case 13:
                return "album_shortcut";
        }
    }

    private String getOperationType(@NonNull ArrayList<ContentProviderOperation> arrayList) {
        ContentProviderOperation contentProviderOperation = arrayList.get(0);
        if (contentProviderOperation.isInsert()) {
            if (arrayList.size() == 1) {
                return "insert";
            }
            return "insert_m";
        } else if (contentProviderOperation.isDelete()) {
            if (arrayList.size() == 1) {
                return IndexProtocol.METHOD_DELETE;
            }
            return "delete_m";
        } else if (!contentProviderOperation.isUpdate()) {
            return null;
        } else {
            if (arrayList.size() == 1) {
                return IndexProtocol.METHOD_UPDATE;
            }
            return "update_m";
        }
    }

    public static boolean hasMatchWhere(Uri uri) {
        int match = URI_MATCHER.match(uri);
        if (match == 2 || match == 4) {
            return true;
        }
        return false;
    }

    private Uri insertInternal(Uri uri, String str, ContentValues contentValues) {
        SQLiteDatabase writableDatabase = this.mDatabase.getWritableDatabase();
        if (writableDatabase == null) {
            throw new IllegalStateException(lda.b("insertInternal, Couldn't open database for table: ", str));
        } else if (!TextUtils.isEmpty(str)) {
            long insert = writableDatabase.insert(str, null, new ContentValues(contentValues));
            if (insert > 0) {
                return ContentUris.withAppendedId(uri, insert);
            }
            return null;
        } else {
            throw new IllegalStateException(lda.b("insertInternal, Unknown table: ", str));
        }
    }

    @SuppressLint({"WrongConstant"})
    private void notifyUri(Uri uri) {
        try {
            if (uri.getBooleanQueryParameter("no-notify", false)) {
                kg8.d(TAG, "notifyUri, no need notify return");
            } else if (getContext() != null) {
                getContext().getContentResolver().notifyChange(uri, (ContentObserver) null, 32768);
            }
        } catch (Exception e) {
            kg8.n(TAG, "notifyUri uri: " + uri + ", e: " + e);
        }
    }

    private Cursor queryInternal(@NonNull Uri uri, SQLiteDatabase sQLiteDatabase, String str, String[] strArr, Bundle bundle) {
        if (!TextUtils.isEmpty(str)) {
            String[] stringArray = bundle.getStringArray("android:query-arg-sql-selection-args");
            String string = bundle.getString("android:query-arg-sql-selection");
            String string2 = bundle.getString("android:query-arg-sql-sort-order");
            String string3 = bundle.getString("android:query-arg-sql-group-by");
            String string4 = bundle.getString("android:query-arg-sql-having");
            String string5 = bundle.getString("android:query-arg-sql-limit");
            ArrayList arrayList = new ArrayList();
            SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
            w90.l(uri, sQLiteQueryBuilder);
            sQLiteQueryBuilder.setTables(str);
            if (hasMatchWhere(uri)) {
                sQLiteQueryBuilder.appendWhere("album_id=?");
                arrayList.add(uri.getPathSegments().get(1));
            }
            return sQLiteQueryBuilder.query(sQLiteDatabase, strArr, string, combine(arrayList, stringArray), string3, string4, string2, string5);
        }
        throw new IllegalStateException(lda.b("query, Unknown table: ", str));
    }

    private Cursor rawQuery(SQLiteDatabase sQLiteDatabase, String str, Bundle bundle, CancellationSignal cancellationSignal) {
        String string = bundle.getString("gallery3d:query-raw-sql");
        if (!TextUtils.isEmpty(string)) {
            return sQLiteDatabase.rawQuery(string, bundle.getStringArray("android:query-arg-sql-selection-args"), cancellationSignal);
        }
        kg8.n(TAG, "query, rawSql is null, table: " + str);
        return null;
    }

    @Override // android.content.ContentProvider
    @NonNull
    public ContentProviderResult[] applyBatch(@NonNull ArrayList<ContentProviderOperation> arrayList) {
        try {
            if (!arrayList.isEmpty()) {
                getMatchTable(arrayList.get(0).getUri());
                getOperationType(arrayList);
                SQLiteDatabase writableDatabase = this.mDatabase.getWritableDatabase();
                if (writableDatabase != null) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<ContentProviderOperation> it = arrayList.iterator();
                    while (it.hasNext()) {
                        Uri uri = it.next().getUri();
                        if (!arrayList2.contains(uri)) {
                            arrayList2.add(uri);
                        }
                    }
                    writableDatabase.beginTransaction();
                    ContentProviderResult[] applyBatch = super.applyBatch(arrayList);
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        notifyUri((Uri) it2.next());
                    }
                    return applyBatch;
                }
                throw new IllegalStateException("applyBatch, Couldn't open database.");
            }
            throw new IllegalStateException("applyBatch, operations is null or empty.");
        } catch (Exception e) {
            k85.b("applyBatch, error: ", e, TAG);
            throw e;
        }
    }

    @Override // android.content.ContentProvider
    public int bulkInsert(@NonNull Uri uri, @NonNull ContentValues[] contentValuesArr) {
        String matchTable = getMatchTable(uri);
        try {
            SQLiteDatabase writableDatabase = this.mDatabase.getWritableDatabase();
            if (writableDatabase != null) {
                if (contentValuesArr.length <= 0) {
                    kg8.n(TAG, "bulkInsert, values is null or empty. table: " + matchTable);
                    return 0;
                }
                writableDatabase.beginTransaction();
                int length = contentValuesArr.length;
                for (ContentValues contentValues : contentValuesArr) {
                    if (contentValues != null) {
                        insertInternal(uri, matchTable, contentValues);
                    }
                }
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
                notifyUri(uri);
                return length;
            }
            throw new IllegalStateException("bulkInsert, Couldn't open database for table: " + matchTable);
        } catch (Exception e) {
            kg8.n(TAG, "bulkInsert uri: " + uri + ", exception: " + e);
            throw e;
        }
    }

    @Override // android.content.ContentProvider
    public int delete(@NonNull Uri uri, String str, String[] strArr) {
        String str2;
        String matchTable = getMatchTable(uri);
        try {
            SQLiteDatabase writableDatabase = this.mDatabase.getWritableDatabase();
            if (writableDatabase == null) {
                throw new IllegalStateException("delete, Couldn't open database for table: " + matchTable);
            } else if (!TextUtils.isEmpty(matchTable)) {
                if (hasMatchWhere(uri)) {
                    str2 = "album_id=" + uri.getPathSegments().get(1);
                } else {
                    str2 = null;
                }
                if (TextUtils.isEmpty(str)) {
                    str = str2;
                } else if (!TextUtils.isEmpty(str2)) {
                    str = str2 + " AND (" + str + ")";
                }
                int delete = writableDatabase.delete(matchTable, str, strArr);
                if (delete > 0 && !writableDatabase.inTransaction()) {
                    notifyUri(uri);
                }
                return delete;
            } else {
                throw new IllegalStateException("delete, Unknown table: " + matchTable);
            }
        } catch (Exception e) {
            kg8.n(TAG, "delete, uri: " + uri + ", error: " + e);
            throw e;
        }
    }

    @Override // android.content.ContentProvider
    public String getType(@NonNull Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(@NonNull Uri uri, ContentValues contentValues) {
        try {
            Uri insertInternal = insertInternal(uri, getMatchTable(uri), contentValues);
            if (insertInternal != null) {
                notifyUri(uri);
            }
            return insertInternal;
        } catch (Exception e) {
            kg8.n(TAG, "insert uri: " + uri + ", exception: " + e);
            throw e;
        }
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        this.mDatabase = new a(getContext());
        kg8.I(TAG, "onCreate");
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return query(uri, strArr, m65.d(str, str2, uri.getQueryParameter("limit"), strArr2), null);
    }

    @Override // android.content.ContentProvider
    public int update(@NonNull Uri uri, ContentValues contentValues, String str, String[] strArr) {
        String str2;
        String matchTable = getMatchTable(uri);
        try {
            SQLiteDatabase writableDatabase = this.mDatabase.getWritableDatabase();
            if (writableDatabase == null) {
                throw new IllegalStateException("update, Couldn't open database for table: " + matchTable);
            } else if (!TextUtils.isEmpty(matchTable)) {
                if (hasMatchWhere(uri)) {
                    str2 = "album_id=" + uri.getPathSegments().get(1);
                } else {
                    str2 = null;
                }
                if (TextUtils.isEmpty(str)) {
                    str = str2;
                } else if (!TextUtils.isEmpty(str2)) {
                    str = str2 + " AND (" + str + ")";
                }
                int update = writableDatabase.update(matchTable, contentValues, str, strArr);
                if (update > 0 && !writableDatabase.inTransaction()) {
                    notifyUri(uri);
                }
                return update;
            } else {
                throw new IllegalStateException("update, Unknown table: " + matchTable);
            }
        } catch (Exception e) {
            k85.b("update, error: ", e, TAG);
            throw e;
        }
    }

    @Override // android.content.ContentProvider
    public Cursor query(@NonNull Uri uri, String[] strArr, Bundle bundle, CancellationSignal cancellationSignal) {
        String matchTable = getMatchTable(uri);
        try {
            SQLiteDatabase readableDatabase = this.mDatabase.getReadableDatabase();
            if (readableDatabase != null) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                int match = URI_MATCHER.match(uri);
                if (match == 7) {
                    return rawQuery(readableDatabase, matchTable, bundle, cancellationSignal);
                }
                if (!(match == 5 || match == 6)) {
                    return queryInternal(uri, readableDatabase, matchTable, strArr, bundle);
                }
                sm0.f9984a.getClass();
                return sm0.a(uri, readableDatabase, strArr, bundle, cancellationSignal);
            }
            throw new IllegalStateException("query, Couldn't open database for table: " + matchTable);
        } catch (Exception e) {
            kg8.o(TAG, "query, uri: " + uri + ", error: " + e, null);
            throw e;
        }
    }
}
