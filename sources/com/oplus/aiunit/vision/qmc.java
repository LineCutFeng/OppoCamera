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

/* compiled from: MediaScoreMigrate.java */
/* loaded from: classes9.dex */
public final class qmc extends yr1 {
    public static final String[] b = {"_data", "media_score", "is_recycled"};
    public static final int c = 1;
    public static final int d = 1 + 1;

    /* compiled from: MediaScoreMigrate.java */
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
            StringBuilder D = m65.D(qmc.b[0], list);
            String[] strArr = new String[list.size()];
            list.toArray(strArr);
            qmc.this.f12678a += this.d.delete("mediameta", D.toString(), strArr);
            return new ArrayList();
        }
    }

    /* compiled from: MediaScoreMigrate.java */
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
            StringBuilder D = m65.D(qmc.b[0], list);
            String[] strArr = new String[list.size()];
            list.toArray(strArr);
            qmc.this.f12678a += this.d.delete("mediameta", D.toString(), strArr);
            return new ArrayList();
        }
    }

    /* compiled from: MediaScoreMigrate.java */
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
            StringBuilder D = m65.D(qmc.b[0], list);
            String[] strArr = new String[list.size()];
            list.toArray(strArr);
            qmc.this.f12678a += this.d.delete("mediameta", D.toString(), strArr);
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
        contentValues.put(strArr[i], Float.valueOf(cursor.getFloat(i)));
        int i2 = d;
        contentValues.put(strArr[i2], Integer.valueOf(cursor.getInt(i2)));
        return contentValues;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int d(Context context, SQLiteDatabase sQLiteDatabase) {
        this.f12678a = 0;
        String[] strArr = b;
        String[] strArr2 = {strArr[0]};
        StringBuilder sb = new StringBuilder();
        int i = c;
        sb.append(strArr[i]);
        sb.append(" > 0 AND ");
        sb.append(m65.q("local_media"));
        String str = strArr[i] + " > 0 AND " + m65.w("local_media");
        try {
            Cursor query = context.getContentResolver().query(jt8.f6042a, strArr2, sb.toString(), null, null);
            Cursor query2 = context.getContentResolver().query(q0d.a(), strArr2, str, null, null);
            if (query != null && query.getCount() > 0) {
                ArrayList arrayList = new ArrayList();
                while (query.moveToNext()) {
                    arrayList.add(query.getString(0));
                }
                new a(arrayList, sQLiteDatabase).a();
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
            mq1.b("compareAndDeleteSameMedias, error: ", e, "g_db.MediaScoreMigrate", null);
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
    public final Uri g() {
        return jt8.f6042a;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String h() {
        return "memories.db";
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String i(boolean z) {
        if (z) {
            return "select count(*) from mediameta where score > 0";
        }
        return "select _data,score,is_recycled from mediameta where score > 0";
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int j() {
        return 128;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String k() {
        return "g_db.MediaScoreMigrate";
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int l(Context context, SQLiteDatabase sQLiteDatabase, ArrayList<ContentValues> arrayList) {
        int i = 0;
        if (arrayList.isEmpty()) {
            kg8.K("g_db.MediaScoreMigrate", "insertOrUpdate, database is null or toValues is empty.", null);
            return 0;
        }
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList<ContentValues> arrayList2 = new ArrayList<>();
        ArrayList<ContentValues> arrayList3 = new ArrayList<>();
        Iterator<ContentValues> it = arrayList.iterator();
        while (it.hasNext()) {
            ContentValues next = it.next();
            if (next.getAsInteger(b[d]).intValue() == 1) {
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
        xn.c(currentTimeMillis, be8.a("insertOrUpdate, migrateCnt: ", i, ", migrate time: "), "g_db.MediaScoreMigrate", null);
        return i;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:34:0x0021 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:36:0x0021 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Throwable, android.database.ContentObserver] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int p(android.content.Context r17, android.database.sqlite.SQLiteDatabase r18, java.util.ArrayList<android.content.ContentValues> r19, android.net.Uri r20) {
        /*
            r16 = this;
            r1 = r16
            r2 = r17
            r3 = r18
            boolean r0 = r19.isEmpty()
            r4 = 0
            java.lang.String r5 = "g_db.MediaScoreMigrate"
            r6 = 0
            if (r0 == 0) goto L_0x0016
            java.lang.String r0 = "buildOperations, database is null or toValues is empty."
            com.oplus.aiunit.vision.kg8.K(r5, r0, r4)
            return r6
        L_0x0016:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r9 = r6
        L_0x0021:
            boolean r0 = r19.isEmpty()
            if (r0 != 0) goto L_0x00ec
            r10 = r19
            java.lang.Object r0 = r10.remove(r6)     // Catch: Exception -> 0x0091
            android.content.ContentValues r0 = (android.content.ContentValues) r0     // Catch: Exception -> 0x0091
            java.lang.String[] r4 = com.oplus.aiunit.vision.qmc.b     // Catch: Exception -> 0x0091
            r11 = r4[r6]     // Catch: Exception -> 0x0091
            java.lang.String r11 = r0.getAsString(r11)     // Catch: Exception -> 0x0091
            int r12 = com.oplus.aiunit.vision.qmc.c     // Catch: Exception -> 0x0091
            r13 = r4[r12]     // Catch: Exception -> 0x0091
            java.lang.Float r13 = r0.getAsFloat(r13)     // Catch: Exception -> 0x0091
            r7.add(r0)     // Catch: Exception -> 0x0091
            android.content.ContentValues r0 = new android.content.ContentValues     // Catch: Exception -> 0x0091
            r0.<init>()     // Catch: Exception -> 0x0091
            android.content.ContentProviderOperation$Builder r14 = android.content.ContentProviderOperation.newUpdate(r20)     // Catch: Exception -> 0x0091
            java.lang.StringBuilder r15 = new java.lang.StringBuilder     // Catch: Exception -> 0x0091
            r15.<init>()     // Catch: Exception -> 0x0091
            r10 = r4[r6]     // Catch: Exception -> 0x0091
            r15.append(r10)     // Catch: Exception -> 0x0091
            java.lang.String r10 = " = ? "
            r15.append(r10)     // Catch: Exception -> 0x0091
            java.lang.String r10 = r15.toString()     // Catch: Exception -> 0x0091
            java.lang.String[] r11 = new java.lang.String[]{r11}     // Catch: Exception -> 0x0091
            r14.withSelection(r10, r11)     // Catch: Exception -> 0x0091
            r4 = r4[r12]     // Catch: Exception -> 0x0091
            r0.put(r4, r13)     // Catch: Exception -> 0x0091
            r14.withValues(r0)     // Catch: Exception -> 0x0091
            android.content.ContentProviderOperation r0 = r14.build()     // Catch: Exception -> 0x0091
            r8.add(r0)     // Catch: Exception -> 0x0091
            int r0 = r8.size()     // Catch: Exception -> 0x0091
            int r4 = r16.f(r17)     // Catch: Exception -> 0x0091
            if (r0 == r4) goto L_0x008a
            boolean r0 = r8.isEmpty()     // Catch: Exception -> 0x0091
            if (r0 != 0) goto L_0x008f
            boolean r0 = r19.isEmpty()     // Catch: Exception -> 0x0091
            if (r0 == 0) goto L_0x008f
        L_0x008a:
            int r0 = r1.q(r2, r3, r7, r8)     // Catch: Exception -> 0x0091
            int r9 = r9 + r0
        L_0x008f:
            r4 = 0
            goto L_0x0021
        L_0x0091:
            r0 = move-exception
            r4 = 128(0x80, float:1.8E-43)
            int r10 = com.oplus.aiunit.vision.r0d.e(r4, r2)
            java.lang.String r11 = "buildOperations, failedCount: "
            java.lang.String r12 = ", delete.size: "
            java.lang.StringBuilder r11 = com.oplus.aiunit.vision.be8.a(r11, r10, r12)
            int r12 = r7.size()
            r11.append(r12)
            java.lang.String r12 = ", batchCount: "
            r11.append(r12)
            int r12 = r16.f(r17)
            r11.append(r12)
            java.lang.String r11 = r11.toString()
            r12 = 0
            com.oplus.aiunit.vision.kg8.o(r5, r11, r12)
            r11 = 3
            if (r10 < r11) goto L_0x00d2
            boolean r10 = r7.isEmpty()
            if (r10 != 0) goto L_0x00d2
            int r10 = r16.f(r17)
            android.content.ContentValues[] r10 = com.oplus.aiunit.vision.m65.N(r10, r7)
            r1.e(r2, r3, r10)
            com.oplus.aiunit.vision.r0d.c(r4, r2)
        L_0x00d2:
            r8.clear()
            r7.clear()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r10 = "buildOperations, error: "
            r4.<init>(r10)
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            r4 = 0
            com.oplus.aiunit.vision.kg8.o(r5, r0, r4)
            goto L_0x0021
        L_0x00ec:
            java.lang.String r0 = "buildOperations, migrateCnt: "
            com.oplus.aiunit.vision.sum.a(r0, r9, r5, r4)
            if (r9 <= 0) goto L_0x00fc
            android.content.ContentResolver r0 = r17.getContentResolver()
            r1 = r20
            r0.notifyChange(r1, r4)
        L_0x00fc:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qmc.p(android.content.Context, android.database.sqlite.SQLiteDatabase, java.util.ArrayList, android.net.Uri):int");
    }

    public final int q(Context context, SQLiteDatabase sQLiteDatabase, ArrayList<ContentValues> arrayList, ArrayList<ContentProviderOperation> arrayList2) {
        ContentProviderResult[] applyBatch = context.getContentResolver().applyBatch("com.oplus.gallery.database.provider.gallery", arrayList2);
        arrayList2.clear();
        if (applyBatch.length > 0) {
            int e = e(context, sQLiteDatabase, m65.N(f(context), arrayList));
            StringBuilder sb = new StringBuilder("updateTo, updateCount: ");
            u61.b(sb, applyBatch.length, ", deleteCount: ", e, ", batchCount: ");
            sb.append(f(context));
            kg8.e("g_db.MediaScoreMigrate", sb.toString(), null);
            r0d.c(128, context);
            arrayList.clear();
        }
        return applyBatch.length;
    }
}
