package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Bundle;
import com.oplus.aiunit.vision.ebi;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: LocalMediaDataToOriginalDataMigrate.kt */
/* loaded from: classes9.dex */
public final class kwb extends yr1 {
    public static final String c = m65.q(null) + " and _original_data!=_data";
    public int b = -1;

    /* compiled from: LocalMediaDataToOriginalDataMigrate.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ long $time;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j) {
            super(0);
            this.$time = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return gg8.a(System.currentTimeMillis(), this.$time, new StringBuilder("migrateTo success, cost:"));
        }
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final ContentValues a(Cursor cursor) {
        return null;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final boolean c(Context context) {
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = new String[]{"_id"};
        aVar.g = c;
        aVar.l = "1";
        aVar.m = new ixm(1);
        Object a2 = aVar.b().a();
        Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
        return ((Boolean) a2).booleanValue();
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
        Uri uri = jt8.f6042a;
        Intrinsics.checkNotNullExpressionValue(uri, "getContentUri(...)");
        return uri;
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
        return 16384;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String k() {
        return "g_db.LocalMediaDataToOriginalDataMigrate";
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int m(Context context) {
        Object obj;
        Unit unit;
        Intrinsics.checkNotNullParameter(context, "context");
        kg8.e("g_db.LocalMediaDataToOriginalDataMigrate", "migrateTo, start", null);
        int i = 0;
        try {
            Result.Companion companion = Result.Companion;
            long currentTimeMillis = System.currentTimeMillis();
            if (this.b < 0) {
                n(context);
            }
            ContentResolver contentResolver = context.getContentResolver();
            Bundle bundle = new Bundle();
            bundle.putString("key_sql", "update local_media set _original_data=_data where " + c);
            Unit unit2 = Unit.INSTANCE;
            if (contentResolver.call("com.oplus.gallery.database.provider.gallery", "raw-execute", (String) null, bundle) != null) {
                kg8.i("g_db.LocalMediaDataToOriginalDataMigrate", new a(currentTimeMillis), 2);
                i = this.b;
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.o("g_db.LocalMediaDataToOriginalDataMigrate", "migrateTo fail", null);
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r11 = Result.m102exceptionOrNullimpl(obj);
        if (r11 != null) {
            kg8.o("g_db.LocalMediaDataToOriginalDataMigrate", "migrateTo, error: ", r11);
        }
        return i;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int n(Context context) {
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = new String[]{"count(*)"};
        aVar.g = c;
        aVar.m = new gw4();
        Object a2 = aVar.b().a();
        Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
        int intValue = ((Number) a2).intValue();
        this.b = intValue;
        return intValue;
    }
}
