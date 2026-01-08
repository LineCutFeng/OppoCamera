package com.oplus.aiunit.vision;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.OperationApplicationException;
import android.net.Uri;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: CacheDbDao.java */
/* loaded from: classes9.dex */
public final class fu2 implements z7a {
    public static final HashMap b;

    /* renamed from: a  reason: collision with root package name */
    public final ContentProviderClient f4282a;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put(1, "albumTable");
        hashMap.put(2, "albumCountTab");
        hashMap.put(3, "albumSceneTable");
        hashMap.put(4, "raw_query");
        hashMap.put(5, "key_value_store");
        hashMap.put(6, "albumGroup");
        hashMap.put(7, "albumShortcut");
    }

    public fu2(Context context) {
        this.f4282a = context.getContentResolver().acquireContentProviderClient(new Uri.Builder().scheme("content").authority("com.oplus.gallery.database.provider.cache").build());
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:13:0x0036 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:14:0x0039 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [Result] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0036, code lost:
        if (((??[int, boolean, OBJECT, ARRAY, byte, short, char]) r1) != r3) goto L_0x0048;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0046, code lost:
        if (r3 == null) goto L_0x004b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0048, code lost:
        com.oplus.aiunit.vision.yfa.a(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x004b, code lost:
        return (Result) r1;
     */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.z7a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final <Result> Result a(com.oplus.aiunit.vision.gfi<Result> r4) {
        /*
            r3 = this;
            com.oplus.aiunit.vision.s6o.b()
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = r4.f
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L_0x0017
            java.lang.String r1 = "gallery3d:query-raw-sql"
            java.lang.String r2 = r4.f
            r0.putString(r1, r2)
        L_0x0017:
            java.lang.String[] r1 = r4.g
            if (r1 == 0) goto L_0x0020
            java.lang.String r2 = "android:query-arg-sql-selection-args"
            r0.putStringArray(r2, r1)
        L_0x0020:
            r1 = 0
            android.content.ContentProviderClient r2 = r3.f4282a     // Catch: Exception -> 0x003b, all -> 0x0039
            android.net.Uri r3 = r3.g(r4)     // Catch: Exception -> 0x003b, all -> 0x0039
            android.database.Cursor r3 = r2.query(r3, r1, r0, r1)     // Catch: Exception -> 0x003b, all -> 0x0039
            if (r3 == 0) goto L_0x0036
            com.oplus.aiunit.vision.s7a<android.database.Cursor, Result> r4 = r4.h     // Catch: Exception -> 0x0034, all -> 0x004c
            java.lang.Object r1 = r4.convert(r3)     // Catch: Exception -> 0x0034, all -> 0x004c
            goto L_0x0036
        L_0x0034:
            r4 = move-exception
            goto L_0x003e
        L_0x0036:
            if (r1 == r3) goto L_0x004b
            goto L_0x0048
        L_0x0039:
            r3 = move-exception
            goto L_0x004f
        L_0x003b:
            r3 = move-exception
            r4 = r3
            r3 = r1
        L_0x003e:
            java.lang.String r0 = "CacheDbDao"
            java.lang.String r2 = "query: "
            com.oplus.aiunit.vision.kg8.o(r0, r2, r4)     // Catch: all -> 0x004c
            if (r3 == 0) goto L_0x004b
        L_0x0048:
            com.oplus.aiunit.vision.yfa.a(r3)
        L_0x004b:
            return r1
        L_0x004c:
            r4 = move-exception
            r1 = r3
            r3 = r4
        L_0x004f:
            if (r1 == 0) goto L_0x0054
            com.oplus.aiunit.vision.yfa.a(r1)
        L_0x0054:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fu2.a(com.oplus.aiunit.vision.gfi):java.lang.Object");
    }

    @Override // com.oplus.aiunit.vision.z7a
    @NonNull
    public final Uri b(int i, @Nullable String str) {
        HashMap hashMap = b;
        if (TextUtils.isEmpty((String) hashMap.get(Integer.valueOf(i)))) {
            kg8.K("CacheDbDao", "getDaoUri: tableType : " + i + "  map is null", null);
        }
        return new Uri.Builder().scheme("content").authority("com.oplus.gallery.database.provider.cache").appendPath((String) hashMap.get(Integer.valueOf(i))).build();
    }

    @Override // com.oplus.aiunit.vision.z7a
    @Nullable
    public final Uri c(x2b x2b) {
        s6o.b();
        try {
            return this.f4282a.insert(g(x2b), x2b.f.convert(null));
        } catch (Exception e) {
            kg8.o("CacheDbDao", "insert: ", e);
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.z7a
    public final int d(ld5 ld5) {
        s6o.b();
        try {
            return this.f4282a.delete(g(ld5), ld5.f, ld5.g);
        } catch (Exception e) {
            kg8.o("CacheDbDao", "delete: ", e);
            return -1;
        }
    }

    @Override // com.oplus.aiunit.vision.z7a
    public final int e(tg2 tg2) {
        s6o.b();
        try {
            return this.f4282a.bulkInsert(g(tg2), tg2.f.convert(null));
        } catch (Exception e) {
            kg8.o("CacheDbDao", "bulkInsert: ", e);
            return -1;
        }
    }

    @Override // com.oplus.aiunit.vision.z7a
    @NonNull
    public final String f(int i) {
        return (String) b.get(Integer.valueOf(i));
    }

    @Override // com.oplus.aiunit.vision.z7a
    @NonNull
    public final <Result> Uri g(@NonNull l55<Result> l55) {
        Uri b2 = b(l55.b, l55.d);
        LinkedHashMap<String, String> linkedHashMap = l55.e;
        if (linkedHashMap.size() <= 0) {
            return b2;
        }
        Uri.Builder buildUpon = b2.buildUpon();
        for (Map.Entry<String, String> entry : linkedHashMap.entrySet()) {
            buildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        return buildUpon.build();
    }

    @Override // com.oplus.aiunit.vision.z7a
    public final int h(h6n h6n) {
        s6o.b();
        try {
            return this.f4282a.update(g(h6n), h6n.f.convert(null), h6n.g, h6n.h);
        } catch (Exception e) {
            kg8.o("CacheDbDao", "update: ", e);
            return -1;
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:22:0x00ae */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:24:0x00b3 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [Result] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x00ae, code lost:
        if (((??[int, boolean, OBJECT, ARRAY, byte, short, char]) r3) != r8) goto L_0x00c0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00be, code lost:
        if (r8 == null) goto L_0x00c3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00c0, code lost:
        com.oplus.aiunit.vision.yfa.a(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00c3, code lost:
        return (Result) r3;
     */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.z7a
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final <Result> Result i(com.oplus.aiunit.vision.ebi<Result> r9) {
        /*
            r8 = this;
            java.lang.String r0 = "CacheDbDao"
            java.lang.String r1 = "query: cursor size is : "
            com.oplus.aiunit.vision.s6o.b()
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.lang.String r3 = r9.g
            java.lang.String r4 = "android:query-arg-sql-selection"
            r2.putString(r4, r3)
            java.lang.String r3 = "android:query-arg-sql-selection-args"
            java.lang.String[] r4 = r9.h
            r2.putStringArray(r3, r4)
            java.lang.String r3 = "android:query-arg-sql-group-by"
            java.lang.String r4 = r9.i
            r2.putString(r3, r4)
            java.lang.String r3 = "android:query-arg-sql-having"
            java.lang.String r4 = r9.j
            r2.putString(r3, r4)
            java.lang.String r3 = "android:query-arg-sql-sort-order"
            java.lang.String r4 = r9.k
            r2.putString(r3, r4)
            java.lang.String r3 = r9.l
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            java.util.LinkedHashMap<java.lang.String, java.lang.String> r5 = r9.e
            java.lang.String r6 = "android:query-arg-sql-limit"
            java.lang.String r7 = "limit"
            if (r4 != 0) goto L_0x0063
            java.lang.Object r4 = r5.get(r7)
            if (r4 != 0) goto L_0x0048
            r2.putString(r6, r3)
            goto L_0x0072
        L_0x0048:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "Abusive '"
            r9.<init>(r0)
            java.lang.Object r0 = r5.get(r7)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = "' conflicts with requested '"
            java.lang.String r2 = "'"
            java.lang.String r9 = com.oplus.aiunit.vision.fu.a(r9, r0, r1, r3, r2)
            r8.<init>(r9)
            throw r8
        L_0x0063:
            java.lang.Object r3 = r5.get(r7)
            if (r3 == 0) goto L_0x0072
            java.lang.Object r3 = r5.remove(r7)
            java.lang.String r3 = (java.lang.String) r3
            r2.putString(r6, r3)
        L_0x0072:
            r3 = 0
            android.content.ContentProviderClient r4 = r8.f4282a     // Catch: Exception -> 0x00b5, all -> 0x00b3
            android.net.Uri r8 = r8.g(r9)     // Catch: Exception -> 0x00b5, all -> 0x00b3
            java.lang.String[] r5 = r9.f     // Catch: Exception -> 0x00b5, all -> 0x00b3
            android.database.Cursor r8 = r4.query(r8, r5, r2, r3)     // Catch: Exception -> 0x00b5, all -> 0x00b3
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: Exception -> 0x00b1, all -> 0x00c4
            r2.<init>(r1)     // Catch: Exception -> 0x00b1, all -> 0x00c4
            if (r8 != 0) goto L_0x0089
            java.lang.String r1 = "null"
            goto L_0x0091
        L_0x0089:
            int r1 = r8.getCount()     // Catch: Exception -> 0x00b1, all -> 0x00c4
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: Exception -> 0x00b1, all -> 0x00c4
        L_0x0091:
            r2.append(r1)     // Catch: Exception -> 0x00b1, all -> 0x00c4
            java.lang.String r1 = ",tableType : "
            r2.append(r1)     // Catch: Exception -> 0x00b1, all -> 0x00c4
            int r1 = r9.b     // Catch: Exception -> 0x00b1, all -> 0x00c4
            r2.append(r1)     // Catch: Exception -> 0x00b1, all -> 0x00c4
            java.lang.String r1 = r2.toString()     // Catch: Exception -> 0x00b1, all -> 0x00c4
            com.oplus.aiunit.vision.kg8.e(r0, r1, r3)     // Catch: Exception -> 0x00b1, all -> 0x00c4
            if (r8 == 0) goto L_0x00ae
            com.oplus.aiunit.vision.s7a<android.database.Cursor, Result> r9 = r9.m     // Catch: Exception -> 0x00b1, all -> 0x00c4
            java.lang.Object r9 = r9.convert(r8)     // Catch: Exception -> 0x00b1, all -> 0x00c4
            r3 = r9
        L_0x00ae:
            if (r3 == r8) goto L_0x00c3
            goto L_0x00c0
        L_0x00b1:
            r9 = move-exception
            goto L_0x00b8
        L_0x00b3:
            r8 = move-exception
            goto L_0x00c7
        L_0x00b5:
            r8 = move-exception
            r9 = r8
            r8 = r3
        L_0x00b8:
            java.lang.String r1 = "query: "
            com.oplus.aiunit.vision.kg8.o(r0, r1, r9)     // Catch: all -> 0x00c4
            if (r8 == 0) goto L_0x00c3
        L_0x00c0:
            com.oplus.aiunit.vision.yfa.a(r8)
        L_0x00c3:
            return r3
        L_0x00c4:
            r9 = move-exception
            r3 = r8
            r8 = r9
        L_0x00c7:
            if (r3 == 0) goto L_0x00cc
            com.oplus.aiunit.vision.yfa.a(r3)
        L_0x00cc:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fu2.i(com.oplus.aiunit.vision.ebi):java.lang.Object");
    }

    @Override // com.oplus.aiunit.vision.z7a
    public final oz1[] j(nz1 nz1) {
        s6o.b();
        int i = 0;
        oz1[] oz1Arr = new oz1[0];
        try {
            ArrayList arrayList = nz1.f;
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((l55) it.next()).convert(this));
            }
            while (i < arrayList2.size()) {
                int i2 = i + 500;
                oz1Arr = (oz1[]) x65.a(oz1Arr, oz1.a(this.f4282a.applyBatch("com.oplus.gallery.database.provider.cache", new ArrayList<>(arrayList2.subList(i, Math.min(i2, arrayList2.size()))))));
                i = i2;
            }
        } catch (OperationApplicationException | RemoteException e) {
            kg8.o("CacheDbDao", "applyBatch: ", e);
        }
        return oz1Arr;
    }
}
