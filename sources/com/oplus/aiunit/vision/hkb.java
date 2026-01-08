package com.oplus.aiunit.vision;

import android.content.ContentProviderOperation;
import android.content.ContentProviderResult;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: LatLngMigrate.java */
/* loaded from: classes9.dex */
public final class hkb extends yr1 {
    public static final String[] b = {"_data", "latitude", "longitude"};
    public static final int c = 1;
    public static final int d = 1 + 1;

    /* compiled from: LatLngMigrate.java */
    /* loaded from: classes9.dex */
    public class a extends mz1<String> {
        public final /* synthetic */ SQLiteDatabase d;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ArrayList arrayList, SQLiteDatabase sQLiteDatabase) {
            super(arrayList, 999);
            this.d = sQLiteDatabase;
        }

        @Override // com.oplus.aiunit.vision.mz1
        public final List<String> b(List<? extends String> list) {
            StringBuilder D = m65.D(hkb.b[0], list);
            String[] strArr = new String[list.size()];
            list.toArray(strArr);
            hkb.this.f12678a += this.d.delete("local_media", D.toString(), strArr);
            return new ArrayList();
        }
    }

    /* compiled from: LatLngMigrate.java */
    /* loaded from: classes9.dex */
    public class b extends mz1<String> {
        public final /* synthetic */ SQLiteDatabase d;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ArrayList arrayList, SQLiteDatabase sQLiteDatabase) {
            super(arrayList, 999);
            this.d = sQLiteDatabase;
        }

        @Override // com.oplus.aiunit.vision.mz1
        public final List<String> b(List<? extends String> list) {
            StringBuilder D = m65.D(hkb.b[0], list);
            String[] strArr = new String[list.size()];
            list.toArray(strArr);
            hkb.this.f12678a += this.d.delete("local_media", D.toString(), strArr);
            return new ArrayList();
        }
    }

    static {
        Pattern pattern = m65.f7057a;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final ContentValues a(Cursor cursor) {
        ContentValues contentValues = new ContentValues();
        String[] strArr = b;
        contentValues.put(strArr[0], cursor.getString(0));
        int i = c;
        contentValues.put(strArr[i], Double.valueOf(cursor.getDouble(i)));
        int i2 = d;
        contentValues.put(strArr[i2], Double.valueOf(cursor.getDouble(i2)));
        return contentValues;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int d(Context context, SQLiteDatabase sQLiteDatabase) {
        Cursor query;
        this.f12678a = 0;
        String[] strArr = {b[0]};
        try {
            query = context.getContentResolver().query(jt8.f6042a, strArr, "gps_key != 0 AND " + m65.q("local_media"), null, null);
        } catch (Exception e) {
            mq1.b("compareAndDeleteSameMedias, error: ", e, "g_db.LatLongMigrate", null);
        }
        if (query == null || query.getCount() <= 0) {
            if (query != null) {
                query.close();
            }
            return this.f12678a;
        }
        ArrayList arrayList = new ArrayList();
        while (query.moveToNext()) {
            arrayList.add(query.getString(0));
        }
        new a(arrayList, sQLiteDatabase).a();
        int i = this.f12678a;
        query.close();
        return i;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int e(Context context, SQLiteDatabase sQLiteDatabase, ContentValues[] contentValuesArr) {
        this.f12678a = 0;
        if (contentValuesArr.length > 0) {
            ArrayList arrayList = new ArrayList();
            for (ContentValues contentValues : contentValuesArr) {
                arrayList.add(contentValues.getAsString(b[0]));
            }
            new b(arrayList, sQLiteDatabase).a();
        }
        return this.f12678a;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final Uri g() {
        return jt8.f6042a;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String h() {
        return "albums.db";
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String i(boolean z) {
        if (z) {
            return "select count(*) from local_media where latitude is not null and longitude is not null";
        }
        return "select _data,latitude,longitude from local_media where latitude is not null and longitude is not null";
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int j() {
        return 32;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String k() {
        return "g_db.LatLongMigrate";
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:55:0x0118 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Throwable, android.database.ContentObserver] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.yr1
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int l(android.content.Context r19, android.database.sqlite.SQLiteDatabase r20, java.util.ArrayList<android.content.ContentValues> r21) {
        /*
        // Method dump skipped, instructions count: 301
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hkb.l(android.content.Context, android.database.sqlite.SQLiteDatabase, java.util.ArrayList):int");
    }

    public final int p(Context context, SQLiteDatabase sQLiteDatabase, ArrayList<ContentValues> arrayList, ArrayList<ContentProviderOperation> arrayList2) {
        ContentProviderResult[] applyBatch = context.getContentResolver().applyBatch("com.oplus.gallery.database.provider.gallery", arrayList2);
        arrayList2.clear();
        if (applyBatch.length > 0) {
            int e = e(context, sQLiteDatabase, m65.N(f(context), arrayList));
            StringBuilder sb = new StringBuilder("updateTo, updateCount: ");
            u61.b(sb, applyBatch.length, ", deleteCount: ", e, ", batchCount: ");
            sb.append(f(context));
            kg8.e("g_db.LatLongMigrate", sb.toString(), null);
            r0d.c(32, context);
            arrayList.clear();
        }
        return applyBatch.length;
    }
}
