package com.oplus.aiunit.vision;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: GalleryDbDao.java */
/* loaded from: classes9.dex */
public final class fj8 implements z7a {
    public static final HashMap b;

    /* renamed from: a  reason: collision with root package name */
    public final ContentProviderClient f4163a;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put(0, "local_media_internal");
        hashMap.put(1, "recycle_media");
        hashMap.put(2, "cloud_media_internal");
        hashMap.put(3, "memories_set");
        hashMap.put(4, "memories_setmap");
        hashMap.put(5, "memories_setmap_view");
        hashMap.put(6, "scan_face");
        hashMap.put(7, "scan_face_backup");
        hashMap.put(8, "scan_face_view");
        hashMap.put(9, "scan_face_group_view");
        hashMap.put(10, "scan_label");
        hashMap.put(11, "scan_label_backup");
        hashMap.put(12, "scan_abort_file");
        hashMap.put(13, "geo_route");
        hashMap.put(14, "append_to_album");
        hashMap.put(15, "ocr_pages_v2");
        hashMap.put(16, "other_album_set");
        hashMap.put(17, "locked_pictures");
        hashMap.put(18, "search_history");
        hashMap.put(19, "download_url");
        hashMap.put(20, "raw_query");
        hashMap.put(21, "festival");
        hashMap.put(22, "scene_crash");
        hashMap.put(23, "similar_feature");
        hashMap.put(24, "senior_media");
        hashMap.put(25, "widget_set");
        hashMap.put(26, "widget_display_list");
        hashMap.put(27, "file_info");
        hashMap.put(28, "shared_album");
        hashMap.put(29, "shared_media");
        hashMap.put(30, "shared_invite");
        hashMap.put(32, "local_media");
        hashMap.put(33, "filter_local_view");
        hashMap.put(34, "scan_multi_modal");
        hashMap.put(35, "edit_info");
        hashMap.put(37, "watermark_master_resource");
        hashMap.put(38, "button_config_resource");
        hashMap.put(39, "scan_ocr_embedding");
        hashMap.put(40, "scan_travel");
        hashMap.put(41, "scan_travel_view");
        hashMap.put(42, "pet");
        hashMap.put(43, "pet_view");
        hashMap.put(44, "person_pet_list_view");
        hashMap.put(45, "person_pet_group_detail_view");
        hashMap.put(46, "person_pet_group_list_view");
        hashMap.put(47, "person_pet_group");
        hashMap.put(48, "poi_grid_route");
        hashMap.put(49, "album_hide_on_time_line_page");
        hashMap.put(50, "scan_study");
        hashMap.put(51, "cloud_sync_abandon_data");
        hashMap.put(52, "scan_caption");
        hashMap.put(53, "scan_health");
    }

    public fj8(Context context) {
        this.f4163a = context.getContentResolver().acquireContentProviderClient(new Uri.Builder().scheme("content").authority("com.oplus.gallery.database.provider.gallery").build());
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:30:0x0032 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:12:0x0041 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:13:0x0043 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0043, code lost:
        if (r1 != r4) goto L_0x0056;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0054, code lost:
        if (r1 == r4) goto L_0x0059;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0056, code lost:
        com.oplus.aiunit.vision.yfa.a(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0059, code lost:
        com.oplus.aiunit.vision.qi8.g();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x005c, code lost:
        return r1;
     */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.z7a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final <Result> Result a(com.oplus.aiunit.vision.gfi<Result> r5) {
        /*
            r4 = this;
            com.oplus.aiunit.vision.s6o.b()
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = r5.f
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L_0x0017
            java.lang.String r1 = "gallery3d:query-raw-sql"
            java.lang.String r2 = r5.f
            r0.putString(r1, r2)
        L_0x0017:
            java.lang.String[] r1 = r5.g
            if (r1 == 0) goto L_0x0020
            java.lang.String r2 = "android:query-arg-sql-selection-args"
            r0.putStringArray(r2, r1)
        L_0x0020:
            r1 = 0
            java.lang.String r2 = "GalleryDbDao.rawQuery"
            com.oplus.aiunit.vision.qi8.d(r2)     // Catch: Exception -> 0x0049, all -> 0x0046
            android.content.ContentProviderClient r2 = r4.f4163a     // Catch: Exception -> 0x0049, all -> 0x0046
            android.net.Uri r4 = r4.g(r5)     // Catch: Exception -> 0x0049, all -> 0x0046
            android.database.Cursor r4 = r2.query(r4, r1, r0, r1)     // Catch: Exception -> 0x0049, all -> 0x0046
            if (r4 == 0) goto L_0x0043
            java.lang.String r0 = "GalleryDbDao.rawQuery.convert"
            com.oplus.aiunit.vision.qi8.d(r0)     // Catch: Exception -> 0x0041, all -> 0x005d
            com.oplus.aiunit.vision.s7a<android.database.Cursor, Result> r5 = r5.h     // Catch: Exception -> 0x0041, all -> 0x005d
            java.lang.Object r1 = r5.convert(r4)     // Catch: Exception -> 0x0041, all -> 0x005d
            com.oplus.aiunit.vision.qi8.g()     // Catch: Exception -> 0x0041, all -> 0x005d
            goto L_0x0043
        L_0x0041:
            r5 = move-exception
            goto L_0x004c
        L_0x0043:
            if (r1 == r4) goto L_0x0059
            goto L_0x0056
        L_0x0046:
            r4 = move-exception
            r5 = r1
            goto L_0x0061
        L_0x0049:
            r4 = move-exception
            r5 = r4
            r4 = r1
        L_0x004c:
            java.lang.String r0 = "GalleryDbDao"
            java.lang.String r2 = "query: "
            com.oplus.aiunit.vision.kg8.o(r0, r2, r5)     // Catch: all -> 0x005d
            if (r1 == r4) goto L_0x0059
        L_0x0056:
            com.oplus.aiunit.vision.yfa.a(r4)
        L_0x0059:
            com.oplus.aiunit.vision.qi8.g()
            return r1
        L_0x005d:
            r5 = move-exception
            r3 = r5
            r5 = r4
            r4 = r3
        L_0x0061:
            if (r1 == r5) goto L_0x0066
            com.oplus.aiunit.vision.yfa.a(r5)
        L_0x0066:
            com.oplus.aiunit.vision.qi8.g()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fj8.a(com.oplus.aiunit.vision.gfi):java.lang.Object");
    }

    @Override // com.oplus.aiunit.vision.z7a
    @NonNull
    public final Uri b(int i, @Nullable String str) {
        HashMap hashMap = b;
        if (TextUtils.isEmpty((String) hashMap.get(Integer.valueOf(i)))) {
            kg8.K("GalleryDbDao", "getDaoUri: tableType : " + i + "  map is null", null);
        }
        return new Uri.Builder().scheme("content").authority("com.oplus.gallery.database.provider.gallery").appendPath((String) hashMap.get(Integer.valueOf(i))).build();
    }

    @Override // com.oplus.aiunit.vision.z7a
    @Nullable
    public final Uri c(x2b x2b) {
        s6o.b();
        Uri uri = null;
        try {
            try {
                qi8.d("GalleryDbDao.insert");
                uri = this.f4163a.insert(g(x2b), x2b.f.convert(null));
            } catch (Exception e) {
                kg8.o("GalleryDbDao", "insert: ", e);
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
                qi8.d("GalleryDbDao.delete");
                int delete = this.f4163a.delete(g(ld5), ld5.f, ld5.g);
                qi8.g();
                return delete;
            } catch (Exception e) {
                kg8.o("GalleryDbDao", "delete: ", e);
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
                qi8.d("GalleryDbDao.bulkInsert");
                int bulkInsert = this.f4163a.bulkInsert(g(tg2), tg2.f.convert(null));
                qi8.g();
                return bulkInsert;
            } catch (Exception e) {
                kg8.o("GalleryDbDao", "bulkInsert: ", e);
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
                qi8.d("GalleryDbDao.update");
                int update = this.f4163a.update(g(h6n), h6n.f.convert(null), h6n.g, h6n.h);
                qi8.g();
                return update;
            } catch (Exception e) {
                kg8.o("GalleryDbDao", "update: ", e);
                qi8.g();
                return -1;
            }
        } catch (Throwable th) {
            qi8.g();
            throw th;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x008e, code lost:
        if (r1 != r7) goto L_0x00a1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x009f, code lost:
        if (r1 == r7) goto L_0x00a4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x00a1, code lost:
        com.oplus.aiunit.vision.yfa.a(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00a4, code lost:
        com.oplus.aiunit.vision.qi8.g();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00a7, code lost:
        return r1;
     */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00b2  */
    @Override // com.oplus.aiunit.vision.z7a
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final <Result> Result i(com.oplus.aiunit.vision.ebi<Result> r8) {
        /*
            r7 = this;
            com.oplus.aiunit.vision.s6o.b()
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = r8.g
            java.lang.String r2 = "android:query-arg-sql-selection"
            r0.putString(r2, r1)
            java.lang.String r1 = "android:query-arg-sql-selection-args"
            java.lang.String[] r2 = r8.h
            r0.putStringArray(r1, r2)
            java.lang.String r1 = "android:query-arg-sql-group-by"
            java.lang.String r2 = r8.i
            r0.putString(r1, r2)
            java.lang.String r1 = "android:query-arg-sql-having"
            java.lang.String r2 = r8.j
            r0.putString(r1, r2)
            java.lang.String r1 = "android:query-arg-sql-sort-order"
            java.lang.String r2 = r8.k
            r0.putString(r1, r2)
            java.util.LinkedHashMap<java.lang.String, java.lang.String> r1 = r8.e
            java.lang.String r2 = "android:query-arg-sql-limit"
            java.lang.String r3 = "limit"
            java.lang.String r4 = r8.l
            if (r4 == 0) goto L_0x005a
            java.lang.Object r5 = r1.get(r3)
            if (r5 != 0) goto L_0x003f
            r0.putString(r2, r4)
            goto L_0x0069
        L_0x003f:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "Abusive '"
            r8.<init>(r0)
            java.lang.Object r0 = r1.get(r3)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = "' conflicts with requested '"
            java.lang.String r2 = "'"
            java.lang.String r8 = com.oplus.aiunit.vision.fu.a(r8, r0, r1, r4, r2)
            r7.<init>(r8)
            throw r7
        L_0x005a:
            java.lang.Object r4 = r1.get(r3)
            if (r4 == 0) goto L_0x0069
            java.lang.Object r1 = r1.remove(r3)
            java.lang.String r1 = (java.lang.String) r1
            r0.putString(r2, r1)
        L_0x0069:
            r1 = 0
            java.lang.String r2 = "GalleryDbDao.query"
            com.oplus.aiunit.vision.qi8.d(r2)     // Catch: Exception -> 0x0094, all -> 0x0091
            android.content.ContentProviderClient r2 = r7.f4163a     // Catch: Exception -> 0x0094, all -> 0x0091
            android.net.Uri r7 = r7.g(r8)     // Catch: Exception -> 0x0094, all -> 0x0091
            java.lang.String[] r3 = r8.f     // Catch: Exception -> 0x0094, all -> 0x0091
            android.database.Cursor r7 = r2.query(r7, r3, r0, r1)     // Catch: Exception -> 0x0094, all -> 0x0091
            if (r7 == 0) goto L_0x008e
            java.lang.String r0 = "GalleryDbDao.query.convert"
            com.oplus.aiunit.vision.qi8.d(r0)     // Catch: Exception -> 0x008c, all -> 0x00a8
            com.oplus.aiunit.vision.s7a<android.database.Cursor, Result> r8 = r8.m     // Catch: Exception -> 0x008c, all -> 0x00a8
            java.lang.Object r1 = r8.convert(r7)     // Catch: Exception -> 0x008c, all -> 0x00a8
            com.oplus.aiunit.vision.qi8.g()     // Catch: Exception -> 0x008c, all -> 0x00a8
            goto L_0x008e
        L_0x008c:
            r8 = move-exception
            goto L_0x0097
        L_0x008e:
            if (r1 == r7) goto L_0x00a4
            goto L_0x00a1
        L_0x0091:
            r7 = move-exception
            r8 = r1
            goto L_0x00b0
        L_0x0094:
            r7 = move-exception
            r8 = r7
            r7 = r1
        L_0x0097:
            java.lang.String r0 = "GalleryDbDao"
            java.lang.String r2 = "query: "
            com.oplus.aiunit.vision.kg8.o(r0, r2, r8)     // Catch: all -> 0x00a8
            if (r1 == r7) goto L_0x00a4
        L_0x00a1:
            com.oplus.aiunit.vision.yfa.a(r7)
        L_0x00a4:
            com.oplus.aiunit.vision.qi8.g()
            return r1
        L_0x00a8:
            r8 = move-exception
            r6 = r1
            r1 = r7
            r7 = r6
            r6 = r1
            r1 = r7
            r7 = r8
            r8 = r6
        L_0x00b0:
            if (r1 == r8) goto L_0x00b5
            com.oplus.aiunit.vision.yfa.a(r8)
        L_0x00b5:
            com.oplus.aiunit.vision.qi8.g()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fj8.i(com.oplus.aiunit.vision.ebi):java.lang.Object");
    }

    @Override // com.oplus.aiunit.vision.z7a
    public final oz1[] j(nz1 nz1) {
        s6o.b();
        int i = 0;
        oz1[] oz1Arr = new oz1[0];
        try {
            try {
                qi8.d("GalleryDbDao.applyBatch");
                ArrayList arrayList = nz1.f;
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((l55) it.next()).convert(this));
                }
                while (i < arrayList2.size()) {
                    int i2 = i + 500;
                    oz1Arr = (oz1[]) x65.a(oz1Arr, oz1.a(this.f4163a.applyBatch("com.oplus.gallery.database.provider.gallery", new ArrayList<>(arrayList2.subList(i, Math.min(i2, arrayList2.size()))))));
                    i = i2;
                }
            } catch (Exception e) {
                kg8.o("GalleryDbDao", "applyBatch: ", e);
            }
            return oz1Arr;
        } finally {
            qi8.g();
        }
    }
}
