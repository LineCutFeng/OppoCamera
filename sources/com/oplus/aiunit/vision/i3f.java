package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import com.oplus.aiunit.vision.gfi;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PersonalInfoCollectionMigrate.kt */
/* loaded from: classes9.dex */
public final class i3f extends yr1 {
    public static final String[] b = {"date_ymd", "date_millis", "request_count", "field_name", "file_name_cn", "file_name_en", "field_name_list"};

    @Override // com.oplus.aiunit.vision.yr1
    public final ContentValues a(Cursor cursor) {
        String str;
        if (cursor != null) {
            str = cursor.getString(3);
        } else {
            str = null;
        }
        if (str == null) {
            return null;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("date_ymd", Integer.valueOf(cursor.getInt(0)));
        contentValues.put("date_millis", Long.valueOf(cursor.getLong(1)));
        contentValues.put("request_count", Integer.valueOf(cursor.getInt(2)));
        contentValues.put("field_name", str);
        contentValues.put("file_name_cn", cursor.getString(4));
        contentValues.put("file_name_en", cursor.getString(5));
        contentValues.put("field_name_list", cursor.getString(6));
        return contentValues;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int d(Context context, SQLiteDatabase sQLiteDatabase) {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int e(Context context, SQLiteDatabase sQLiteDatabase, ContentValues[] contentValuesArr) {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final Uri g() {
        Uri parse = Uri.parse("content://com.oplus.gallery.database.provider.config/personal_info_collection");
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
        return 65536;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String k() {
        return "PersonalInfoCollectionMigrate";
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int m(Context context) {
        Object obj;
        kg8.b("PersonalInfoCollectionMigrate", 3, "migrateTo, start");
        int i = 0;
        try {
            Result.Companion companion = Result.Companion;
            long currentTimeMillis = System.currentTimeMillis();
            Unit unit = null;
            Cursor o = o(null, false);
            if (o != null) {
                Cursor cursor = o;
                Cursor cursor2 = cursor;
                kg8.b("PersonalInfoCollectionMigrate", 3, "migrateTo, need migrate count: " + cursor2.getCount() + ", query time: " + (System.currentTimeMillis() - currentTimeMillis));
                ArrayList<ContentValues> arrayList = new ArrayList<>();
                while (cursor2.moveToNext()) {
                    ContentValues a2 = a(cursor2);
                    if (a2 != null) {
                        arrayList.add(a2);
                    }
                }
                i = l(context, null, arrayList);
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
            kg8.l("PersonalInfoCollectionMigrate", 3, "migrateTo, error: ", r12);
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
            aVar.f = "SELECT COUNT(*) FROM personal_info_collection";
            aVar.g = null;
            Object a2 = aVar.a().a();
            Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
            return ((Number) a2).intValue();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                kg8.l("PersonalInfoCollectionMigrate", 3, "needMigrateCount, error", c);
            }
            return 0;
        }
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final Cursor o(SQLiteDatabase sQLiteDatabase, boolean z) {
        String str = "SELECT " + ((Object) m65.P("personal_info_collection", b)) + " FROM personal_info_collection";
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
                kg8.l("PersonalInfoCollectionMigrate", 3, "queryOldTable, fail: ", c);
            }
            return null;
        }
    }
}
