package com.oplus.aiunit.vision;

import android.content.ContentResolver;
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

/* compiled from: CloudDbDao.java */
/* loaded from: classes9.dex */
public final class df3 implements z7a {
    public static final HashMap b;

    /* renamed from: a  reason: collision with root package name */
    public final ContentResolver f3243a;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put(0, "sync_label");
        hashMap.put(1, "sync_ocr");
        hashMap.put(2, "sync_face_request");
        hashMap.put(3, "scan_face_response");
    }

    public df3(Context context) {
        this.f3243a = context.getContentResolver();
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:14:0x0039 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:15:0x003c */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [Result] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0039, code lost:
        if (((??[int, boolean, OBJECT, ARRAY, byte, short, char]) r1) != r3) goto L_0x004b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0049, code lost:
        if (r3 == null) goto L_0x004e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x004b, code lost:
        com.oplus.aiunit.vision.yfa.a(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x004e, code lost:
        com.oplus.aiunit.vision.qi8.g();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0051, code lost:
        return (Result) r1;
     */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.z7a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final <Result> Result a(com.oplus.aiunit.vision.gfi<Result> r4) {
        /*
            r3 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = r4.f
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L_0x0014
            java.lang.String r1 = "gallery3d:query-raw-sql"
            java.lang.String r2 = r4.f
            r0.putString(r1, r2)
        L_0x0014:
            java.lang.String[] r1 = r4.g
            if (r1 == 0) goto L_0x001d
            java.lang.String r2 = "android:query-arg-sql-selection-args"
            r0.putStringArray(r2, r1)
        L_0x001d:
            r1 = 0
            java.lang.String r2 = "CloudDbDao.rawQuery"
            com.oplus.aiunit.vision.qi8.d(r2)     // Catch: Exception -> 0x003e, all -> 0x003c
            android.content.ContentResolver r2 = r3.f3243a     // Catch: Exception -> 0x003e, all -> 0x003c
            android.net.Uri r3 = r3.g(r4)     // Catch: Exception -> 0x003e, all -> 0x003c
            android.database.Cursor r3 = r2.query(r3, r1, r0, r1)     // Catch: Exception -> 0x003e, all -> 0x003c
            if (r3 == 0) goto L_0x0039
            com.oplus.aiunit.vision.s7a<android.database.Cursor, Result> r4 = r4.h     // Catch: Exception -> 0x0037, all -> 0x0052
            java.lang.Object r4 = r4.convert(r3)     // Catch: Exception -> 0x0037, all -> 0x0052
            r1 = r4
            goto L_0x0039
        L_0x0037:
            r4 = move-exception
            goto L_0x0041
        L_0x0039:
            if (r1 == r3) goto L_0x004e
            goto L_0x004b
        L_0x003c:
            r3 = move-exception
            goto L_0x0055
        L_0x003e:
            r3 = move-exception
            r4 = r3
            r3 = r1
        L_0x0041:
            java.lang.String r0 = "CloudDbDao"
            java.lang.String r2 = "query: "
            com.oplus.aiunit.vision.kg8.o(r0, r2, r4)     // Catch: all -> 0x0052
            if (r3 == 0) goto L_0x004e
        L_0x004b:
            com.oplus.aiunit.vision.yfa.a(r3)
        L_0x004e:
            com.oplus.aiunit.vision.qi8.g()
            return r1
        L_0x0052:
            r4 = move-exception
            r1 = r3
            r3 = r4
        L_0x0055:
            if (r1 == 0) goto L_0x005a
            com.oplus.aiunit.vision.yfa.a(r1)
        L_0x005a:
            com.oplus.aiunit.vision.qi8.g()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.df3.a(com.oplus.aiunit.vision.gfi):java.lang.Object");
    }

    @Override // com.oplus.aiunit.vision.z7a
    @NonNull
    public final Uri b(int i, @Nullable String str) {
        String str2 = (String) b.get(Integer.valueOf(i));
        if (TextUtils.isEmpty(str2)) {
            kg8.K("CloudDbDao", "getDaoUri: tableType : " + i + "  map is null", null);
        }
        return new Uri.Builder().scheme("content").authority("com.oplus.gallery.database.provider.cloud").appendPath(str2).build();
    }

    @Override // com.oplus.aiunit.vision.z7a
    @Nullable
    public final Uri c(x2b x2b) {
        s6o.b();
        Uri uri = null;
        try {
            try {
                qi8.d("CloudDbDao.insert");
                uri = this.f3243a.insert(g(x2b), x2b.f.convert(null));
            } catch (Exception e) {
                kg8.o("CloudDbDao", "insert: ", e);
            }
            return uri;
        } finally {
            qi8.g();
        }
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.aiunit.vision.z7a
    public final int d(ld5 ld5) {
        s6o.b();
        try {
            try {
                qi8.d("CloudDbDao.delete");
                int delete = this.f3243a.delete(g(ld5), ld5.f, ld5.g);
                qi8.g();
                return delete;
            } catch (Exception e) {
                kg8.o("CloudDbDao", "delete: ", e);
                qi8.g();
                return -1;
            }
        } catch (Throwable th) {
            qi8.g();
            throw th;
        }
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.aiunit.vision.z7a
    public final int e(tg2 tg2) {
        try {
            s6o.b();
            try {
                qi8.d("CloudDbDao.bulkInsert");
                int bulkInsert = this.f3243a.bulkInsert(g(tg2), tg2.f.convert(null));
                qi8.g();
                return bulkInsert;
            } catch (Exception e) {
                kg8.o("CloudDbDao", "bulkInsert: ", e);
                qi8.g();
                return -1;
            }
        } catch (Throwable th) {
            qi8.g();
            throw th;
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

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.aiunit.vision.z7a
    public final int h(h6n h6n) {
        try {
            s6o.b();
            try {
                qi8.d("CloudDbDao.update");
                int update = this.f3243a.update(g(h6n), h6n.f.convert(null), h6n.g, h6n.h);
                qi8.g();
                return update;
            } catch (Exception e) {
                kg8.o("CloudDbDao", "update: ", e);
                qi8.g();
                return -1;
            }
        } catch (Throwable th) {
            qi8.g();
            throw th;
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:22:0x00af */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:24:0x00b4 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [Result] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x00af, code lost:
        if (((??[int, boolean, OBJECT, ARRAY, byte, short, char]) r3) != r8) goto L_0x00c1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00bf, code lost:
        if (r8 == null) goto L_0x00c4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00c1, code lost:
        com.oplus.aiunit.vision.yfa.a(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00c4, code lost:
        com.oplus.aiunit.vision.qi8.g();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00c7, code lost:
        return (Result) r3;
     */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.z7a
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final <Result> Result i(com.oplus.aiunit.vision.ebi<Result> r9) {
        /*
            r8 = this;
            java.lang.String r0 = "CloudDbDao"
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
            java.util.LinkedHashMap<java.lang.String, java.lang.String> r3 = r9.e
            java.lang.String r4 = "android:query-arg-sql-limit"
            java.lang.String r5 = "limit"
            java.lang.String r6 = r9.l
            if (r6 == 0) goto L_0x005f
            java.lang.Object r7 = r3.get(r5)
            if (r7 != 0) goto L_0x0044
            r2.putString(r4, r6)
            goto L_0x006e
        L_0x0044:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "Abusive '"
            r9.<init>(r0)
            java.lang.Object r0 = r3.get(r5)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = "' conflicts with requested '"
            java.lang.String r2 = "'"
            java.lang.String r9 = com.oplus.aiunit.vision.fu.a(r9, r0, r1, r6, r2)
            r8.<init>(r9)
            throw r8
        L_0x005f:
            java.lang.Object r6 = r3.get(r5)
            if (r6 == 0) goto L_0x006e
            java.lang.Object r3 = r3.remove(r5)
            java.lang.String r3 = (java.lang.String) r3
            r2.putString(r4, r3)
        L_0x006e:
            r3 = 0
            java.lang.String r4 = "CloudDbDao.query"
            com.oplus.aiunit.vision.qi8.d(r4)     // Catch: Exception -> 0x00b6, all -> 0x00b4
            android.content.ContentResolver r4 = r8.f3243a     // Catch: Exception -> 0x00b6, all -> 0x00b4
            android.net.Uri r8 = r8.g(r9)     // Catch: Exception -> 0x00b6, all -> 0x00b4
            java.lang.String[] r5 = r9.f     // Catch: Exception -> 0x00b6, all -> 0x00b4
            android.database.Cursor r8 = r4.query(r8, r5, r2, r3)     // Catch: Exception -> 0x00b6, all -> 0x00b4
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: Exception -> 0x00b2, all -> 0x00c8
            r2.<init>(r1)     // Catch: Exception -> 0x00b2, all -> 0x00c8
            if (r8 != 0) goto L_0x008a
            java.lang.String r1 = "null"
            goto L_0x0092
        L_0x008a:
            int r1 = r8.getCount()     // Catch: Exception -> 0x00b2, all -> 0x00c8
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: Exception -> 0x00b2, all -> 0x00c8
        L_0x0092:
            r2.append(r1)     // Catch: Exception -> 0x00b2, all -> 0x00c8
            java.lang.String r1 = ",tableType : "
            r2.append(r1)     // Catch: Exception -> 0x00b2, all -> 0x00c8
            int r1 = r9.b     // Catch: Exception -> 0x00b2, all -> 0x00c8
            r2.append(r1)     // Catch: Exception -> 0x00b2, all -> 0x00c8
            java.lang.String r1 = r2.toString()     // Catch: Exception -> 0x00b2, all -> 0x00c8
            com.oplus.aiunit.vision.kg8.e(r0, r1, r3)     // Catch: Exception -> 0x00b2, all -> 0x00c8
            if (r8 == 0) goto L_0x00af
            com.oplus.aiunit.vision.s7a<android.database.Cursor, Result> r9 = r9.m     // Catch: Exception -> 0x00b2, all -> 0x00c8
            java.lang.Object r9 = r9.convert(r8)     // Catch: Exception -> 0x00b2, all -> 0x00c8
            r3 = r9
        L_0x00af:
            if (r3 == r8) goto L_0x00c4
            goto L_0x00c1
        L_0x00b2:
            r9 = move-exception
            goto L_0x00b9
        L_0x00b4:
            r8 = move-exception
            goto L_0x00cb
        L_0x00b6:
            r8 = move-exception
            r9 = r8
            r8 = r3
        L_0x00b9:
            java.lang.String r1 = "query: "
            com.oplus.aiunit.vision.kg8.o(r0, r1, r9)     // Catch: all -> 0x00c8
            if (r8 == 0) goto L_0x00c4
        L_0x00c1:
            com.oplus.aiunit.vision.yfa.a(r8)
        L_0x00c4:
            com.oplus.aiunit.vision.qi8.g()
            return r3
        L_0x00c8:
            r9 = move-exception
            r3 = r8
            r8 = r9
        L_0x00cb:
            if (r3 == 0) goto L_0x00d0
            com.oplus.aiunit.vision.yfa.a(r3)
        L_0x00d0:
            com.oplus.aiunit.vision.qi8.g()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.df3.i(com.oplus.aiunit.vision.ebi):java.lang.Object");
    }

    @Override // com.oplus.aiunit.vision.z7a
    public final oz1[] j(nz1 nz1) {
        s6o.b();
        int i = 0;
        oz1[] oz1Arr = new oz1[0];
        try {
            try {
                qi8.d("CloudDbDao.applyBatch");
                ArrayList arrayList = nz1.f;
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((l55) it.next()).convert(this));
                }
                while (i < arrayList2.size()) {
                    int i2 = i + 500;
                    oz1Arr = (oz1[]) x65.a(oz1Arr, oz1.a(this.f3243a.applyBatch("com.oplus.gallery.database.provider.cloud", new ArrayList<>(arrayList2.subList(i, Math.min(i2, arrayList2.size()))))));
                    i = i2;
                }
            } catch (OperationApplicationException | RemoteException e) {
                kg8.o("CloudDbDao", "applyBatch: ", e);
            }
            return oz1Arr;
        } finally {
            qi8.g();
        }
    }
}
