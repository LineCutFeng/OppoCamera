package com.oplus.gallery.foundation.database.provider;

import android.content.ContentProvider;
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
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.cfi;
import com.oplus.aiunit.vision.csn;
import com.oplus.aiunit.vision.dsn;
import com.oplus.aiunit.vision.eun;
import com.oplus.aiunit.vision.fzn;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.m65;
import com.oplus.aiunit.vision.mbd;
import com.oplus.aiunit.vision.ppn;
import com.oplus.aiunit.vision.rw1;
import com.oplus.aiunit.vision.rzn;
import com.oplus.aiunit.vision.w90;
import com.oplus.aiunit.vision.znn;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WatermarkMasterProvider.kt */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 42\u00020\u0001:\u000256B\u0007¢\u0006\u0004\b2\u00103J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J0\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002JI\u0010\u0011\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00042\u0010\u0010\u0010\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J3\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00132\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J$\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002J\u0010\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u001a\u0010 \u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0002J\b\u0010!\u001a\u00020\u001bH\u0016JQ\u0010%\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0010\u0010\u0010\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\u000f2\b\u0010\"\u001a\u0004\u0018\u00010\u00042\u0010\u0010#\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\u000f2\b\u0010$\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b%\u0010&J?\u0010%\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0010\u0010\u0010\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b%\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u001c\u0010*\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010)\u001a\u0004\u0018\u00010\u0018H\u0016J3\u0010+\u001a\u00020\u001d2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\"\u001a\u0004\u0018\u00010\u00042\u0010\u0010#\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b+\u0010,J=\u0010-\u001a\u00020\u001d2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010)\u001a\u0004\u0018\u00010\u00182\b\u0010\"\u001a\u0004\u0018\u00010\u00042\u0010\u0010#\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b-\u0010.R\u0018\u00100\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00067"}, d2 = {"Lcom/oplus/gallery/foundation/database/provider/WatermarkMasterProvider;", "Landroid/content/ContentProvider;", "Landroid/net/Uri;", "uri", "", "getMatchTable", "Landroid/database/sqlite/SQLiteDatabase;", "db", "table", "Landroid/os/Bundle;", "queryArgs", "Landroid/os/CancellationSignal;", "signal", "Landroid/database/Cursor;", "rawQuery", "", "projection", "queryInternal", "(Landroid/net/Uri;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;[Ljava/lang/String;Landroid/os/Bundle;)Landroid/database/Cursor;", "", "prepend", "userArgs", IPluginMetaDelegate.HdrEditScheme.EDIT_SCHEME_COMBINE, "(Ljava/util/List;[Ljava/lang/String;)[Ljava/lang/String;", "Landroid/content/ContentValues;", "initialValues", "insertInternal", "", "hasMatchWhere", "", Downloads.Impl.COLUMN_FLAGS, "", "notifyUri", "onCreate", "selection", "selectionArgs", "sortOrder", AIAskManager.KEY_QUERY, "(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;", "(Landroid/net/Uri;[Ljava/lang/String;Landroid/os/Bundle;Landroid/os/CancellationSignal;)Landroid/database/Cursor;", "getType", "values", "insert", IndexProtocol.METHOD_DELETE, "(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I", IndexProtocol.METHOD_UPDATE, "(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I", "Lcom/oplus/gallery/foundation/database/provider/WatermarkMasterProvider$b;", "mDatabase", "Lcom/oplus/gallery/foundation/database/provider/WatermarkMasterProvider$b;", "<init>", "()V", "Companion", com.baidu.mapauto.auth.net.a.b, "b", "libdbaccess_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nWatermarkMasterProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkMasterProvider.kt\ncom/oplus/gallery/foundation/database/provider/WatermarkMasterProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,437:1\n1#2:438\n26#3:439\n13374#4,3:440\n*S KotlinDebug\n*F\n+ 1 WatermarkMasterProvider.kt\ncom/oplus/gallery/foundation/database/provider/WatermarkMasterProvider\n*L\n235#1:439\n242#1:440,3\n*E\n"})
/* loaded from: classes9.dex */
public final class WatermarkMasterProvider extends ContentProvider {
    public static final a Companion = new a();
    private static final String DATABASE_NAME = "watermark_master.db";
    private static final int DATABASE_VERSION = 2;
    private static final int MULTILANGUGE_WORD = 15;
    private static final int MULTILANGUGE_WORD_ID = 16;
    private static final int RAW_QUERY = 17;
    public static final String TAG = "g_db.WatermarkProvider";
    private static final UriMatcher URI_MATCHER;
    public static final int VERSION_1 = 1;
    public static final int VERSION_2 = 2;
    private static final int WATERMARK_CORNER_MARK = 13;
    private static final int WATERMARK_CORNER_MARK_ID = 14;
    private static final int WATERMARK_GREETING = 11;
    private static final int WATERMARK_GREETING_ID = 12;
    private static final int WATERMARK_GUIDE_POP = 5;
    private static final int WATERMARK_GUIDE_POP_ID = 6;
    private static final int WATERMARK_MASTER_STYLE = 7;
    private static final int WATERMARK_MASTER_STYLE_ID = 8;
    private static final int WATERMARK_SERIES = 1;
    private static final int WATERMARK_SERIES_ID = 2;
    private static final int WATERMARK_STYLE_RESOURCE = 9;
    private static final int WATERMARK_STYLE_RESOURCE_ID = 10;
    private static final int WATERMARK_TYPE_BUTTON = 3;
    private static final int WATERMARK_TYPE_BUTTON_ID = 4;
    private b mDatabase;

