package com.oplus.aiunit.vision;

import android.content.ContentProviderOperation;
import android.content.ContentProviderResult;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: FavoritesMigrate.java */
/* loaded from: classes9.dex */
public final class rr7 extends yr1 {
    public static final String[] b = {"_data", "is_recycled"};
    public static final int c = 1;

    /* compiled from: FavoritesMigrate.java */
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
            StringBuilder D = m65.D(rr7.b[0], list);
            String[] strArr = new String[list.size()];
            list.toArray(strArr);
            rr7.this.f12678a += this.d.delete("favorites", D.toString(), strArr);
            return new ArrayList();
        }
    }

    /* compiled from: FavoritesMigrate.java */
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
            StringBuilder D = m65.D(rr7.b[0], list);
            String[] strArr = new String[list.size()];
            list.toArray(strArr);
            rr7.this.f12678a += this.d.delete("favorites", D.toString(), strArr);
            return new ArrayList();
        }
    }

    /* compiled from: FavoritesMigrate.java */
    /* loaded from: classes9.dex */
    public class c extends mz1<String> {
        public final /* synthetic */ SQLiteDatabase d;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(ArrayList arrayList, SQLiteDatabase sQLiteDatabase) {
            super(arrayList, 999);
            this.d = sQLiteDatabase;
        }

        @Override // com.oplus.aiunit.vision.mz1
        public final List<String> b(List<? extends String> list) {
            StringBuilder D = m65.D(rr7.b[0], list);
            String[] strArr = new String[list.size()];
            list.toArray(strArr);
            rr7.this.f12678a += this.d.delete("favorites", D.toString(), strArr);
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
        contentValues.put(strArr[i], cursor.getString(i));
        return contentValues;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int d(Context context, SQLiteDatabase sQLiteDatabase) {
        this.f12678a = 0;
        String[] strArr = {b[0]};
        String str = "is_favorite = 1 AND " + m65.w("local_media");
        try {
            Cursor query = context.getContentResolver().query(jt8.f6042a, strArr, "is_favorite = 1", null, null);
            Cursor query2 = context.getContentResolver().query(q0d.a(), strArr, str, null, null);
            if (query != null) {
                try {
                    if (query.getCount() > 0) {
                        ArrayList arrayList = new ArrayList();
                        while (query.moveToNext()) {
                            arrayList.add(query.getString(0));
                        }
                        new a(arrayList, sQLiteDatabase).a();
                    }
                } catch (Throwable th) {
                    if (query2 != null) {
                        try {
                            query2.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
            if (query2 != null && query2.getCount() > 0) {
                ArrayList arrayList2 = new ArrayList();
                while (query2.moveToNext()) {
                    arrayList2.add(query2.getString(0));
                }
                new b(arrayList2, sQLiteDatabase).a();
            }
            if (query2 != null) {
                query2.close();
            }
            if (query != null) {
                query.close();
            }
        } catch (Exception e) {
            mq1.b("compareAndDeleteSameMedias, error: ", e, "g_db.FavoritesMigrate", null);
        }
        return this.f12678a;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int e(Context context, SQLiteDatabase sQLiteDatabase, ContentValues[] contentValuesArr) {
        this.f12678a = 0;
        if (contentValuesArr.length > 0) {
            ArrayList arrayList = new ArrayList();
            for (ContentValues contentValues : contentValuesArr) {
                arrayList.add(contentValues.getAsString(b[0]));
            }
            new c(arrayList, sQLiteDatabase).a();
        }
        return this.f12678a;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int f(Context context) {
        int b2 = r0d.b(2, context);
        if (b2 > 0) {
            return 100 / (b2 + 1);
        }
        return 100;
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
            return "select count(*) from favorites";
        }
        return "select _data,is_recycled from favorites";
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int j() {
        return 2;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String k() {
        return "g_db.FavoritesMigrate";
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int l(Context context, SQLiteDatabase sQLiteDatabase, ArrayList<ContentValues> arrayList) {
        int i = 0;
        if (arrayList.isEmpty()) {
            kg8.K("g_db.FavoritesMigrate", "insertOrUpdate, database is null or toValues is empty.", null);
            return 0;
        }
        ArrayList<ContentValues> arrayList2 = new ArrayList<>();
        ArrayList<ContentValues> arrayList3 = new ArrayList<>();
        Iterator<ContentValues> it = arrayList.iterator();
        while (it.hasNext()) {
            ContentValues next = it.next();
            if (next.getAsInteger(b[c]).intValue() == 1) {
                arrayList3.add(next);
            } else {
                arrayList2.add(next);
            }
        }
        if (!arrayList3.isEmpty()) {
            i = 0 + p(context, sQLiteDatabase, arrayList3, q0d.a());
        }
        if (!arrayList2.isEmpty()) {
            i += p(context, sQLiteDatabase, arrayList2, jt8.f6042a);
        }
        sum.a("insertOrUpdate, migrateCnt: ", i, "g_db.FavoritesMigrate", null);
        return i;
    }

    public final int p(Context context, SQLiteDatabase sQLiteDatabase, ArrayList<ContentValues> arrayList, Uri uri) {
        if (arrayList.isEmpty()) {
            kg8.K("g_db.FavoritesMigrate", "buildOperations, database is null or toValues is empty.", null);
            return 0;
        }
        ArrayList<ContentValues> arrayList2 = new ArrayList<>();
        ArrayList<ContentProviderOperation> arrayList3 = new ArrayList<>();
        int i = 0;
        while (!arrayList.isEmpty()) {
            try {
                ContentValues remove = arrayList.remove(0);
                String[] strArr = b;
                String asString = remove.getAsString(strArr[0]);
                arrayList2.add(remove);
                ContentValues contentValues = new ContentValues();
                ContentProviderOperation.Builder newUpdate = ContentProviderOperation.newUpdate(uri);
                newUpdate.withSelection(strArr[0] + " = ? ", new String[]{asString});
                contentValues.put("is_favorite", (Integer) 1);
                newUpdate.withValues(contentValues);
                arrayList3.add(newUpdate.build());
                if (arrayList3.size() == f(context) || (!arrayList3.isEmpty() && arrayList.isEmpty())) {
                    i += q(context, sQLiteDatabase, arrayList2, arrayList3);
                }
            } catch (Exception e) {
                int e2 = r0d.e(2, context);
                StringBuilder a2 = be8.a("buildOperations, failedCount: ", e2, ", delete.size: ");
                a2.append(arrayList2.size());
                a2.append(", batchCount: ");
                a2.append(f(context));
                kg8.o("g_db.FavoritesMigrate", a2.toString(), null);
                if (e2 >= 3 && !arrayList2.isEmpty()) {
                    e(context, sQLiteDatabase, m65.N(f(context), arrayList2));
                    r0d.c(2, context);
                }
                arrayList3.clear();
                arrayList2.clear();
                kg8.o("g_db.FavoritesMigrate", "buildOperations, error: " + e, null);
            }
        }
        sum.a("buildOperations, migrateCnt: ", i, "g_db.FavoritesMigrate", null);
        if (i > 0) {
            context.getContentResolver().notifyChange(uri, null);
        }
        return i;
    }

    public final int q(Context context, SQLiteDatabase sQLiteDatabase, ArrayList<ContentValues> arrayList, ArrayList<ContentProviderOperation> arrayList2) {
        ContentProviderResult[] applyBatch = context.getContentResolver().applyBatch("com.oplus.gallery.database.provider.gallery", arrayList2);
        arrayList2.clear();
        if (applyBatch.length > 0) {
            int e = e(context, sQLiteDatabase, m65.N(f(context), arrayList));
            StringBuilder sb = new StringBuilder("updateTo, updateCount: ");
            u61.b(sb, applyBatch.length, ", deleteCount: ", e, ", batchCount: ");
            sb.append(f(context));
            kg8.e("g_db.FavoritesMigrate", sb.toString(), null);
            r0d.c(2, context);
            arrayList.clear();
        }
        return applyBatch.length;
    }
}
