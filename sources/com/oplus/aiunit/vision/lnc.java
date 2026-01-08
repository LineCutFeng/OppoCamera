package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.provider.MediaStore;
import com.oplus.aiunit.vision.kh5;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: MediaStoreDbCapturer.kt */
/* loaded from: classes10.dex */
public final class lnc implements kh5.a {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f6841a = {"_id", "_data", "media_type", "width", "height", GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, "datetaken", GalleryOpenProvider.COLUMN_ITEM_MODIFIED, GalleryOpenProvider.COLUMN_DATE_ADD, "date_expires", "mime_type", GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, "orientation", "bucket_id", GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, "duration", "resolution", "owner_package_name", "is_trashed", "relative_path", GalleryOpenProvider.COLUMN_VOLUME_NAME, "is_pending"};

    /* compiled from: MediaStoreDbCapturer.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.ObjectRef<StringBuilder> $sbLog;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Ref.ObjectRef<StringBuilder> objectRef) {
            super(0);
            this.$sbLog = objectRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "insertToMediaStoreDb " + ((Object) this.$sbLog.element);
        }
    }

    /* compiled from: MediaStoreDbCapturer.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.ObjectRef<StringBuilder> $sbLog;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ref.ObjectRef<StringBuilder> objectRef) {
            super(0);
            this.$sbLog = objectRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "insertToMediaStoreDb end " + ((Object) this.$sbLog.element);
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r2v59, types: [T, java.lang.StringBuilder] */
    public static void b(SQLiteDatabase sQLiteDatabase, Cursor cursor) {
        boolean z;
        sQLiteDatabase.beginTransaction();
        ContentValues contentValues = new ContentValues();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new StringBuilder();
        while (true) {
            z = true;
            if (!cursor.moveToNext()) {
                break;
            }
            contentValues.put("_id", Integer.valueOf(cursor.getInt(0)));
            contentValues.put("_data", cursor.getString(1));
            contentValues.put("media_type", Integer.valueOf(cursor.getInt(2)));
            contentValues.put("width", Integer.valueOf(cursor.getInt(3)));
            contentValues.put("height", Integer.valueOf(cursor.getInt(4)));
            contentValues.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, Integer.valueOf(cursor.getInt(5)));
            contentValues.put("datetaken", Long.valueOf(cursor.getLong(6)));
            contentValues.put(GalleryOpenProvider.COLUMN_ITEM_MODIFIED, Long.valueOf(cursor.getLong(7)));
            contentValues.put(GalleryOpenProvider.COLUMN_DATE_ADD, Long.valueOf(cursor.getLong(8)));
            contentValues.put("date_expires", Long.valueOf(cursor.getLong(9)));
            contentValues.put("mime_type", cursor.getString(10));
            contentValues.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, cursor.getString(11));
            contentValues.put("orientation", Integer.valueOf(cursor.getInt(12)));
            contentValues.put("bucket_id", Integer.valueOf(cursor.getInt(13)));
            contentValues.put(GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, cursor.getString(14));
            contentValues.put("duration", Integer.valueOf(cursor.getInt(15)));
            contentValues.put("resolution", cursor.getString(16));
            contentValues.put("owner_package_name", cursor.getString(17));
            contentValues.put("is_trashed", Integer.valueOf(cursor.getInt(18)));
            contentValues.put("relative_path", cursor.getString(19));
            contentValues.put(GalleryOpenProvider.COLUMN_VOLUME_NAME, cursor.getString(20));
            contentValues.put("is_pending", cursor.getString(21));
            StringBuilder sb = (StringBuilder) objectRef.element;
            sb.append("(");
            sb.append(contentValues.toString());
            sb.append(") ");
            if (((StringBuilder) objectRef.element).length() > 800) {
                kg8.i("MediaStoreDbCapturer", new a(objectRef), 2);
                objectRef.element = new StringBuilder();
            }
            sQLiteDatabase.insert("files", null, contentValues);
            contentValues.clear();
        }
        if (((CharSequence) objectRef.element).length() <= 0) {
            z = false;
        }
        if (z) {
            kg8.i("MediaStoreDbCapturer", new b(objectRef), 2);
        }
        sQLiteDatabase.setTransactionSuccessful();
        sQLiteDatabase.endTransaction();
    }

    public static Cursor c(String[] strArr) {
        Bundle a2 = yn.a("android:query-arg-sql-selection", "media_type  = ?    OR  media_type  = ? ");
        a2.putStringArray("android:query-arg-sql-selection-args", strArr);
        a2.putInt("android:query-arg-match-pending", 1);
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        return context.getContentResolver().query(MediaStore.Files.getContentUri("external"), f6841a, a2, null);
    }

    @Override // com.oplus.aiunit.vision.kh5.a
    public final tt7 a(String str) {
        StringBuilder sb;
        Intrinsics.checkNotNullParameter(str, "parentDir");
        long currentTimeMillis = System.currentTimeMillis();
        tt7 tt7 = new tt7(eq.a(str, "/mediaStore.db"));
        try {
            tt7.d();
            tt7.b();
            SQLiteDatabase openOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(tt7.b, (SQLiteDatabase.CursorFactory) null);
            Intrinsics.checkNotNullExpressionValue(openOrCreateDatabase, "openOrCreateDatabase(...)");
            openOrCreateDatabase.execSQL("CREATE TABLE files (_id INTEGER,_data TEXT UNIQUE COLLATE NOCASE,_size INTEGER,date_added INTEGER,date_modified INTEGER,mime_type TEXT,title TEXT,_display_name TEXT,orientation INTEGER,datetaken INTEGER,bucket_id TEXT,bucket_display_name TEXT,duration INTEGER,resolution TEXT,media_type INTEGER,width INTEGER,height INTEGER,owner_package_name TEXT DEFAULT NULL,date_expires INTEGER DEFAULT NULL,is_trashed INTEGER DEFAULT 0,relative_path TEXT DEFAULT NULL,volume_name TEXT DEFAULT NULL,is_pending INTEGER DEFAULT 0)");
            int i = 0;
            try {
                Cursor c = c(new String[]{"1", "3"});
                if (c != null) {
                    i = c.getCount();
                    if (i == 0) {
                        openOrCreateDatabase.close();
                        StringBuilder sb2 = new StringBuilder("createMediaStoreDbFile count:");
                        sb2.append(i);
                        sb2.append(" consume:");
                        kg8 kg8 = kg8.f6299a;
                        xn.c(currentTimeMillis, sb2, "MediaStoreDbCapturer", null);
                        return tt7;
                    }
                    b(openOrCreateDatabase, c);
                }
                openOrCreateDatabase.close();
                sb = new StringBuilder("createMediaStoreDbFile count:");
                sb.append(i);
                sb.append(" consume:");
                kg8 kg82 = kg8.f6299a;
            } catch (Throwable th) {
                try {
                    kg8.o("MediaStoreDbCapturer", "createMediaStoreDbFile error:", th);
                    openOrCreateDatabase.close();
                    sb = new StringBuilder("createMediaStoreDbFile count:");
                    sb.append(0);
                    sb.append(" consume:");
                } catch (Throwable th2) {
                    openOrCreateDatabase.close();
                    StringBuilder sb3 = new StringBuilder("createMediaStoreDbFile count:");
                    sb3.append(0);
                    sb3.append(" consume:");
                    kg8 kg83 = kg8.f6299a;
                    xn.c(currentTimeMillis, sb3, "MediaStoreDbCapturer", null);
                    throw th2;
                }
            }
            xn.c(currentTimeMillis, sb, "MediaStoreDbCapturer", null);
            return tt7;
        } catch (Exception e) {
            kg8.o("MediaStoreDbCapturer", "createMediaStoreDbFile create file error:", e);
            return null;
        }
    }
}