    /* compiled from: WatermarkMasterProvider.kt */
    /* loaded from: classes9.dex */
    public static final class a {
    }

    /* compiled from: WatermarkMasterProvider.kt */
    /* loaded from: classes9.dex */
    public static final class b extends SQLiteOpenHelper {
        public b(Context context) {
            super(context, WatermarkMasterProvider.DATABASE_NAME, (SQLiteDatabase.CursorFactory) null, 2);
        }

        public static ArrayList a() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new fzn());
            arrayList.add(new znn());
            arrayList.add(new dsn());
            arrayList.add(new eun());
            arrayList.add(new rzn());
            arrayList.add(new csn());
            arrayList.add(new ppn());
            arrayList.add(new mbd());
            return arrayList;
        }

        public static void c(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            Object obj;
            kg8.b(WatermarkMasterProvider.TAG, 3, cfi.a("updateDatabase, from = ", i, ", to = ", i2));
            if (i < i2) {
                Iterator it = a().iterator();
                while (it.hasNext()) {
                    rw1 rw1 = (rw1) it.next();
                    try {
                        Result.Companion companion = Result.Companion;
                        rw1.d(sQLiteDatabase, i, i2);
                        obj = Result.m99constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable r3 = Result.m102exceptionOrNullimpl(obj);
                    if (r3 != null) {
                        kg8.l(WatermarkMasterProvider.TAG, 3, "updateDatabase, IllegalArgumentException: ", r3);
                    }
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onCreate(SQLiteDatabase sQLiteDatabase) {
            if (sQLiteDatabase != null) {
                c(sQLiteDatabase, 0, 2);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            Object obj;
            kg8.b(WatermarkMasterProvider.TAG, 3, cfi.a("downDatabase, from = ", i, ", to = ", i2));
            if (sQLiteDatabase != null) {
                m65.f(sQLiteDatabase);
                if (i > i2) {
                    Iterator it = a().iterator();
                    while (it.hasNext()) {
                        rw1 rw1 = (rw1) it.next();
                        try {
                            Result.Companion companion = Result.Companion;
                            rw1.b(sQLiteDatabase, i, i2);
                            obj = Result.m99constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                        }
                        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
                        if (r2 != null) {
                            kg8.l(WatermarkMasterProvider.TAG, 3, "dispatchDatabaseDown, IllegalArgumentException: ", r2);
                        }
                    }
                }
                c(sQLiteDatabase, 0, i2);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onOpen(SQLiteDatabase sQLiteDatabase) {
            Intrinsics.checkNotNullParameter(sQLiteDatabase, "db");
            super.onOpen(sQLiteDatabase);
            sQLiteDatabase.enableWriteAheadLogging();
            sQLiteDatabase.execSQL("PRAGMA synchronous = NORMAL");
            kg8.b(WatermarkMasterProvider.TAG, 3, "onOpen, is wal = " + sQLiteDatabase.isWriteAheadLoggingEnabled());
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            if (sQLiteDatabase != null) {
                c(sQLiteDatabase, i, i2);
            }
        }
    }

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        uriMatcher.addURI("com.oplus.gallery.database.provider.watermark_master", "watermark_master_series", 1);
        uriMatcher.addURI("com.oplus.gallery.database.provider.watermark_master", "watermark_master_series/#", 2);
        uriMatcher.addURI("com.oplus.gallery.database.provider.watermark_master", "watermark_type_button", 3);
        uriMatcher.addURI("com.oplus.gallery.database.provider.watermark_master", "watermark_type_button/#", 4);
        uriMatcher.addURI("com.oplus.gallery.database.provider.watermark_master", "watermark_guide_pop", 5);
        uriMatcher.addURI("com.oplus.gallery.database.provider.watermark_master", "watermark_guide_pop/#", 6);
        uriMatcher.addURI("com.oplus.gallery.database.provider.watermark_master", "watermark_master_style", 7);
        uriMatcher.addURI("com.oplus.gallery.database.provider.watermark_master", "watermark_master_style/#", 8);
        uriMatcher.addURI("com.oplus.gallery.database.provider.watermark_master", "watermark_style_resource", 9);
        uriMatcher.addURI("com.oplus.gallery.database.provider.watermark_master", "watermark_style_resource/#", 10);
        uriMatcher.addURI("com.oplus.gallery.database.provider.watermark_master", "watermark_greeting", 11);
        uriMatcher.addURI("com.oplus.gallery.database.provider.watermark_master", "watermark_greeting/#", 12);
        uriMatcher.addURI("com.oplus.gallery.database.provider.watermark_master", "watermark_corner_mark", 13);
        uriMatcher.addURI("com.oplus.gallery.database.provider.watermark_master", "watermark_corner_mark/#", 14);
        uriMatcher.addURI("com.oplus.gallery.database.provider.watermark_master", "watermark_multiLanguage_word", 15);
        uriMatcher.addURI("com.oplus.gallery.database.provider.watermark_master", "watermark_multiLanguage_word/#", 16);
        uriMatcher.addURI("com.oplus.gallery.database.provider.watermark_master", "raw_query", 17);
        URI_MATCHER = uriMatcher;
    }

    private final String[] combine(List<String> list, String[] strArr) {
        int i;
        int i2 = 0;
        if (!list.isEmpty()) {
            if (strArr != null) {
                i = strArr.length;
            } else {
                i = 0;
            }
            int size = list.size() + i;
            String[] strArr2 = new String[size];
            for (int i3 = 0; i3 < size; i3++) {
                strArr2[i3] = "";
            }
            int size2 = list.size();
            for (int i4 = 0; i4 < size2; i4++) {
                strArr2[i4] = list.get(i4);
            }
            if (strArr != null) {
                int length = strArr.length;
                int i5 = 0;
                while (i2 < length) {
                    strArr2[list.size() + i5] = strArr[i2];
                    i2++;
                    i5++;
                }
            }
            return strArr2;
        } else if (strArr == null) {
            return new String[0];
        } else {
            return strArr;
        }
    }

    private final String getMatchTable(Uri uri) {
        switch (URI_MATCHER.match(uri)) {
            case 1:
            case 2:
                return "watermark_master_series";
            case 3:
            case 4:
                return "watermark_type_button";
            case 5:
            case 6:
                return "watermark_guide_pop";
            case 7:
            case 8:
                return "watermark_master_style";
            case 9:
            case 10:
                return "watermark_style_resource";
            case 11:
            case 12:
                return "watermark_greeting";
            case 13:
            case 14:
                return "watermark_corner_mark";
            case 15:
            case 16:
                return "watermark_multiLanguage_word";
            case 17:
                return "raw_query";
            default:
                return null;
        }
    }

    private final boolean hasMatchWhere(Uri uri) {
        int match = URI_MATCHER.match(uri);
        if (match == 2 || match == 4 || match == 6 || match == 8 || match == 10 || match == 12 || match == 14 || match == 16) {
            return true;
        }
        return false;
    }

    private final Uri insertInternal(Uri uri, String str, ContentValues contentValues) {
        SQLiteDatabase sQLiteDatabase;
        boolean z;
        b bVar = this.mDatabase;
        if (bVar != null) {
            sQLiteDatabase = bVar.getWritableDatabase();
        } else {
            sQLiteDatabase = null;
        }
        if (sQLiteDatabase != null) {
            if (str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                long insert = sQLiteDatabase.insert(str, null, new ContentValues(contentValues));
                if (insert > 0) {
                    return ContentUris.withAppendedId(uri, insert);
                }
                return null;
            }
            throw new IllegalStateException(lda.b("insertInternal, Unknown table: ", str));
        }
        throw new IllegalStateException(lda.b("insertInternal, Couldn't open database for table: ", str));
    }

    private final void notifyUri(Uri uri, int i) {
        Object obj;
        Unit unit;
        try {
            Result.Companion companion = Result.Companion;
            Context context = getContext();
            if (context != null) {
                context.getContentResolver().notifyChange(uri, (ContentObserver) null, i);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            kg8.l(TAG, 3, "notifyUri uri: " + uri + ", e: " + r2, null);
        }
    }

    public static /* synthetic */ void notifyUri$default(WatermarkMasterProvider watermarkMasterProvider, Uri uri, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 1;
        }
        watermarkMasterProvider.notifyUri(uri, i);
    }

    private final Cursor queryInternal(Uri uri, SQLiteDatabase sQLiteDatabase, String str, String[] strArr, Bundle bundle) {
        String[] strArr2;
        String str2;
        String str3;
        String str4;
        String str5;
        if (!TextUtils.isEmpty(str)) {
            String str6 = null;
            if (bundle != null) {
                strArr2 = bundle.getStringArray("android:query-arg-sql-selection-args");
            } else {
                strArr2 = null;
            }
            if (bundle != null) {
                str2 = bundle.getString("android:query-arg-sql-selection");
            } else {
                str2 = null;
            }
            if (bundle != null) {
                str3 = bundle.getString("android:query-arg-sql-sort-order");
            } else {
                str3 = null;
            }
            if (bundle != null) {
                str4 = bundle.getString("android:query-arg-sql-group-by");
            } else {
                str4 = null;
            }
            if (bundle != null) {
                str5 = bundle.getString("android:query-arg-sql-having");
            } else {
                str5 = null;
            }
            if (bundle != null) {
                str6 = bundle.getString("android:query-arg-sql-limit");
            }
            ArrayList arrayList = new ArrayList();
            SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
            w90.l(uri, sQLiteQueryBuilder);
            sQLiteQueryBuilder.setTables(str);
            if (hasMatchWhere(uri)) {
                sQLiteQueryBuilder.appendWhere("_id=?");
                arrayList.add(uri.getPathSegments().get(1));
            }
            return sQLiteQueryBuilder.query(sQLiteDatabase, strArr, str2, combine(arrayList, strArr2), str4, str5, str3, str6);
        }
        throw new IllegalStateException(lda.b("query, Unknown table: ", str));
    }

    private final Cursor rawQuery(SQLiteDatabase sQLiteDatabase, String str, Bundle bundle, CancellationSignal cancellationSignal) {
        String str2;
        String[] strArr;
        if (bundle != null) {
            str2 = bundle.getString("gallery3d:query-raw-sql");
        } else {
            str2 = null;
        }
        if (TextUtils.isEmpty(str2)) {
            kg8.l(TAG, 3, "query, rawSql is null, table: " + str, null);
            return null;
        }
        if (bundle != null) {
            strArr = bundle.getStringArray("android:query-arg-sql-selection-args");
        } else {
            strArr = null;
        }
        if (str2 != null) {
            return sQLiteDatabase.rawQuery(str2, strArr, cancellationSignal);
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x005c, code lost:
        r9 = r0 + " AND (" + r9 + ')';
     */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0076  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00ac  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00b3  */
    @Override // android.content.ContentProvider
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int delete(android.net.Uri r8, java.lang.String r9, java.lang.String[] r10) {
        /*
            r7 = this;
            java.lang.String r0 = "delete, Couldn't open database for table: "
            java.lang.String r1 = "_id="
            java.lang.String r2 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r2)
            java.lang.String r2 = r7.getMatchTable(r8)
            if (r2 == 0) goto L_0x00d0
            r3 = 0
            kotlin.Result$Companion r4 = kotlin.Result.Companion     // Catch: all -> 0x009b
            com.oplus.gallery.foundation.database.provider.WatermarkMasterProvider$b r4 = r7.mDatabase     // Catch: all -> 0x009b
            if (r4 == 0) goto L_0x001c
            android.database.sqlite.SQLiteDatabase r4 = r4.getWritableDatabase()     // Catch: all -> 0x009b
            goto L_0x001d
        L_0x001c:
            r4 = r3
        L_0x001d:
            if (r4 == 0) goto L_0x0091
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)     // Catch: all -> 0x009b
            boolean r0 = r7.hasMatchWhere(r8)     // Catch: all -> 0x009b
            r5 = 1
            if (r0 == 0) goto L_0x0040
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: all -> 0x009b
            r0.<init>(r1)     // Catch: all -> 0x009b
            java.util.List r1 = r8.getPathSegments()     // Catch: all -> 0x009b
            java.lang.Object r1 = r1.get(r5)     // Catch: all -> 0x009b
            java.lang.String r1 = (java.lang.String) r1     // Catch: all -> 0x009b
            r0.append(r1)     // Catch: all -> 0x009b
            java.lang.String r0 = r0.toString()     // Catch: all -> 0x009b
            goto L_0x0041
        L_0x0040:
            r0 = r3
        L_0x0041:
            r1 = 0
            if (r9 == 0) goto L_0x004d
            int r6 = r9.length()     // Catch: all -> 0x009b
            if (r6 != 0) goto L_0x004b
            goto L_0x004d
        L_0x004b:
            r6 = r1
            goto L_0x004e
        L_0x004d:
            r6 = r5
        L_0x004e:
            if (r6 != 0) goto L_0x0076
            if (r0 == 0) goto L_0x005a
            int r6 = r0.length()     // Catch: all -> 0x009b
            if (r6 != 0) goto L_0x0059
            goto L_0x005a
        L_0x0059:
            r5 = r1
        L_0x005a:
            if (r5 != 0) goto L_0x0077
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: all -> 0x009b
            r1.<init>()     // Catch: all -> 0x009b
            r1.append(r0)     // Catch: all -> 0x009b
            java.lang.String r0 = " AND ("
            r1.append(r0)     // Catch: all -> 0x009b
            r1.append(r9)     // Catch: all -> 0x009b
            r9 = 41
            r1.append(r9)     // Catch: all -> 0x009b
            java.lang.String r9 = r1.toString()     // Catch: all -> 0x009b
            goto L_0x0077
        L_0x0076:
            r9 = r0
        L_0x0077:
            int r9 = r4.delete(r2, r9, r10)     // Catch: all -> 0x009b
            if (r9 <= 0) goto L_0x0088
            boolean r10 = r4.inTransaction()     // Catch: all -> 0x009b
            if (r10 != 0) goto L_0x0088
            r10 = 16
            r7.notifyUri(r8, r10)     // Catch: all -> 0x009b
        L_0x0088:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r9)     // Catch: all -> 0x009b
            java.lang.Object r7 = kotlin.Result.m99constructorimpl(r7)     // Catch: all -> 0x009b
            goto L_0x00a6
        L_0x0091:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException     // Catch: all -> 0x009b
            java.lang.String r9 = r0.concat(r2)     // Catch: all -> 0x009b
            r7.<init>(r9)     // Catch: all -> 0x009b
            throw r7     // Catch: all -> 0x009b
        L_0x009b:
            r7 = move-exception
            kotlin.Result$Companion r9 = kotlin.Result.Companion
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)
            java.lang.Object r7 = kotlin.Result.m99constructorimpl(r7)
        L_0x00a6:
            java.lang.Throwable r9 = kotlin.Result.m102exceptionOrNullimpl(r7)
            if (r9 != 0) goto L_0x00b3
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            return r7
        L_0x00b3:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r10 = "delete, uri: "
            r7.<init>(r10)
            r7.append(r8)
            java.lang.String r8 = ", error: "
            r7.append(r8)
            r7.append(r9)
            java.lang.String r7 = r7.toString()
            java.lang.String r8 = "g_db.WatermarkProvider"
            r10 = 3
            com.oplus.aiunit.vision.kg8.l(r8, r10, r7, r3)
            throw r9
        L_0x00d0:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "delete, Unknown table: null"
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.foundation.database.provider.WatermarkMasterProvider.delete(android.net.Uri, java.lang.String, java.lang.String[]):int");
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        Object obj;
        Intrinsics.checkNotNullParameter(uri, "uri");
        String matchTable = getMatchTable(uri);
        if (matchTable != null) {
            try {
                Result.Companion companion = Result.Companion;
                Uri insertInternal = insertInternal(uri, matchTable, contentValues);
                if (insertInternal != null) {
                    notifyUri(uri, 4);
                }
                obj = Result.m99constructorimpl(insertInternal);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r4 = Result.m102exceptionOrNullimpl(obj);
            if (r4 == null) {
                return (Uri) obj;
            }
            kg8.l(TAG, 3, "insert uri: " + uri + ", exception: " + r4, null);
            throw r4;
        }
        throw new IllegalStateException("insert, Unknown table: null");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        this.mDatabase = new b(getContext());
        kg8.b(TAG, 3, "onCreate");
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return query(uri, strArr, m65.d(str, str2, uri.getQueryParameter("limit"), strArr2), null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00b6  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00bd  */
    @Override // android.content.ContentProvider
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int update(android.net.Uri r8, android.content.ContentValues r9, java.lang.String r10, java.lang.String[] r11) {
        /*
            r7 = this;
            java.lang.String r0 = "update, Couldn't open database for table: "
            java.lang.String r1 = "_id="
            java.lang.String r2 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r2)
            java.lang.String r2 = r7.getMatchTable(r8)
            if (r2 == 0) goto L_0x00d4
            int r3 = r2.length()
            r4 = 0
            r5 = 1
            if (r3 != 0) goto L_0x001b
            r3 = r5
            goto L_0x001c
        L_0x001b:
            r3 = r4
        L_0x001c:
            if (r3 != 0) goto L_0x00c7
            r3 = 0
            kotlin.Result$Companion r6 = kotlin.Result.Companion     // Catch: all -> 0x00a5
            com.oplus.gallery.foundation.database.provider.WatermarkMasterProvider$b r6 = r7.mDatabase     // Catch: all -> 0x00a5
            if (r6 == 0) goto L_0x002a
            android.database.sqlite.SQLiteDatabase r6 = r6.getWritableDatabase()     // Catch: all -> 0x00a5
            goto L_0x002b
        L_0x002a:
            r6 = r3
        L_0x002b:
            if (r6 == 0) goto L_0x009b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)     // Catch: all -> 0x00a5
            boolean r0 = r7.hasMatchWhere(r8)     // Catch: all -> 0x00a5
            if (r0 == 0) goto L_0x004d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: all -> 0x00a5
            r0.<init>(r1)     // Catch: all -> 0x00a5
            java.util.List r1 = r8.getPathSegments()     // Catch: all -> 0x00a5
            java.lang.Object r1 = r1.get(r5)     // Catch: all -> 0x00a5
            java.lang.String r1 = (java.lang.String) r1     // Catch: all -> 0x00a5
            r0.append(r1)     // Catch: all -> 0x00a5
            java.lang.String r0 = r0.toString()     // Catch: all -> 0x00a5
            goto L_0x004e
        L_0x004d:
            r0 = r3
        L_0x004e:
            if (r10 == 0) goto L_0x0059
            boolean r1 = kotlin.text.StringsKt.isBlank(r10)     // Catch: all -> 0x00a5
            if (r1 == 0) goto L_0x0057
            goto L_0x0059
        L_0x0057:
            r1 = r4
            goto L_0x005a
        L_0x0059:
            r1 = r5
        L_0x005a:
            if (r1 != 0) goto L_0x0081
            if (r0 == 0) goto L_0x0064
            boolean r1 = kotlin.text.StringsKt.isBlank(r0)     // Catch: all -> 0x00a5
            if (r1 == 0) goto L_0x0065
        L_0x0064:
            r4 = r5
        L_0x0065:
            if (r4 != 0) goto L_0x0080
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: all -> 0x00a5
            r1.<init>()     // Catch: all -> 0x00a5
            r1.append(r0)     // Catch: all -> 0x00a5
            java.lang.String r0 = " AND ("
            r1.append(r0)     // Catch: all -> 0x00a5
            r1.append(r10)     // Catch: all -> 0x00a5
            r10 = 41
            r1.append(r10)     // Catch: all -> 0x00a5
            java.lang.String r10 = r1.toString()     // Catch: all -> 0x00a5
        L_0x0080:
            r0 = r10
        L_0x0081:
            int r9 = r6.update(r2, r9, r0, r11)     // Catch: all -> 0x00a5
            if (r9 <= 0) goto L_0x0092
            boolean r10 = r6.inTransaction()     // Catch: all -> 0x00a5
            if (r10 != 0) goto L_0x0092
            r10 = 8
            r7.notifyUri(r8, r10)     // Catch: all -> 0x00a5
        L_0x0092:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r9)     // Catch: all -> 0x00a5
            java.lang.Object r7 = kotlin.Result.m99constructorimpl(r7)     // Catch: all -> 0x00a5
            goto L_0x00b0
        L_0x009b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException     // Catch: all -> 0x00a5
            java.lang.String r8 = r0.concat(r2)     // Catch: all -> 0x00a5
            r7.<init>(r8)     // Catch: all -> 0x00a5
            throw r7     // Catch: all -> 0x00a5
        L_0x00a5:
            r7 = move-exception
            kotlin.Result$Companion r8 = kotlin.Result.Companion
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)
            java.lang.Object r7 = kotlin.Result.m99constructorimpl(r7)
        L_0x00b0:
            java.lang.Throwable r8 = kotlin.Result.m102exceptionOrNullimpl(r7)
            if (r8 != 0) goto L_0x00bd
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            return r7
        L_0x00bd:
            java.lang.String r7 = "update, error: "
            java.lang.String r9 = "g_db.WatermarkProvider"
            r10 = 3
            com.oplus.aiunit.vision.v83.f(r7, r8, r9, r10, r3)
            throw r8
        L_0x00c7:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "update, Unknown table: "
            java.lang.String r8 = r8.concat(r2)
            r7.<init>(r8)
            throw r7
        L_0x00d4:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "update, Unknown table: null"
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.foundation.database.provider.WatermarkMasterProvider.update(android.net.Uri, android.content.ContentValues, java.lang.String, java.lang.String[]):int");
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, Bundle bundle, CancellationSignal cancellationSignal) {
        Object obj;
        SQLiteDatabase readableDatabase;
        Cursor cursor;
        Intrinsics.checkNotNullParameter(uri, "uri");
        String matchTable = getMatchTable(uri);
        if (matchTable != null) {
            try {
                Result.Companion companion = Result.Companion;
                b bVar = this.mDatabase;
                readableDatabase = bVar != null ? bVar.getReadableDatabase() : null;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (readableDatabase != null) {
                Intrinsics.checkNotNull(readableDatabase);
                if (bundle == null) {
                    bundle = Bundle.EMPTY;
                }
                if (URI_MATCHER.match(uri) == 17) {
                    cursor = rawQuery(readableDatabase, matchTable, bundle, cancellationSignal);
                } else {
                    cursor = queryInternal(uri, readableDatabase, matchTable, strArr, bundle);
                }
                obj = Result.m99constructorimpl(cursor);
                Throwable r10 = Result.m102exceptionOrNullimpl(obj);
                if (r10 == null) {
                    return (Cursor) obj;
                }
                kg8.l(TAG, 3, "query, uri: " + uri + ", error: " + r10, null);
                throw r10;
            }
            throw new IllegalStateException("query, Couldn't open database for table: ".concat(matchTable));
        } else {
            throw new IllegalStateException("query, Unknown table: null");
        }
    }
}
