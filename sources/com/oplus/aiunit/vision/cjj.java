package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gfi;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.framework.datatmp.R$array;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: SearchDBHelper.java */
/* loaded from: classes8.dex */
public final class cjj {

    /* renamed from: a  reason: collision with root package name */
    public static final String f2821a = m65.m("scan_label") + " AND is_recycled = 0  AND is_manual = 0 ";
    public static final String[] b = {"external_multi"};
    public static final String[] c = {"external_multi", "/storage/emulated/999", "/storage/emulated/999", "external_multi"};

    static {
        String str = OplusEnvironment.f14065a;
    }

    public static void a(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList2.isEmpty()) {
            kg8.b("SearchDBHelper", 3, "addList is null. no need to add!");
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList3.add(Integer.valueOf(((jlc) it.next()).b));
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            jlc jlc = (jlc) it2.next();
            if (!arrayList3.contains(Integer.valueOf(jlc.b))) {
                arrayList4.add(jlc);
                arrayList3.add(Integer.valueOf(jlc.b));
            }
        }
        arrayList.addAll(arrayList4);
    }

    public static HashMap b(String str, String str2, boolean z) {
        Throwable th;
        Cursor cursor;
        Exception e;
        String str3;
        fue fue;
        HashMap hashMap = new HashMap();
        Cursor cursor2 = null;
        try {
            try {
                HashMap hashMap2 = new HashMap();
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 0;
                aVar.f = qwb.h0();
                aVar.g = str;
                aVar.k = " CASE  WHEN (datetaken IS NOT NULL AND datetaken > 0 ) THEN datetaken ELSE date_modified * 1000 END DESC, local_media._id DESC";
                aVar.m = new wlc();
                for (qlc qlc : (List) new ebi(aVar).a()) {
                    hashMap2.put(Long.valueOf((long) qlc.F()), qlc);
                }
                ebi.a aVar2 = new ebi.a();
                aVar2.f6623a = 0;
                aVar2.b = 8;
                aVar2.f = (String[]) co7.y0.clone();
                aVar2.g = str2;
                Pattern pattern = m65.f7057a;
                if (z) {
                    str3 = "datetaken ASC, media_id ASC, is_chosen ASC, best_score ASC";
                } else {
                    str3 = "datetaken DESC, media_id DESC, is_chosen DESC, best_score DESC";
                }
                aVar2.k = str3;
                aVar2.m = new e93();
                cursor = (Cursor) j35.b.c(new ebi(aVar2));
                if (cursor != null) {
                    try {
                        int columnIndex = cursor.getColumnIndex("_id");
                        int columnIndex2 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
                        int columnIndex3 = cursor.getColumnIndex("media_type");
                        while (cursor.moveToNext()) {
                            if (((qlc) hashMap2.get(Long.valueOf(cursor.getLong(columnIndex2)))) != null) {
                                long j = cursor.getLong(columnIndex);
                                if (cursor.getInt(columnIndex3) == 3) {
                                    fue = v1l.g;
                                } else {
                                    fue = v1l.f;
                                }
                                hashMap.put(Long.valueOf(j), (co7) qwb.j0(fue.d(j), cursor));
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        cursor2 = cursor;
                        kg8.l("SearchDBHelper", 3, "createFaceImagesMap, fail :", e);
                        yfa.a(cursor2);
                        return hashMap;
                    } catch (Throwable th2) {
                        th = th2;
                        yfa.a(cursor);
                        throw th;
                    }
                }
                yfa.a(cursor);
            } catch (Exception e3) {
                e = e3;
            }
            return hashMap;
        } catch (Throwable th3) {
            th = th3;
            cursor = cursor2;
        }
    }

    public static HashMap c(Context context, String str) {
        Object th;
        Cursor cursor;
        StringBuilder a2 = yxh.a("_id IN (", str, ")");
        HashMap hashMap = new HashMap();
        try {
            cursor = context.getContentResolver().query(MediaStore.Files.getContentUri("external"), new String[]{"_data", "_id"}, a2.toString(), null, "datetaken DESC, _id DESC");
            try {
            } catch (Throwable th2) {
                th = th2;
                try {
                    kg8.l("SearchDBHelper", 3, " getCoverDataFromMediaId, Throwable is " + th, null);
                    return hashMap;
                } finally {
                    yfa.a(cursor);
                }
            }
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
        }
        if (cursor == null) {
            kg8.l("SearchDBHelper", 3, "getCoverDataFromMediaId, mediaCursor is null", null);
            return null;
        }
        int columnIndex = cursor.getColumnIndex("_data");
        int columnIndex2 = cursor.getColumnIndex("_id");
        while (cursor.moveToNext()) {
            hashMap.put(Long.valueOf(cursor.getLong(columnIndex2)), cursor.getString(columnIndex));
        }
        return hashMap;
    }

    public static String d(Context context, String str) {
        Throwable th;
        Cursor cursor;
        Exception e;
        String str2 = null;
        str2 = null;
        str2 = null;
        Cursor cursor2 = null;
        try {
            cursor = context.getContentResolver().query(Uri.parse("content://com.oplus.gallery.searchpage.provider.searchsuggestionprovider/suggestions"), null, amj.U, new String[]{str}, null);
            if (cursor != null) {
                try {
                    try {
                        if (cursor.moveToFirst()) {
                            str2 = cursor.getString(cursor.getColumnIndexOrThrow(amj.o0));
                        }
                    } catch (Exception e2) {
                        e = e2;
                        kg8.l("SearchDBHelper", 3, "getMediaIdList: run: query fail.", e);
                        yfa.a(cursor);
                        return str2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor2 = cursor;
                    yfa.a(cursor2);
                    throw th;
                }
            }
        } catch (Exception e3) {
            e = e3;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            yfa.a(cursor2);
            throw th;
        }
        yfa.a(cursor);
        return str2;
    }

    @Nullable
    public static ArrayList e(@NonNull String str) {
        ArrayList m = m(str);
        if (m == null || m.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = m.iterator();
        while (it.hasNext()) {
            List list = (List) zhb.b.get(Integer.valueOf(((Integer) it.next()).intValue()));
            if (list != null && !list.isEmpty()) {
                arrayList.add((String) list.get(0));
            }
        }
        return arrayList;
    }

    public static qlc f(long j, boolean z) {
        System.currentTimeMillis();
        qlc i = fwb.i(uvb.q0.d(j), z, false);
        if (i == null) {
            return fwb.i(lxb.n0.d(j), z, false);
        }
        return i;
    }

    public static ArrayList g(int i, String str, String str2) {
        Object th;
        Cursor cursor;
        qwb qwb;
        if (str2 == null) {
            return null;
        }
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" IN (");
        sb.append(str2);
        sb.append(")");
        try {
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.f = qwb.h0();
            aVar.l = "0," + i;
            aVar.g = sb.toString();
            aVar.k = "datetaken DESC, _id DESC";
            aVar.m = new e93();
            cursor = (Cursor) j35.b.c(new ebi(aVar));
            try {
            } catch (Throwable th2) {
                th = th2;
                try {
                    kg8.l("SearchDBHelper", 3, "getMediaItemListFromMediaIdList, Throwable is " + th, null);
                    yfa.a(cursor);
                    kg8.w("SearchDBHelper", 3, "getMediaItemListFromMediaIdList, cost time is " + (System.currentTimeMillis() - currentTimeMillis));
                    return arrayList;
                } finally {
                    yfa.a(cursor);
                }
            }
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
        }
        if (cursor == null) {
            kg8.b("SearchDBHelper", 3, "getMediaItemListFromMediaIdList, mediaCursor is null");
            return arrayList;
        }
        int columnIndex = cursor.getColumnIndex("media_type");
        int columnIndex2 = cursor.getColumnIndex("_id");
        while (cursor.moveToNext()) {
            int i2 = cursor.getInt(columnIndex);
            int i3 = cursor.getInt(columnIndex2);
            if (i2 == 1) {
                qwb = qwb.j0(uvb.q0.c(i3), cursor);
            } else if (i2 == 3) {
                qwb = qwb.j0(lxb.n0.c(i3), cursor);
            } else {
                qwb = null;
            }
            if (qwb != null) {
                arrayList.add(qwb);
            }
        }
        yfa.a(cursor);
        kg8.w("SearchDBHelper", 3, "getMediaItemListFromMediaIdList, cost time is " + (System.currentTimeMillis() - currentTimeMillis));
        return arrayList;
    }

    public static String h() {
        StringBuffer stringBuffer = new StringBuffer("((cshot_id = 0 ) OR _id IN ( SELECT local_media._id FROM local_media WHERE (cshot_id != 0 ) GROUP BY cshot_id HAVING _data =  MIN (_data))) AND media_type IN (1, 3) AND ");
        Pattern pattern = m65.f7057a;
        stringBuffer.append("date_modified >= " + ((System.currentTimeMillis() - 2592000000L) / 1000));
        return stringBuffer.toString();
    }

    public static StringBuilder i(String str, String str2, String str3) {
        String str4;
        String str5 = "scene_id = " + zhb.f();
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT ");
        sb.append(str);
        sb.append(" FROM ( SELECT ");
        sb.append(str2);
        sb.append(" FROM scan_label INNER JOIN local_media ON local_media._data = scan_label._data WHERE ");
        sb.append(str5);
        sb.append(" AND ");
        ydo.a(sb, f2821a, str3, " UNION  SELECT ", str2);
        sb.append(" FROM local_media WHERE ");
        List<Integer> d = eg2.d();
        if (!d.isEmpty()) {
            str4 = m65.E("bucket_id", d);
        } else {
            str4 = " 1  = 1 ";
        }
        sb.append(str4);
        sb.append(" AND ");
        sb.append(m65.m("local_media"));
        sb.append(" AND is_trashed = 0  AND _id NOT IN ( SELECT local_media._id FROM scan_label INNER JOIN local_media ON local_media._data = scan_label._data AND ");
        sb.append(str5);
        mu4.c(sb, " AND is_manual = 1 )", str3, ")");
        return sb;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x00c8, code lost:
        if (r2 != null) goto L_0x00ca;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.ArrayList j(int r12, android.content.Context r13) {
        /*
            java.lang.String r0 = "queryMediaIdEntryByLabel, query cost time:"
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.lang.String r2 = "scene_id = "
            java.lang.String r3 = " AND "
            java.lang.StringBuilder r2 = com.oplus.aiunit.vision.be8.a(r2, r12, r3)
            java.lang.String r3 = com.oplus.aiunit.vision.cjj.f2821a
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "SELECT local_media._id, media_id, datetaken, scan_label.media_type FROM scan_label INNER JOIN local_media ON local_media._data=scan_label._data WHERE "
            java.lang.StringBuilder r2 = com.oplus.aiunit.vision.hbd.b(r3, r2)
            com.oplus.aiunit.vision.gfi$a r3 = new com.oplus.aiunit.vision.gfi$a
            r3.<init>()
            r4 = 0
            r3.f6623a = r4
            r4 = 20
            r3.b = r4
            com.oplus.aiunit.vision.e93 r4 = new com.oplus.aiunit.vision.e93
            r4.<init>()
            r3.h = r4
            java.lang.String r4 = r2.toString()
            r3.f = r4
            r4 = 0
            r3.g = r4
            com.oplus.aiunit.vision.gfi r5 = new com.oplus.aiunit.vision.gfi
            r5.<init>(r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r6 = "queryMediaIdEntryByLabel whereClause:"
            r3.<init>(r6)
            java.lang.String r2 = r2.toString()
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            java.lang.String r3 = "SearchDBHelper"
            r6 = 3
            com.oplus.aiunit.vision.kg8.b(r3, r6, r2)
            long r7 = java.lang.System.currentTimeMillis()
            com.oplus.aiunit.vision.j35 r2 = com.oplus.aiunit.vision.j35.b     // Catch: Exception -> 0x00da
            java.lang.Object r2 = r2.d(r5)     // Catch: Exception -> 0x00da
            android.database.Cursor r2 = (android.database.Cursor) r2     // Catch: Exception -> 0x00da
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: all -> 0x00ce
            r5.<init>(r0)     // Catch: all -> 0x00ce
            long r9 = java.lang.System.currentTimeMillis()     // Catch: all -> 0x00ce
            long r9 = r9 - r7
            r5.append(r9)     // Catch: all -> 0x00ce
            java.lang.String r0 = r5.toString()     // Catch: all -> 0x00ce
            com.oplus.aiunit.vision.kg8.b(r3, r6, r0)     // Catch: all -> 0x00ce
            if (r2 == 0) goto L_0x00c2
            int r0 = r2.getCount()     // Catch: all -> 0x00ce
            if (r0 != 0) goto L_0x0083
            goto L_0x00c2
        L_0x0083:
            java.lang.String r0 = "_id"
            int r0 = r2.getColumnIndex(r0)     // Catch: all -> 0x00ce
            java.lang.String r5 = "media_id"
            int r5 = r2.getColumnIndex(r5)     // Catch: all -> 0x00ce
            java.lang.String r7 = "datetaken"
            int r7 = r2.getColumnIndex(r7)     // Catch: all -> 0x00ce
            java.lang.String r8 = "media_type"
            int r8 = r2.getColumnIndex(r8)     // Catch: all -> 0x00ce
        L_0x009b:
            boolean r9 = r2.moveToNext()     // Catch: all -> 0x00ce
            if (r9 == 0) goto L_0x00ca
            com.oplus.aiunit.vision.jlc r9 = new com.oplus.aiunit.vision.jlc     // Catch: all -> 0x00ce
            r9.<init>()     // Catch: all -> 0x00ce
            int r10 = r2.getInt(r0)     // Catch: all -> 0x00ce
            r9.b = r10     // Catch: all -> 0x00ce
            int r10 = r2.getInt(r5)     // Catch: all -> 0x00ce
            r9.f5943a = r10     // Catch: all -> 0x00ce
            long r10 = r2.getLong(r7)     // Catch: all -> 0x00ce
            r9.d = r10     // Catch: all -> 0x00ce
            int r10 = r2.getInt(r8)     // Catch: all -> 0x00ce
            r9.c = r10     // Catch: all -> 0x00ce
            r1.add(r9)     // Catch: all -> 0x00ce
            goto L_0x009b
        L_0x00c2:
            java.lang.String r0 = "queryMediaIdEntryByLabel, cursor is null!"
            com.oplus.aiunit.vision.kg8.b(r3, r6, r0)     // Catch: all -> 0x00ce
            if (r2 == 0) goto L_0x00e1
        L_0x00ca:
            r2.close()     // Catch: Exception -> 0x00da
            goto L_0x00e1
        L_0x00ce:
            r0 = move-exception
            if (r2 == 0) goto L_0x00d9
            r2.close()     // Catch: all -> 0x00d5
            goto L_0x00d9
        L_0x00d5:
            r2 = move-exception
            r0.addSuppressed(r2)     // Catch: Exception -> 0x00da
        L_0x00d9:
            throw r0     // Catch: Exception -> 0x00da
        L_0x00da:
            r0 = move-exception
            java.lang.String r2 = "queryMediaIdEntryByLabel Exception:"
            com.oplus.aiunit.vision.kg8.l(r3, r6, r2, r0)
        L_0x00e1:
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L_0x00e8
            return r4
        L_0x00e8:
            int r0 = com.oplus.aiunit.vision.zhb.g()
            if (r12 != r0) goto L_0x00f5
            java.util.ArrayList r13 = o(r13)
            p(r1, r13)
        L_0x00f5:
            int r13 = com.oplus.aiunit.vision.zhb.f()
            if (r12 != r13) goto L_0x0102
            java.util.ArrayList r12 = n()
            a(r1, r12)
        L_0x0102:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cjj.j(int, android.content.Context):java.util.ArrayList");
    }

    public static ArrayList k(Context context, Integer[] numArr) {
        String str;
        if (numArr == null || numArr.length == 0) {
            return null;
        }
        int g = zhb.g();
        int f = zhb.f();
        int length = numArr.length;
        boolean z = false;
        boolean z2 = false;
        for (int i = 0; i < length; i++) {
            if (numArr[i].intValue() == g) {
                z = true;
            } else if (numArr[i].intValue() == f) {
                z2 = true;
            }
        }
        int length2 = numArr.length;
        String str2 = f2821a;
        if (length2 == 1) {
            str = "scene_id = " + numArr[0] + " AND " + str2;
        } else {
            StringBuilder sb = new StringBuilder("(");
            for (int i2 = 0; i2 < numArr.length; i2++) {
                sb.append("scene_id=" + numArr[i2]);
                if (i2 < numArr.length - 1) {
                    sb.append(" OR ");
                }
            }
            sb.append(") AND " + str2);
            str = sb.toString();
        }
        ArrayList arrayList = new ArrayList();
        StringBuilder b2 = hbd.b("SELECT DISTINCT media_id, local_media._id, local_media.media_type, datetaken FROM scan_label INNER JOIN local_media ON local_media._data=scan_label._data WHERE ", str);
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.h = new e93();
        aVar.f = b2.toString();
        aVar.g = null;
        gfi gfi = new gfi(aVar);
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Cursor cursor = (Cursor) j35.b.d(gfi);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("queryMediaIdByLabels, query cost time:");
            kg8 kg8 = kg8.f6299a;
            sb2.append(System.currentTimeMillis() - currentTimeMillis);
            kg8.b("SearchDBHelper", 3, sb2.toString());
            if (cursor != null && cursor.getCount() > 0) {
                int columnIndex = cursor.getColumnIndex("_id");
                int columnIndex2 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
                int columnIndex3 = cursor.getColumnIndex("datetaken");
                int columnIndex4 = cursor.getColumnIndex("media_type");
                while (cursor.moveToNext()) {
                    jlc jlc = new jlc();
                    jlc.b = cursor.getInt(columnIndex);
                    jlc.f5943a = cursor.getInt(columnIndex2);
                    jlc.d = cursor.getLong(columnIndex3);
                    jlc.c = cursor.getInt(columnIndex4);
                    arrayList.add(jlc);
                }
            }
            if (cursor != null) {
                cursor.close();
            }
        } catch (Exception e) {
            kg8.l("SearchDBHelper", 3, "queryMediaIdByLabels Exception:", e);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        if (z && !z2) {
            p(arrayList, o(context));
        }
        if (z2) {
            a(arrayList, n());
        }
        return arrayList;
    }

    public static ArrayList l(Integer[] numArr) {
        Cursor cursor;
        ArrayList arrayList = new ArrayList();
        String[] strArr = {"scene_id"};
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < numArr.length; i++) {
            sb.append("scene_id=" + numArr[i]);
            if (i < numArr.length - 1) {
                sb.append(" OR ");
            }
        }
        sb.append(") AND (" + f2821a);
        String sb2 = sb.toString();
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 10;
        aVar.f = strArr;
        aVar.g = sb2;
        aVar.m = new e93();
        try {
            cursor = (Cursor) j35.b.c(new ebi(aVar));
        } catch (Exception e) {
            kg8.l("SearchDBHelper", 3, "queryLabelIdByLabels Exception:", e);
        }
        if (cursor == null || cursor.getCount() <= 0) {
            if (cursor != null) {
                cursor.close();
            }
            return arrayList;
        }
        while (cursor.moveToNext()) {
            arrayList.add(Integer.valueOf(cursor.getInt(0)));
        }
        cursor.close();
        return arrayList;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:23:0x0085 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.ArrayList m(java.lang.String r6) {
        /*
            java.lang.String r0 = "scene_id"
            java.lang.String r1 = "SearchDBHelper"
            r2 = 3
            r3 = 0
            boolean r4 = android.text.TextUtils.isEmpty(r6)     // Catch: Exception -> 0x0087, all -> 0x0085
            if (r4 == 0) goto L_0x000e
            return r3
        L_0x000e:
            com.oplus.aiunit.vision.ebi$a r4 = new com.oplus.aiunit.vision.ebi$a     // Catch: Exception -> 0x0087, all -> 0x0085
            r4.<init>()     // Catch: Exception -> 0x0087, all -> 0x0085
            r5 = 0
            r4.f6623a = r5     // Catch: Exception -> 0x0087, all -> 0x0085
            r5 = 10
            r4.b = r5     // Catch: Exception -> 0x0087, all -> 0x0085
            java.lang.String[] r5 = new java.lang.String[]{r0}     // Catch: Exception -> 0x0087, all -> 0x0085
            r4.f = r5     // Catch: Exception -> 0x0087, all -> 0x0085
            java.lang.String r5 = "_data = ?"
            r4.g = r5     // Catch: Exception -> 0x0087, all -> 0x0085
            java.lang.String[] r6 = new java.lang.String[]{r6}     // Catch: Exception -> 0x0087, all -> 0x0085
            r4.h = r6     // Catch: Exception -> 0x0087, all -> 0x0085
            com.oplus.aiunit.vision.e93 r6 = new com.oplus.aiunit.vision.e93     // Catch: Exception -> 0x0087, all -> 0x0085
            r6.<init>()     // Catch: Exception -> 0x0087, all -> 0x0085
            r4.m = r6     // Catch: Exception -> 0x0087, all -> 0x0085
            com.oplus.aiunit.vision.ebi r6 = new com.oplus.aiunit.vision.ebi     // Catch: Exception -> 0x0087, all -> 0x0085
            r6.<init>(r4)     // Catch: Exception -> 0x0087, all -> 0x0085
            java.lang.Object r6 = r6.a()     // Catch: Exception -> 0x0087, all -> 0x0085
            android.database.Cursor r6 = (android.database.Cursor) r6     // Catch: Exception -> 0x0087, all -> 0x0085
            if (r6 == 0) goto L_0x00a2
            int r4 = r6.getCount()     // Catch: Exception -> 0x0083, all -> 0x00a6
            if (r4 <= 0) goto L_0x00a2
            int r0 = r6.getColumnIndex(r0)     // Catch: Exception -> 0x0083, all -> 0x00a6
            r4 = -1
            if (r0 != r4) goto L_0x0054
            java.lang.String r0 = "[queryLabelsByFilePath]:idIndex == -1"
            com.oplus.aiunit.vision.kg8.b(r1, r2, r0)     // Catch: Exception -> 0x0083, all -> 0x00a6
            com.oplus.aiunit.vision.yfa.a(r6)
            return r3
        L_0x0054:
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: Exception -> 0x0083, all -> 0x00a6
            r4.<init>()     // Catch: Exception -> 0x0083, all -> 0x00a6
        L_0x0059:
            boolean r5 = r6.moveToNext()     // Catch: Exception -> 0x0083, all -> 0x00a6
            if (r5 == 0) goto L_0x006b
            int r5 = r6.getInt(r0)     // Catch: Exception -> 0x0083, all -> 0x00a6
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: Exception -> 0x0083, all -> 0x00a6
            r4.add(r5)     // Catch: Exception -> 0x0083, all -> 0x00a6
            goto L_0x0059
        L_0x006b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: Exception -> 0x0083, all -> 0x00a6
            r0.<init>()     // Catch: Exception -> 0x0083, all -> 0x00a6
            java.lang.String r5 = "[queryLabelsByFilePath]:sceneIds->"
            r0.append(r5)     // Catch: Exception -> 0x0083, all -> 0x00a6
            r0.append(r4)     // Catch: Exception -> 0x0083, all -> 0x00a6
            java.lang.String r0 = r0.toString()     // Catch: Exception -> 0x0083, all -> 0x00a6
            com.oplus.aiunit.vision.kg8.b(r1, r2, r0)     // Catch: Exception -> 0x0083, all -> 0x00a6
            com.oplus.aiunit.vision.yfa.a(r6)
            return r4
        L_0x0083:
            r0 = move-exception
            goto L_0x008a
        L_0x0085:
            r6 = move-exception
            goto L_0x00a9
        L_0x0087:
            r6 = move-exception
            r0 = r6
            r6 = r3
        L_0x008a:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: all -> 0x00a6
            r4.<init>()     // Catch: all -> 0x00a6
            java.lang.String r5 = "[queryLabelsByFilePath], err:"
            r4.append(r5)     // Catch: all -> 0x00a6
            java.lang.String r0 = r0.getMessage()     // Catch: all -> 0x00a6
            r4.append(r0)     // Catch: all -> 0x00a6
            java.lang.String r0 = r4.toString()     // Catch: all -> 0x00a6
            com.oplus.aiunit.vision.kg8.l(r1, r2, r0, r3)     // Catch: all -> 0x00a6
        L_0x00a2:
            com.oplus.aiunit.vision.yfa.a(r6)
            return r3
        L_0x00a6:
            r0 = move-exception
            r3 = r6
            r6 = r0
        L_0x00a9:
            com.oplus.aiunit.vision.yfa.a(r3)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cjj.m(java.lang.String):java.util.ArrayList");
    }

    public static ArrayList n() {
        ArrayList arrayList = new ArrayList();
        List<Integer> d = eg2.d();
        StringBuilder a2 = wdo.a("bucket_id IN (");
        for (Integer num : d) {
            a2.append(num);
            a2.append(",");
        }
        if (d.size() > 0) {
            k35.b(a2, -1);
        }
        a2.append(")");
        String[] strArr = {"_id", GalleryOpenProvider.COLUMN_MEDIA_ID, "datetaken", "media_type"};
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = strArr;
        aVar.g = a2.toString();
        aVar.h = null;
        aVar.k = "datetaken DESC";
        aVar.m = new e93();
        ebi ebi = new ebi(aVar);
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Cursor cursor = (Cursor) j35.b.c(ebi);
            if (bi8.d0()) {
                StringBuilder sb = new StringBuilder();
                sb.append("queryScreenShotsFromMediaDB queryTime:");
                kg8 kg8 = kg8.f6299a;
                sb.append(System.currentTimeMillis() - currentTimeMillis);
                kg8.E("SearchDBHelper", sb.toString());
            }
            if (cursor != null && cursor.getCount() > 0) {
                int columnIndex = cursor.getColumnIndex("_id");
                int columnIndex2 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
                int columnIndex3 = cursor.getColumnIndex("datetaken");
                int columnIndex4 = cursor.getColumnIndex("media_type");
                long currentTimeMillis2 = System.currentTimeMillis();
                while (cursor.moveToNext()) {
                    jlc jlc = new jlc();
                    jlc.b = cursor.getInt(columnIndex);
                    jlc.f5943a = cursor.getInt(columnIndex2);
                    jlc.d = cursor.getLong(columnIndex3);
                    jlc.c = cursor.getInt(columnIndex4);
                    arrayList.add(jlc);
                }
                if (bi8.d0()) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("queryScreenShotsFromMediaDB whileTime:");
                    kg8 kg82 = kg8.f6299a;
                    sb2.append(System.currentTimeMillis() - currentTimeMillis2);
                    kg8.E("SearchDBHelper", sb2.toString());
                }
            }
            if (cursor != null) {
                cursor.close();
            }
        } catch (Exception e) {
            kg8.l("SearchDBHelper", 3, "queryScreenShotsFromMediaDB Exception:", e);
        }
        return arrayList;
    }

    public static ArrayList o(Context context) {
        String str;
        Cursor cursor;
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder("(scene_id = ");
        sb.append(zhb.f());
        sb.append(" OR ");
        String[] stringArray = context.getResources().getStringArray(R$array.model_srceenshots_folders);
        if (stringArray == null) {
            kg8.e("SearchDBHelper", "getScreenShotsPath, folder is empty!", null);
            str = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (String str2 : stringArray) {
                if (str2 != null && !arrayList2.contains(str2)) {
                    arrayList2.add(str2);
                }
            }
            String[] a2 = OplusEnvironment.a();
            StringBuffer stringBuffer = new StringBuffer();
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                for (String str3 : a2) {
                    stringBuffer.append("scan_label._data LIKE '");
                    stringBuffer.append(str3 + "/" + ((String) arrayList2.get(i)) + "/%");
                    stringBuffer.append("' OR ");
                }
            }
            int lastIndexOf = stringBuffer.lastIndexOf("OR");
            if (lastIndexOf != -1) {
                stringBuffer.delete(lastIndexOf, stringBuffer.length());
            }
            str = stringBuffer.toString();
        }
        sb.append(str);
        sb.append(") AND ");
        sb.append(f2821a);
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.h = new e93();
        aVar.f = "SELECT _id, media_id, local_media.media_type, datetaken FROM scan_label INNER JOIN local_media ON local_media._data=scan_label._data WHERE " + ((CharSequence) sb);
        aVar.g = null;
        try {
            cursor = (Cursor) j35.b.d(new gfi(aVar));
        } catch (Exception e) {
            kg8.l("SearchDBHelper", 3, "queryScreenShotsFromMediaLabel Exception:", e);
        }
        if (!(cursor == null || cursor.getCount() == 0)) {
            int columnIndex = cursor.getColumnIndex("_id");
            int columnIndex2 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
            int columnIndex3 = cursor.getColumnIndex("datetaken");
            int columnIndex4 = cursor.getColumnIndex("media_type");
            while (cursor.moveToNext()) {
                jlc jlc = new jlc();
                jlc.f5943a = cursor.getInt(columnIndex2);
                jlc.b = cursor.getInt(columnIndex);
                jlc.d = cursor.getLong(columnIndex3);
                jlc.c = cursor.getInt(columnIndex4);
                arrayList.add(jlc);
            }
            cursor.close();
            return arrayList;
        }
        kg8.b("SearchDBHelper", 3, "queryScreenShotsFromMediaLabel, cursor is null!");
        if (cursor != null) {
            cursor.close();
        }
        return arrayList;
    }

    public static void p(ArrayList arrayList, ArrayList arrayList2) {
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(Integer.valueOf(((jlc) it.next()).b));
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            jlc jlc = (jlc) it2.next();
            if (arrayList3.contains(Integer.valueOf(jlc.b))) {
                arrayList4.add(jlc);
            }
        }
        arrayList.removeAll(arrayList4);
    }
}
