package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gfi;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.ld5;
import com.oplus.aiunit.vision.nz1;
import com.oplus.aiunit.vision.x2b;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.framework.abilities.scan.R$array;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.tblplayer.Constants;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* compiled from: GalleryScanProviderHelper.java */
/* loaded from: classes9.dex */
public final class ws8 {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f11834a = {"_data", "scene_id", "score", "media_type"};
    public static final String[] b = {"is_manual", "media_type"};

    /* compiled from: GalleryScanProviderHelper.java */
    /* loaded from: classes9.dex */
    public class a implements s7a<Void, ContentValues[]> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ List f11835a;

        public a(ArrayList arrayList) {
            this.f11835a = arrayList;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.s7a
        public final ContentValues[] convert(Void r1) {
            return (ContentValues[]) this.f11835a.toArray(new ContentValues[0]);
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Throwable, java.util.LinkedHashMap] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean A() {
        /*
        // Method dump skipped, instructions count: 329
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ws8.A():boolean");
    }

    public static void a(StringBuilder sb, List<kv1> list) {
        if (!list.isEmpty()) {
            sb.append("(");
            int i = 0;
            for (kv1 kv1 : list) {
                sb.append(kv1.g);
                sb.append("-");
                sb.append(kv1.e);
                i++;
                if (i < list.size()) {
                    sb.append(",");
                }
            }
            sb.append(")");
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x00b7  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x01a8 A[Catch: Exception -> 0x01ae, TRY_LEAVE, TryCatch #3 {Exception -> 0x01ae, blocks: (B:38:0x0194, B:40:0x01a8), top: B:45:0x0194 }] */
    /* JADX WARNING: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void b(@androidx.annotation.NonNull java.util.ArrayList r17, boolean r18) {
        /*
        // Method dump skipped, instructions count: 438
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ws8.b(java.util.ArrayList, boolean):void");
    }

    public static ArrayList c(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            kv1 kv1 = (kv1) it.next();
            h6n.a aVar = new h6n.a();
            aVar.f6623a = 0;
            aVar.b = 11;
            aVar.e.put("no-notify", "1");
            aVar.g = "_data = \"" + kv1.f6479a + "\" AND scene_id = " + kv1.g;
            aVar.f = new xs8(kv1);
            arrayList2.add(new h6n(aVar));
        }
        return arrayList2;
    }

    public static ContentValues d(kv1 kv1) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_data", kv1.f6479a);
        contentValues.put("media_type", Integer.valueOf(kv1.b));
        contentValues.put("invalid", Integer.valueOf(kv1.c));
        contentValues.put("is_recycled", Integer.valueOf(kv1.d));
        contentValues.put("scene_id", Integer.valueOf(kv1.g));
        contentValues.put("score", Float.valueOf(kv1.e));
        contentValues.put("is_sync", Integer.valueOf(kv1.f));
        contentValues.put("is_manual", Integer.valueOf(kv1.h));
        return contentValues;
    }

    public static ArrayList<qlc> e(List<cq1> list) {
        fue fue;
        ArrayList<qlc> arrayList = new ArrayList<>();
        if (list == null || list.isEmpty()) {
            kg8.I("GalleryScanProviderHelper", "convertImageToMediaItem, imageList is empty!");
            return arrayList;
        }
        StringBuilder a2 = wdo.a("_id IN (");
        for (cq1 cq1 : list) {
            long j = cq1.f2950a;
            int i = cq1.c;
            qlc qlc = null;
            if (i == 1) {
                fue = uvb.q0.d(j);
            } else if (i == 3) {
                fue = lxb.n0.d(j);
            } else {
                fue = null;
            }
            if (fue != null) {
                Uri uri = j45.f5743a;
                Intrinsics.checkNotNullParameter(fue, "path");
                qlc = (qlc) fue.f();
            }
            if (qlc == null) {
                a2.append(j);
                a2.append(",");
            } else {
                arrayList.add(qlc);
            }
        }
        a2.deleteCharAt(a2.length() - 1);
        a2.append(")");
        if (arrayList.size() == list.size()) {
            return arrayList;
        }
        String sb = a2.toString();
        try {
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.f = qwb.h0();
            aVar.g = sb;
            aVar.k = " CASE  WHEN (datetaken IS NOT NULL AND datetaken > 0 ) THEN datetaken ELSE date_modified * 1000 END DESC, local_media._id DESC";
            aVar.m = new wlc();
            arrayList.addAll((Collection) aVar.b().a());
        } catch (Exception e) {
            k85.b("loadMediaItem, error: ", e, "GalleryScanProviderHelper");
        }
        return arrayList;
    }

    public static h6n f(int i, qlc qlc, ContentValues contentValues) {
        h6n.a aVar = new h6n.a();
        aVar.f6623a = 0;
        aVar.b = 10;
        aVar.e.put("no-notify", "1");
        aVar.f = new yjn(2, contentValues);
        aVar.g = "_data = ?  AND scene_id = ? ";
        aVar.h = new String[]{qlc.w(), String.valueOf(i)};
        return new h6n(aVar);
    }

    public static void g(boolean z, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            kg8.K("GalleryScanProviderHelper", "deleteClassifyImage, imageList is empty!", null);
            return;
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("_data IN (");
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                sb.append("\"");
                sb.append(((cq1) it.next()).f);
                sb.append("\"");
                sb.append(",");
            }
            sb.deleteCharAt(sb.length() - 1);
            sb.append(")");
            if (z) {
                ld5.a aVar = new ld5.a();
                aVar.f6623a = 0;
                aVar.b = 10;
                aVar.f = sb.toString();
                j35.b.b(new ld5(aVar));
                return;
            }
            ld5.a aVar2 = new ld5.a();
            aVar2.f6623a = 0;
            aVar2.b = 11;
            aVar2.f = sb.toString();
            j35.b.b(new ld5(aVar2));
        } catch (Exception e) {
            kg8.k(e);
        }
    }

    public static void h(int i, Boolean bool) {
        String str;
        ld5.a aVar = new ld5.a();
        aVar.f6623a = 0;
        aVar.b = i;
        if (bool.booleanValue()) {
            str = "1";
        } else {
            str = "0";
        }
        aVar.e.put("no-notify", str);
        aVar.f = "_data NOT IN ( SELECT _data FROM local_media)";
        new ld5(aVar).a();
    }

    public static HashSet i(ArrayList arrayList, Set set) {
        HashSet hashSet;
        if (set == null || set.isEmpty() || arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = 999 - arrayList.size();
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = set.iterator();
        loop0: while (true) {
            HashSet hashSet3 = null;
            while (it.hasNext()) {
                String str = (String) it.next();
                if (hashSet3 == null) {
                    hashSet3 = new HashSet();
                    arrayList2.add(hashSet3);
                }
                hashSet3.add(str);
                if (hashSet3.size() >= size) {
                    break;
                }
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Set set2 = (Set) it2.next();
            if (set2 != null && !set2.isEmpty() && !arrayList.isEmpty()) {
                ArrayList arrayList3 = new ArrayList();
                arrayList3.addAll(set2);
                arrayList3.addAll(arrayList);
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.f = new String[]{"_data"};
                aVar.b = 10;
                aVar.g = m65.G(set2.size(), "_data") + " AND " + m65.G(arrayList.size(), "scene_id");
                aVar.h = m65.C(arrayList3);
                aVar.m = new e93();
                Cursor cursor = (Cursor) qci.a(aVar);
                if (cursor != null) {
                    try {
                        hashSet = new HashSet();
                        while (cursor.moveToNext()) {
                            hashSet.add(cursor.getString(0));
                        }
                        cursor.close();
                        hashSet2.addAll(hashSet);
                    } catch (Throwable th) {
                        try {
                            cursor.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } else if (cursor != null) {
                    cursor.close();
                }
            }
            hashSet = null;
            hashSet2.addAll(hashSet);
        }
        return hashSet2;
    }

    public static HashMap<String, Integer> j() {
        Exception e;
        Cursor cursor;
        HashMap<String, Integer> hashMap = new HashMap<>();
        Cursor cursor2 = null;
        try {
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 12;
            aVar.f = new String[]{"file_name", "abort_count"};
            aVar.g = "abort_count >= 3";
            aVar.m = new e93();
            cursor = (Cursor) j35.b.c(new ebi(aVar));
            if (cursor != null) {
                while (cursor.moveToNext()) {
                    try {
                        hashMap.put(cursor.getString(0), Integer.valueOf(cursor.getInt(1)));
                    } catch (Exception e2) {
                        e = e2;
                        try {
                            kg8.k(e);
                            yfa.a(cursor);
                            kg8.e("GalleryScanProviderHelper", "getAbortFile, size: " + hashMap.size(), null);
                            return hashMap;
                        } catch (Throwable th) {
                            th = th;
                            cursor2 = cursor;
                            cursor = cursor2;
                            yfa.a(cursor);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        yfa.a(cursor);
                        throw th;
                    }
                }
            }
        } catch (Exception e3) {
            e = e3;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            cursor = cursor2;
            yfa.a(cursor);
            throw th;
        }
        yfa.a(cursor);
        kg8.e("GalleryScanProviderHelper", "getAbortFile, size: " + hashMap.size(), null);
        return hashMap;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:13:0x0064 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.ArrayList<com.oplus.aiunit.vision.cq1> k(android.content.Context r7) {
        /*
            java.lang.String r0 = "GalleryScanProviderHelper"
            java.lang.String r1 = "getAllImageForOcrScanFromLocalMedia fail, e:"
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r3 = 0
            com.oplus.aiunit.vision.ebi$a r4 = new com.oplus.aiunit.vision.ebi$a     // Catch: Exception -> 0x0066, all -> 0x0064
            r4.<init>()     // Catch: Exception -> 0x0066, all -> 0x0064
            r5 = 0
            r4.f6623a = r5     // Catch: Exception -> 0x0066, all -> 0x0064
            r4.b = r5     // Catch: Exception -> 0x0066, all -> 0x0064
            java.lang.String[] r5 = com.oplus.aiunit.vision.bua.c()     // Catch: Exception -> 0x0066, all -> 0x0064
            r4.f = r5     // Catch: Exception -> 0x0066, all -> 0x0064
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: Exception -> 0x0066, all -> 0x0064
            r5.<init>()     // Catch: Exception -> 0x0066, all -> 0x0064
            r6 = 1
            java.lang.String r7 = com.oplus.aiunit.vision.c1d.c(r7, r6)     // Catch: Exception -> 0x0066, all -> 0x0064
            r5.append(r7)     // Catch: Exception -> 0x0066, all -> 0x0064
            java.lang.String r7 = " AND mime_type!=\"image/gif\""
            r5.append(r7)     // Catch: Exception -> 0x0066, all -> 0x0064
            java.lang.String r7 = r5.toString()     // Catch: Exception -> 0x0066, all -> 0x0064
            r4.g = r7     // Catch: Exception -> 0x0066, all -> 0x0064
            java.lang.String r7 = " CASE  WHEN (datetaken IS NOT NULL AND datetaken > 0 ) THEN datetaken ELSE date_modified * 1000 END DESC, local_media._id DESC"
            r4.k = r7     // Catch: Exception -> 0x0066, all -> 0x0064
            com.oplus.aiunit.vision.e93 r7 = new com.oplus.aiunit.vision.e93     // Catch: Exception -> 0x0066, all -> 0x0064
            r7.<init>()     // Catch: Exception -> 0x0066, all -> 0x0064
            r4.m = r7     // Catch: Exception -> 0x0066, all -> 0x0064
            com.oplus.aiunit.vision.ebi r7 = new com.oplus.aiunit.vision.ebi     // Catch: Exception -> 0x0066, all -> 0x0064
            r7.<init>(r4)     // Catch: Exception -> 0x0066, all -> 0x0064
            java.lang.Object r7 = r7.a()     // Catch: Exception -> 0x0066, all -> 0x0064
            android.database.Cursor r7 = (android.database.Cursor) r7     // Catch: Exception -> 0x0066, all -> 0x0064
            if (r7 == 0) goto L_0x0059
            int r4 = r7.getCount()     // Catch: Exception -> 0x0062, all -> 0x007c
            if (r4 != 0) goto L_0x0051
            goto L_0x0059
        L_0x0051:
            java.util.ArrayList r4 = com.oplus.aiunit.vision.bua.b(r7)     // Catch: Exception -> 0x0062, all -> 0x007c
            r2.addAll(r4)     // Catch: Exception -> 0x0062, all -> 0x007c
            goto L_0x0078
        L_0x0059:
            java.lang.String r4 = "getAllImageForOcrScanFromLocalMedia, cursor is null or empty"
            com.oplus.aiunit.vision.kg8.K(r0, r4, r3)     // Catch: Exception -> 0x0062, all -> 0x007c
            com.oplus.aiunit.vision.yfa.a(r7)
            return r2
        L_0x0062:
            r4 = move-exception
            goto L_0x0069
        L_0x0064:
            r7 = move-exception
            goto L_0x007f
        L_0x0066:
            r7 = move-exception
            r4 = r7
            r7 = r3
        L_0x0069:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: all -> 0x007c
            r5.<init>(r1)     // Catch: all -> 0x007c
            r5.append(r4)     // Catch: all -> 0x007c
            java.lang.String r1 = r5.toString()     // Catch: all -> 0x007c
            com.oplus.aiunit.vision.kg8.o(r0, r1, r3)     // Catch: all -> 0x007c
        L_0x0078:
            com.oplus.aiunit.vision.yfa.a(r7)
            return r2
        L_0x007c:
            r0 = move-exception
            r3 = r7
            r7 = r0
        L_0x007f:
            com.oplus.aiunit.vision.yfa.a(r3)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ws8.k(android.content.Context):java.util.ArrayList");
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:26:0x0000 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:15:0x0061 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    public static ArrayList<cq1> l(Context context) {
        Throwable th;
        Closeable closeable;
        ArrayList<cq1> arrayList;
        Cursor cursor;
        Exception e;
        try {
            arrayList = new ArrayList<>();
            closeable = null;
        } catch (Throwable th2) {
            closeable = context;
            th = th2;
        }
        try {
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.f = bua.c();
            StringBuilder sb = new StringBuilder();
            sb.append(q(context, true, false));
            ax9.a();
            if (!ax9.e) {
                sb.append(" AND mime_type!=\"image/heif\" AND mime_type!=\"image/heic\"");
            }
            aVar.g = sb.toString();
            aVar.k = " CASE  WHEN (datetaken IS NOT NULL AND datetaken > 0 ) THEN datetaken ELSE date_modified * 1000 END DESC, local_media._id DESC";
            aVar.m = new e93();
            cursor = (Cursor) new ebi(aVar).a();
        } catch (Exception e2) {
            e = e2;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            yfa.a(closeable);
            throw th;
        }
        if (cursor != null) {
            try {
            } catch (Exception e3) {
                e = e3;
                kg8.k(e);
                context = cursor;
                yfa.a(context);
                return arrayList;
            }
            if (cursor.getCount() != 0) {
                arrayList.addAll(bua.b(cursor));
                context = cursor;
                yfa.a(context);
                return arrayList;
            }
        }
        yfa.a(cursor);
        return arrayList;
    }

    public static ArrayList<cq1> m(boolean z) {
        char c;
        String str;
        Cursor cursor;
        boolean z2;
        ArrayList<cq1> arrayList = new ArrayList<>();
        if (z) {
            c = '\n';
        } else {
            c = 11;
        }
        ArrayList arrayList2 = new ArrayList();
        if (c == '\n') {
            str = "scan_label";
        } else {
            str = "scan_label_backup";
        }
        StringBuilder sb = new StringBuilder("SELECT local_media._id, media_id, local_media._data, date_modified, datetaken, ");
        sb.append(str.concat(".invalid, "));
        sb.append("is_recycled FROM ");
        sb.append("local_media INNER JOIN " + str + " ON ");
        sb.append("local_media._data=" + str + "._data");
        sb.append(" WHERE is_recycled != 1  AND ");
        sb.append(m65.q("local_media"));
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.h = new e93();
        aVar.f = sb.toString();
        aVar.g = null;
        try {
            cursor = (Cursor) j35.b.d(new gfi(aVar));
        } catch (Exception e) {
            kg8.k(e);
        }
        if (!(cursor == null || cursor.getCount() == 0)) {
            ArrayList arrayList3 = new ArrayList();
            int columnIndex = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
            int columnIndex2 = cursor.getColumnIndex("_id");
            int columnIndex3 = cursor.getColumnIndex("_data");
            int columnIndex4 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_ITEM_MODIFIED);
            int columnIndex5 = cursor.getColumnIndex("datetaken");
            int columnIndex6 = cursor.getColumnIndex("invalid");
            int columnIndex7 = cursor.getColumnIndex("is_recycled");
            while (cursor.moveToNext()) {
                bua bua = new bua();
                bua.f2950a = (long) cursor.getInt(columnIndex2);
                bua.b = (long) cursor.getInt(columnIndex);
                bua.f = cursor.getString(columnIndex3);
                bua.d = cursor.getLong(columnIndex4);
                bua.e = cursor.getLong(columnIndex5);
                boolean z3 = true;
                if (cursor.getInt(columnIndex6) == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                bua.g = z2;
                if (cursor.getInt(columnIndex7) != 1) {
                    z3 = false;
                }
                bua.h = z3;
                arrayList3.add(bua);
            }
            arrayList2.addAll(arrayList3);
            cursor.close();
            arrayList.addAll(arrayList2);
            return arrayList;
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    public static String n(Context context) {
        StringBuilder sb = new StringBuilder();
        sb.append(c1d.c(context, false));
        ax9.a();
        if (!ax9.e) {
            sb.append(" AND mime_type!=\"image/heif\" AND mime_type!=\"image/heic\"");
        }
        return sb.toString();
    }

    public static ArrayList o(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.f = qwb.h0();
            aVar.g = str;
            aVar.h = null;
            aVar.k = " CASE  WHEN (datetaken IS NOT NULL AND datetaken > 0 ) THEN datetaken ELSE date_modified * 1000 END DESC, local_media._id DESC";
            aVar.m = new wlc();
            arrayList.addAll((Collection) new ebi(aVar).a());
        } catch (Exception e) {
            kg8.k(e);
        }
        return arrayList;
    }

    public static ArrayList p(ArrayList arrayList, oz1[] oz1Arr) {
        ArrayList arrayList2 = new ArrayList();
        if (oz1Arr.length != arrayList.size()) {
            return arrayList2;
        }
        List<Integer> d = eg2.d();
        for (int i = 0; i < oz1Arr.length; i++) {
            qlc qlc = (qlc) arrayList.get(i);
            if (!TextUtils.isEmpty(qlc.w()) && oz1Arr[i].b.intValue() != 1 && d.contains(Integer.valueOf(qlc.r))) {
                arrayList2.add(qlc);
            }
        }
        return arrayList2;
    }

    public static String q(Context context, boolean z, boolean z2) {
        StringBuilder sb = new StringBuilder();
        sb.append(c1d.c(context, z2));
        sb.append(" AND (_size > 1048576 OR (width > 300 AND height > 300))");
        if (z) {
            ArrayList arrayList = new ArrayList();
            String[] stringArray = context.getResources().getStringArray(R$array.scan_face_scan_exclude_folders);
            for (String str : stringArray) {
                if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
            String[] a2 = OplusEnvironment.a();
            StringBuilder a3 = wdo.a(" AND bucket_id NOT IN (");
            dg2.d(arrayList, a3, a2);
            a3.append(")");
            sb.append(a3.toString());
        }
        return sb.toString();
    }

    @Nullable
    public static oz1[] r(@NonNull ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            kg8.G(3, "GalleryScanProviderHelper", "insertFaceInfoList, list is empty");
            return null;
        }
        try {
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < size; i++) {
                x2b.a aVar = new x2b.a();
                aVar.f6623a = 0;
                aVar.b = 6;
                aVar.f = new x8d((w15) arrayList.get(i), 1);
                aVar.e.put("no-notify", "1");
                arrayList2.add(new x2b(aVar));
            }
            nz1.a aVar2 = new nz1.a();
            aVar2.f6623a = 0;
            aVar2.b(arrayList2);
            return new nz1(aVar2).a();
        } catch (Exception e) {
            kg8.l("GalleryScanProviderHelper", 3, "insertFaceInfoList crash", e);
            return null;
        }
    }

    public static void s(int i, ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ContentValues contentValues = new ContentValues();
            contentValues.put("is_manual", (Integer) 1);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                qlc qlc = (qlc) it.next();
                ArrayList t = e01.i().t(qlc, false);
                if (t == null || !t.contains(Integer.valueOf(i))) {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("_data", qlc.w());
                    contentValues2.put("media_type", Integer.valueOf(qlc.G()));
                    qlc.A();
                    contentValues2.put("invalid", (Integer) 0);
                    contentValues2.put("is_recycled", Boolean.valueOf(qlc.X()));
                    contentValues2.put("scene_id", Integer.valueOf(i));
                    contentValues2.put("score", Float.valueOf(0.0f));
                    contentValues2.put("is_sync", Boolean.valueOf(qlc.Y()));
                    contentValues2.put("is_manual", (Integer) 1);
                    x2b.a aVar = new x2b.a();
                    aVar.f6623a = 0;
                    aVar.b = 10;
                    aVar.e.put("no-notify", "1");
                    aVar.f = new ts8(contentValues2, 0);
                    arrayList2.add(new x2b(aVar));
                } else {
                    arrayList3.add(f(i, qlc, contentValues));
                }
            }
            if (!arrayList2.isEmpty()) {
                nz1.a aVar2 = new nz1.a();
                aVar2.f6623a = 0;
                aVar2.b(arrayList2);
                kg8.c("GalleryScanProviderHelper", 3, new dxe(new nz1(aVar2).a(), 2));
            }
            if (!arrayList3.isEmpty()) {
                nz1.a aVar3 = new nz1.a();
                aVar3.f6623a = 0;
                aVar3.b(arrayList3);
                kg8.c("GalleryScanProviderHelper", 3, new qs5(new nz1(aVar3).a(), 1));
            }
        }
    }

    @NonNull
    public static ArrayList t(int i, @NonNull List list) {
        Throwable th;
        Cursor cursor;
        Exception e;
        ArrayList arrayList = new ArrayList();
        Cursor cursor2 = null;
        try {
            try {
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 6;
                aVar.m = new e93();
                StringBuilder sb = new StringBuilder();
                String[] strArr = new String[list.size()];
                sb.append("is_recycled");
                sb.append(" != ");
                sb.append("1");
                sb.append(" AND ");
                sb.append("media_type");
                sb.append(" = ");
                sb.append(1);
                if (list.size() > 0) {
                    sb.append(" AND ");
                    sb.append("_data");
                    sb.append(" IN ");
                    sb.append("(");
                    for (int i2 = 0; i2 < list.size(); i2++) {
                        if (i2 > 0) {
                            sb.append(", ");
                        }
                        sb.append(Constants.STRING_VALUE_UNSET);
                        strArr[i2] = (String) list.get(i2);
                    }
                    sb.append(")");
                }
                aVar.g = sb.toString();
                aVar.h = strArr;
                if (i > 0) {
                    aVar.l = String.valueOf(i);
                }
                cursor = (Cursor) j35.b.c(new ebi(aVar));
            } catch (Exception e2) {
                e = e2;
            }
            if (cursor != null) {
                try {
                } catch (Exception e3) {
                    e = e3;
                    cursor2 = cursor;
                    kg8.l("GalleryScanProviderHelper", 3, "queryFaceInfoList crash", e);
                    yfa.a(cursor2);
                    return arrayList;
                } catch (Throwable th2) {
                    th = th2;
                    yfa.a(cursor);
                    throw th;
                }
                if (cursor.getCount() != 0) {
                    arrayList.addAll(w15.a(cursor));
                    yfa.a(cursor);
                    return arrayList;
                }
            }
            yfa.a(cursor);
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            cursor = cursor2;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SSATransform
        jadx.core.utils.exceptions.JadxRuntimeException: Not initialized variable reg: 7, insn: 0x00e5: MOVE  (r11 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]), block:B:35:0x00e4
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVarsInBlock(SSATransform.java:171)
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:143)
        	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:60)
        	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:41)
        */
    @androidx.annotation.NonNull
    public static java.util.ArrayList u(
/*
[234] Method generation error in method: com.oplus.aiunit.vision.ws8.u(int, java.lang.String, int[], boolean):java.util.ArrayList, file: classes9.dex
    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r11v0 ??
    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:228)
    	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:195)
    	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:151)
    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:344)
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:271)
    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
    	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
    
*/

    /* JADX WARN: Type inference failed for: r4v1, types: [long] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.ArrayList<com.oplus.aiunit.vision.kv1> v(java.lang.String r21) {
        /*
        // Method dump skipped, instructions count: 305
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ws8.v(java.lang.String):java.util.ArrayList");
    }

    public static int w() {
        Throwable th;
        Cursor cursor;
        Exception e;
        int i = 0;
        Cursor cursor2 = null;
        try {
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 0;
            aVar.b = 20;
            aVar.h = new e93();
            aVar.f = " SELECT  MAX (group_id) FROM scan_face";
            aVar.g = null;
            cursor = (Cursor) j35.b.d(aVar.a());
        } catch (Exception e2) {
            cursor = null;
            e = e2;
        } catch (Throwable th2) {
            th = th2;
            yfa.a(cursor2);
            throw th;
        }
        if (cursor != null) {
            try {
                try {
                } catch (Exception e3) {
                    e = e3;
                    kg8.l("GalleryScanProviderHelper", 3, "queryMaxGroupIDForScanFaceTable, failed", e);
                    yfa.a(cursor);
                    kg8.w("GalleryScanProviderHelper", 3, "queryMaxGroupIDForScanFaceTable, maxGroupID: " + i);
                    return i;
                }
                if (cursor.getCount() != 0) {
                    if (cursor.moveToFirst()) {
                        i = cursor.getInt(0);
                    }
                    yfa.a(cursor);
                    kg8.w("GalleryScanProviderHelper", 3, "queryMaxGroupIDForScanFaceTable, maxGroupID: " + i);
                    return i;
                }
            } catch (Throwable th3) {
                th = th3;
                cursor2 = cursor;
                yfa.a(cursor2);
                throw th;
            }
        }
        yfa.a(cursor);
        return 0;
    }

    public static int x(int i, ArrayList arrayList) {
        int i2 = 0;
        if (arrayList.isEmpty()) {
            kg8.K("GalleryScanProviderHelper", "removeFromLabel, mediaIds is empty!", null);
            return 0;
        }
        int size = arrayList.size();
        kg8.e("GalleryScanProviderHelper", "removeFromLabel, mediaIds.size: " + size, null);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ContentValues contentValues = new ContentValues();
        contentValues.put("is_manual", (Integer) 1);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            qlc qlc = (qlc) it.next();
            arrayList2.add(f(i, qlc, contentValues));
            arrayList3.add(qlc.w());
        }
        try {
            nz1.a aVar = new nz1.a();
            aVar.f6623a = 0;
            aVar.b(arrayList2);
            oz1[] a2 = new nz1(aVar).a();
            if (i == zhb.f()) {
                s(i, p(arrayList, a2));
            }
            if (!arrayList3.isEmpty()) {
                u7n.b(null, 10, 0);
            }
            i2 = a2.length;
            kg8.e("GalleryScanProviderHelper", "removeFromLabel, result: " + i2, null);
        } catch (Exception e) {
            kg8.k(e);
        }
        BuildersKt.launch(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new Function2(arrayList3, i) { // from class: com.oplus.aiunit.vision.rs8

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ ArrayList f9598a;
            public final /* synthetic */ int b;

            {
                this.f9598a = r1;
                this.b = r2;
            }

            /* JADX WARNING: Removed duplicated region for block: B:59:0x01ae  */
            /* JADX WARNING: Removed duplicated region for block: B:62:0x01c9  */
            /* JADX WARNING: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
            @Override // kotlin.jvm.functions.Function2
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object invoke(java.lang.Object r21, java.lang.Object r22) {
                /*
                // Method dump skipped, instructions count: 480
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rs8.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
            }
        });
        return i2;
    }

    public static void y(String str) {
        Throwable th;
        Cursor cursor;
        Cursor cursor2;
        Exception e;
        try {
            cursor2 = null;
            kg8.e("GalleryScanProviderHelper", "updateAbortFile, fileName: ".concat(str), null);
            try {
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 12;
                aVar.f = new String[]{"abort_count"};
                aVar.g = "file_name = ? ";
                aVar.h = new String[]{str};
                aVar.m = new e93();
                cursor = (Cursor) j35.b.c(new ebi(aVar));
                if (cursor != null) {
                    try {
                        if (cursor.moveToFirst()) {
                            h6n.a aVar2 = new h6n.a();
                            aVar2.f6623a = 0;
                            aVar2.b = 12;
                            aVar2.g = "file_name = ? ";
                            aVar2.h = new String[]{str};
                            aVar2.f = new s7a(cursor.getInt(0) + 1) { // from class: com.oplus.aiunit.vision.ss8

                                /* renamed from: a  reason: collision with root package name */
                                public final /* synthetic */ int f10056a;

                                {
                                    this.f10056a = r1;
                                }

                                @Override // com.oplus.aiunit.vision.s7a
                                public final Object convert(Object obj) {
                                    Void r2 = (Void) obj;
                                    ContentValues contentValues = new ContentValues();
                                    contentValues.put("abort_count", Integer.valueOf(this.f10056a));
                                    return contentValues;
                                }
                            };
                            new h6n(aVar2).a();
                            yfa.a(cursor);
                        }
                    } catch (Exception e2) {
                        e = e2;
                        cursor2 = cursor;
                        kg8.k(e);
                        yfa.a(cursor2);
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        yfa.a(cursor);
                        throw th;
                    }
                }
                x2b.a aVar3 = new x2b.a();
                aVar3.f6623a = 0;
                aVar3.b = 12;
                aVar3.f = new s7a(str, 1) { // from class: com.oplus.aiunit.vision.v8d

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ int f11138a;
                    public final /* synthetic */ Object b;

                    {
                        this.f11138a = r2;
                        this.b = r1;
                    }

                    @Override // com.oplus.aiunit.vision.s7a
                    public final Object convert(Object obj) {
                        int i = this.f11138a;
                        Object obj2 = this.b;
                        switch (i) {
                            case 0:
                                zj1 zj1 = (zj1) obj2;
                                Void r3 = (Void) obj;
                                ContentValues b2 = zj1.b(zj1);
                                b2.put("_data", zj1.n);
                                return b2;
                            default:
                                Void r32 = (Void) obj;
                                ContentValues contentValues = new ContentValues();
                                contentValues.put("abort_count", (Integer) 1);
                                contentValues.put("file_name", (String) obj2);
                                return contentValues;
                        }
                    }
                };
                new x2b(aVar3).a();
                yfa.a(cursor);
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Throwable th3) {
            th = th3;
            cursor = cursor2;
        }
    }

    public static void z(@NonNull List<w15> list) {
        if (list.isEmpty()) {
            kg8.G(3, "GalleryScanProviderHelper", "updateFaceInfoList, list is empty");
            return;
        }
        int size = list.size();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < size; i++) {
            w15 w15 = list.get(i);
            h6n.a aVar = new h6n.a();
            aVar.f6623a = 0;
            aVar.b = 6;
            aVar.e.put("no-notify", "1");
            aVar.f = new nml(w15, 3);
            aVar.g = "_id = ? ";
            aVar.h = new String[]{String.valueOf(w15.f12357a)};
            arrayList.add(new h6n(aVar));
        }
        try {
            nz1.a aVar2 = new nz1.a();
            aVar2.f6623a = 0;
            aVar2.b(arrayList);
            new nz1(aVar2).a();
            u7n.b(null, 6, 0);
        } catch (Exception e) {
            kg8.l("GalleryScanProviderHelper", 3, "updateFaceInfoList crash", e);
        }
    }
}
