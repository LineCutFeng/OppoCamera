package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.provider.MediaStore;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.h6n;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FavoritesDataToMediaDataMigrate.kt */
/* loaded from: classes9.dex */
public final class qr7 extends yr1 {
    public static final String c = "(is_favorite = 1 ) AND media_id > 0  AND " + m65.q("local_media") + " AND (invalid IN (0,4))";
    public int b = -1;

    /* compiled from: FavoritesDataToMediaDataMigrate.kt */
    @SourceDebugExtension({"SMAP\nFavoritesDataToMediaDataMigrate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FavoritesDataToMediaDataMigrate.kt\ncom/oplus/gallery/foundation/database/migrate/FavoritesDataToMediaDataMigrate$migrateTo$1$2\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,169:1\n37#2,2:170\n*S KotlinDebug\n*F\n+ 1 FavoritesDataToMediaDataMigrate.kt\ncom/oplus/gallery/foundation/database/migrate/FavoritesDataToMediaDataMigrate$migrateTo$1$2\n*L\n141#1:170,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a extends mz1<String> {
        public a(ArrayList arrayList) {
            super(arrayList, 999);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<java.lang.String>] */
        @Override // com.oplus.aiunit.vision.mz1
        public final List<String> b(List<? extends String> list) {
            Intrinsics.checkNotNullParameter(list, "items");
            StringBuilder D = m65.D("_id", list);
            h6n.a aVar = new h6n.a();
            aVar.f6623a = 3;
            aVar.b = 0;
            aVar.g = D.toString();
            aVar.h = (String[]) list.toArray(new String[0]);
            aVar.f = new pr7(0);
            aVar.a().a();
            return new ArrayList();
        }
    }

    /* compiled from: FavoritesDataToMediaDataMigrate.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ long $time;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j) {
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
        aVar.f = new String[]{GalleryOpenProvider.COLUMN_MEDIA_ID};
        aVar.g = c;
        aVar.l = "1";
        aVar.m = new wr7(2);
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
        Uri parse = Uri.parse(MediaStore.AUTHORITY_URI.toString() + "/file");
        Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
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
        return 131072;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String k() {
        return "g_db.FavoritesDataToMediaDataMigrate";
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int m(Context context) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        kg8.b("g_db.FavoritesDataToMediaDataMigrate", 3, "migrateTo, start");
        int i = 0;
        try {
            Result.Companion companion = Result.Companion;
            long currentTimeMillis = System.currentTimeMillis();
            if (this.b < 0) {
                n(context);
            }
            ArrayList arrayList = new ArrayList();
            Cursor o = o(null, false);
            if (o != null) {
                Cursor cursor = o;
                Cursor cursor2 = cursor;
                while (cursor2.moveToNext()) {
                    String string = cursor2.getString(0);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    arrayList.add(string);
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor, null);
            }
            new a(arrayList).a();
            kg8.c("g_db.FavoritesDataToMediaDataMigrate", 3, new b(currentTimeMillis));
            i = this.b;
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r10 = Result.m102exceptionOrNullimpl(obj);
        if (r10 != null) {
            kg8.l("g_db.FavoritesDataToMediaDataMigrate", 3, "migrateTo, error: ", r10);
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

    @Override // com.oplus.aiunit.vision.yr1
    public final Cursor o(SQLiteDatabase sQLiteDatabase, boolean z) {
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.f = new String[]{GalleryOpenProvider.COLUMN_MEDIA_ID};
            aVar.g = c;
            aVar.m = new e93();
            return (Cursor) aVar.b().a();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c2 = vp1.c(th);
            if (c2 == null) {
                return null;
            }
            kg8.l("g_db.FavoritesDataToMediaDataMigrate", 3, "queryOldTable, fail: ", c2);
            return null;
        }
    }
}
