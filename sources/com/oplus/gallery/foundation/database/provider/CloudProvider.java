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
import com.oplus.aiunit.vision.k85;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.knl;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.lml;
import com.oplus.aiunit.vision.m65;
import com.oplus.aiunit.vision.qml;
import com.oplus.aiunit.vision.rw1;
import com.oplus.aiunit.vision.w90;
import com.oplus.dmp.sdk.index.IndexProtocol;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public class CloudProvider extends ContentProvider {
    private static final int RAW_QUERY = 9;
    private static final int SYNC_FACE_REQUEST = 5;
    private static final int SYNC_FACE_REQUEST_ID = 6;
    private static final int SYNC_FACE_RESPONSE = 7;
    private static final int SYNC_FACE_RESPONSE_ID = 8;
    private static final int SYNC_LABEL = 3;
    private static final int SYNC_LABEL_ID = 4;
    private static final int SYNC_OCR = 1;
    private static final int SYNC_OCR_ID = 2;
    private static final String TAG = "g_db.CloudProvider";
    private static final UriMatcher URI_MATCHER;
    private a mDatabase;

    /* loaded from: classes9.dex */
    public static final class a extends SQLiteOpenHelper {
        public a(Context context) {
            super(context, "cloud.db", (SQLiteDatabase.CursorFactory) null, 800);
        }

        public static void a(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            kg8.K(CloudProvider.TAG, cfi.a("updateDatabase, from = ", i, ", to = ", i2), null);
            if (i < i2) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new knl());
                arrayList.add(new qml());
                arrayList.add(new lml());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    try {
                        ((rw1) it.next()).d(sQLiteDatabase, i, i2);
                    } catch (Exception e) {
                        kg8.o(CloudProvider.TAG, "updateDatabase, e: ", e);
                    }
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onCreate(SQLiteDatabase sQLiteDatabase) {
            a(sQLiteDatabase, 0, 800);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            kg8.K(CloudProvider.TAG, cfi.a("downDatabase, from = ", i, ", to = ", i2), null);
            m65.f(sQLiteDatabase);
            a(sQLiteDatabase, 0, i2);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            a(sQLiteDatabase, i, i2);
        }
    }

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        URI_MATCHER = uriMatcher;
        uriMatcher.addURI("com.oplus.gallery.database.provider.cloud", "sync_ocr", 1);
        uriMatcher.addURI("com.oplus.gallery.database.provider.cloud", "sync_ocr/#", 2);
        uriMatcher.addURI("com.oplus.gallery.database.provider.cloud", "sync_label", 3);
        uriMatcher.addURI("com.oplus.gallery.database.provider.cloud", "sync_label/#", 4);
        uriMatcher.addURI("com.oplus.gallery.database.provider.cloud", "sync_face_request", 5);
        uriMatcher.addURI("com.oplus.gallery.database.provider.cloud", "sync_face_request/#", 6);
        uriMatcher.addURI("com.oplus.gallery.database.provider.cloud", "scan_face_response", 7);
        uriMatcher.addURI("com.oplus.gallery.database.provider.cloud", "scan_face_response/#", 8);
        uriMatcher.addURI("com.oplus.gallery.database.provider.cloud", "raw_query", 9);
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
                return "sync_ocr";
            case 3:
            case 4:
                return "sync_label";
            case 5:
            case 6:
                return "sync_face_request";
            case 7:
            case 8:
                return "scan_face_response";
            default:
                return null;
        }
    }

    private String getOperationType(@NonNull ArrayList<ContentProviderOperation> arrayList) {
        if (arrayList.get(0).isInsert()) {
            if (arrayList.size() == 1) {
                return "insert";
            }
            return "insert_m";
        } else if (arrayList.get(0).isDelete()) {
            if (arrayList.size() == 1) {
                return IndexProtocol.METHOD_DELETE;
            }
            return "delete_m";
        } else if (!arrayList.get(0).isUpdate()) {
            return null;
        } else {
            if (arrayList.size() == 1) {
                return IndexProtocol.METHOD_UPDATE;
            }
            return "update_m";
        }
    }

    private boolean hasMatchWhere(Uri uri) {
        int match = URI_MATCHER.match(uri);
        if (match == 2 || match == 4 || match == 6 || match == 8) {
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
            if (getContext() != null) {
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
                sQLiteQueryBuilder.appendWhere("_id=?");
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
                    getOperationType(arrayList);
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
                    str2 = "_id=" + uri.getPathSegments().get(1);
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
                    str2 = "_id=" + uri.getPathSegments().get(1);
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
                    bundle = Bundle.EMPTY;
                }
                if (URI_MATCHER.match(uri) == 9) {
                    return rawQuery(readableDatabase, matchTable, bundle, cancellationSignal);
                }
                return queryInternal(uri, readableDatabase, matchTable, strArr, bundle);
            }
            throw new IllegalStateException("query, Couldn't open database for table: " + matchTable);
        } catch (Exception e) {
            kg8.n(TAG, "query, uri: " + uri + ", error: " + e);
            throw e;
        }
    }
}
