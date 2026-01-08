package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gfi;
import com.oplus.aiunit.vision.ld5;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RecycleMediaToGalleryMediaMigrate.kt */
/* loaded from: classes9.dex */
public final class dli extends yr1 {
    public static final String[] b = {GalleryOpenProvider.COLUMN_MEDIA_ID, "_data", "_recycle_data", "date_recycled", GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, GalleryOpenProvider.COLUMN_ITEM_MODIFIED, "datetaken", "mime_type", "title", GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, "orientation", "latitude", "longitude", "bucket_id", GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, "duration", "resolution", "media_type", "width", "height", "is_pending", "relative_path", GalleryOpenProvider.COLUMN_VOLUME_NAME, "invalid", "cshot_id", "tagflags", "sync_status", "is_favorite", "gps_key", "is_recycle_data_updated", "bit_format", "scan_error", "card_case_type", "quality_score", "quality_version", "crop_rect", "crop_rect_version", "ext_tag_flags", "scan_state", "codec_type", "is_trashed", GalleryOpenProvider.COLUMN_DATE_ADD};

    /* compiled from: RecycleMediaToGalleryMediaMigrate.kt */
    @SourceDebugExtension({"SMAP\nRecycleMediaToGalleryMediaMigrate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecycleMediaToGalleryMediaMigrate.kt\ncom/oplus/gallery/foundation/database/migrate/RecycleMediaToGalleryMediaMigrate$deleteOldMedias$1\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,327:1\n37#2,2:328\n*S KotlinDebug\n*F\n+ 1 RecycleMediaToGalleryMediaMigrate.kt\ncom/oplus/gallery/foundation/database/migrate/RecycleMediaToGalleryMediaMigrate$deleteOldMedias$1\n*L\n183#1:328,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a extends mz1<String> {
        public final /* synthetic */ Ref.IntRef d;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ArrayList arrayList, Ref.IntRef intRef) {
            super(arrayList, 999);
            this.d = intRef;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<java.lang.String>] */
        @Override // com.oplus.aiunit.vision.mz1
        public final List<String> b(List<? extends String> list) {
            Object obj;
            Intrinsics.checkNotNullParameter(list, "items");
            StringBuilder D = m65.D(dli.b[1], list);
            Ref.IntRef intRef = this.d;
            try {
                Result.Companion companion = Result.Companion;
                int i = intRef.element;
                ld5.a aVar = new ld5.a();
                aVar.f6623a = 0;
                aVar.b = 1;
                aVar.e.put("no-notify", "1");
                aVar.f = D.toString() + " AND is_trashed = 1";
                aVar.g = (String[]) list.toArray(new String[0]);
                Integer a2 = aVar.a().a();
                Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
                intRef.element = i + a2.intValue();
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r7 = Result.m102exceptionOrNullimpl(obj);
            if (r7 != null) {
                kg8.K("g_db.RecycleMediaToGalleryMediaMigrate", "deleteOldMedias, fail: ", r7);
            }
            return new ArrayList();
        }
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final ContentValues a(Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        ContentValues contentValues = new ContentValues();
        contentValues.put(GalleryOpenProvider.COLUMN_MEDIA_ID, Integer.valueOf(cursor.getInt(0)));
        contentValues.put("_original_data", cursor.getString(1));
        contentValues.put("_data", cursor.getString(2));
        contentValues.put("date_recycled", Long.valueOf(cursor.getLong(3)));
        contentValues.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, Long.valueOf(cursor.getLong(4)));
        contentValues.put(GalleryOpenProvider.COLUMN_ITEM_MODIFIED, Long.valueOf(cursor.getLong(5)));
        contentValues.put("datetaken", Long.valueOf(cursor.getLong(6)));
        contentValues.put("mime_type", cursor.getString(7));
        contentValues.put("title", cursor.getString(8));
        contentValues.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, cursor.getString(9));
        contentValues.put("orientation", Integer.valueOf(cursor.getInt(10)));
        contentValues.put("latitude", Double.valueOf(cursor.getDouble(11)));
        contentValues.put("longitude", Double.valueOf(cursor.getDouble(12)));
        contentValues.put("bucket_id", Integer.valueOf(cursor.getInt(13)));
        contentValues.put(GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, cursor.getString(14));
        contentValues.put("duration", Integer.valueOf(cursor.getInt(15)));
        contentValues.put("resolution", cursor.getString(16));
        contentValues.put("media_type", Integer.valueOf(cursor.getInt(17)));
        contentValues.put("width", Integer.valueOf(cursor.getInt(18)));
        contentValues.put("height", Integer.valueOf(cursor.getInt(19)));
        contentValues.put("is_pending", Integer.valueOf(cursor.getInt(20)));
        contentValues.put("relative_path", cursor.getString(21));
        contentValues.put(GalleryOpenProvider.COLUMN_VOLUME_NAME, cursor.getString(22));
        contentValues.put("invalid", Integer.valueOf(cursor.getInt(23)));
        contentValues.put("cshot_id", Long.valueOf(cursor.getLong(24)));
        contentValues.put("tagflags", Long.valueOf(cursor.getLong(25)));
        contentValues.put("sync_status", Integer.valueOf(cursor.getInt(26)));
        contentValues.put("is_favorite", Integer.valueOf(cursor.getInt(27)));
        contentValues.put("gps_key", Long.valueOf(cursor.getLong(28)));
        contentValues.put("is_recycle_data_updated", Integer.valueOf(cursor.getInt(29)));
        contentValues.put("bit_format", Integer.valueOf(cursor.getInt(30)));
        contentValues.put("scan_error", Integer.valueOf(cursor.getInt(31)));
        contentValues.put("card_case_type", Long.valueOf(cursor.getLong(32)));
        contentValues.put("quality_score", Float.valueOf(cursor.getFloat(33)));
        contentValues.put("quality_version", Integer.valueOf(cursor.getInt(34)));
        contentValues.put("crop_rect", cursor.getString(35));
        contentValues.put("crop_rect_version", Integer.valueOf(cursor.getInt(36)));
        contentValues.put("ext_tag_flags", Long.valueOf(cursor.getLong(37)));
        contentValues.put("scan_state", Integer.valueOf(cursor.getInt(38)));
        contentValues.put("codec_type", Integer.valueOf(cursor.getInt(39)));
        contentValues.put("is_trashed", (Integer) 1);
        contentValues.put(GalleryOpenProvider.COLUMN_DATE_ADD, Integer.valueOf(cursor.getInt(41)));
        return contentValues;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int d(Context context, SQLiteDatabase sQLiteDatabase) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sQLiteDatabase, "database");
        return 0;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int e(Context context, SQLiteDatabase sQLiteDatabase, ContentValues[] contentValuesArr) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contentValuesArr, "toArrays");
        Ref.IntRef intRef = new Ref.IntRef();
        if (contentValuesArr.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            ArrayList arrayList = new ArrayList();
            for (ContentValues contentValues : contentValuesArr) {
                String asString = contentValues.getAsString(b[1]);
                Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
                arrayList.add(asString);
            }
            new a(arrayList, intRef).a();
            if (!arrayList.isEmpty()) {
                u7n.b(null, 1, 0);
            }
        }
        return intRef.element;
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
        return 8192;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String k() {
        return "g_db.RecycleMediaToGalleryMediaMigrate";
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int m(Context context) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Unit unit = null;
        kg8.e("g_db.RecycleMediaToGalleryMediaMigrate", "migrateTo, start", null);
        int i = 0;
        try {
            Result.Companion companion = Result.Companion;
            long currentTimeMillis = System.currentTimeMillis();
            Cursor o = o(null, false);
            if (o != null) {
                Cursor cursor = o;
                Cursor cursor2 = cursor;
                kg8.e("g_db.RecycleMediaToGalleryMediaMigrate", "migrateTo, need migrate count: " + cursor2.getCount() + ", query time: " + (System.currentTimeMillis() - currentTimeMillis), null);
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
        Throwable r11 = Result.m102exceptionOrNullimpl(obj);
        if (r11 != null) {
            kg8.K("g_db.RecycleMediaToGalleryMediaMigrate", "migrateTo, error: ", r11);
        }
        return i;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int n(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 1;
            aVar.f = new String[]{"count(*)"};
            aVar.m = new gw4();
            Object a2 = aVar.b().a();
            Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
            return ((Number) a2).intValue();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                kg8.e("g_db.RecycleMediaToGalleryMediaMigrate", "needMigrateCount, error", c);
            }
            return 0;
        }
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final Cursor o(SQLiteDatabase sQLiteDatabase, boolean z) {
        String str = "SELECT " + ((Object) m65.P("recycle_media", b)) + " FROM recycle_media LEFT JOIN local_media on recycle_media._recycle_data = local_media._data where local_media._data is null";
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
                kg8.K("g_db.RecycleMediaToGalleryMediaMigrate", "getOldDataAndBuildNewData, fail: ", c);
            }
            return null;
        }
    }
}
