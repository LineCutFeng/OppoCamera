package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import com.oplus.aiunit.vision.gfi;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OcrPagesV2Migrate.kt */
/* loaded from: classes9.dex */
public final class vud extends yr1 {
    public static final String[] b = {"_data", "invalid", "is_recycled", "content", "is_sync"};

    @Override // com.oplus.aiunit.vision.yr1
    public final ContentValues a(Cursor cursor) {
        String str;
        Integer num;
        Integer num2;
        String str2;
        ContentValues contentValues = new ContentValues();
        Integer num3 = null;
        if (cursor != null) {
            str = cursor.getString(0);
        } else {
            str = null;
        }
        contentValues.put("_data", str);
        if (cursor != null) {
            num = Integer.valueOf(cursor.getInt(1));
        } else {
            num = null;
        }
        contentValues.put("invalid", num);
        if (cursor != null) {
            num2 = Integer.valueOf(cursor.getInt(2));
        } else {
            num2 = null;
        }
        contentValues.put("is_recycled", num2);
        if (cursor != null) {
            str2 = cursor.getString(3);
        } else {
            str2 = null;
        }
        contentValues.put("content", str2);
        if (cursor != null) {
            num3 = Integer.valueOf(cursor.getInt(4));
        }
        contentValues.put("is_sync", num3);
        contentValues.put("model_version", (Integer) 0);
        return contentValues;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int d(Context context, SQLiteDatabase sQLiteDatabase) {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int e(Context context, SQLiteDatabase sQLiteDatabase, ContentValues[] contentValuesArr) {
        if (sQLiteDatabase == null) {
            return 0;
        }
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS ocr_pages");
        return 0;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final Uri g() {
        Uri parse = Uri.parse("content://com.oplus.gallery.database.provider.gallery/ocr_pages_v2");
        Intrinsics.checkNotNullExpressionValue(parse, "getContentUri(...)");
        return parse;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String h() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String i(boolean z) {
        return null;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int j() {
        return 32768;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String k() {
        return "OcrPagesV2Migrate";
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int m(Context context) {
        Object obj;
        kg8.b("OcrPagesV2Migrate", 3, "migrateTo, start");
        int i = 0;
        try {
            Result.Companion companion = Result.Companion;
            long currentTimeMillis = System.currentTimeMillis();
            Unit unit = null;
            Cursor o = o(null, false);
            if (o != null) {
                Cursor cursor = o;
                Cursor cursor2 = cursor;
                kg8.b("OcrPagesV2Migrate", 3, "migrateTo, need migrate count: " + cursor2.getCount() + ", query time: " + (System.currentTimeMillis() - currentTimeMillis));
                i = l(context, null, b(cursor2));
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor, null);
                unit = Unit.INSTANCE;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r12 = Result.m102exceptionOrNullimpl(obj);
        if (r12 != null) {
            kg8.l("OcrPagesV2Migrate", 3, "migrateTo, error: ", r12);
        }
        return i;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int n(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.Companion;
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 0;
            aVar.b = 20;
            aVar.h = new gw4();
            aVar.f = "SELECT COUNT(*) FROM ocr_pages";
            aVar.g = null;
            Object a2 = aVar.a().a();
            Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
            return ((Number) a2).intValue();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                kg8.l("OcrPagesV2Migrate", 3, "needMigrateCount, error", c);
            }
            return 0;
        }
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final Cursor o(SQLiteDatabase sQLiteDatabase, boolean z) {
        String str = "SELECT " + ((Object) m65.P("ocr_pages", b)) + " FROM ocr_pages";
        try {
            Result.Companion companion = Result.Companion;
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 0;
            aVar.b = 20;
            aVar.h = new e93();
            aVar.f = str;
            aVar.g = null;
            return (Cursor) aVar.a().a();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                kg8.l("OcrPagesV2Migrate", 3, "queryOldTable, fail: ", c);
            }
            return null;
        }
    }
}
