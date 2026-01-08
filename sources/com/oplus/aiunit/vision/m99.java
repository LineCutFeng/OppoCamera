package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.database.Cursor;
import android.util.Pair;
import androidx.webkit.ProxyConfig;
import com.google.common.net.HttpHeaders;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gfi;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.StringJoiner;
import java.util.regex.Pattern;

/* compiled from: GroupHelper.java */
/* loaded from: classes8.dex */
public final class m99 {

    /* renamed from: a  reason: collision with root package name */
    public static final String f7089a;
    public static final String b;
    public static final String[] c = {"group_id", "group_name", "group_visible", "num_all_faces", "num_image_faces", "num_video_faces"};
    public static final String[] d = {"group_id", "group_name", "num_all_faces", "num_image_faces", "num_video_faces"};
    public static boolean e = false;

    /* compiled from: GroupHelper.java */
    /* loaded from: classes8.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final long f7090a;
        public final String b;
        public final int c;
        public final int d;
        public final int e;
        public final String f;

        public a(long j, String str, int i, String str2, int i2, int i3) {
            this.f7090a = j;
            Pattern pattern = jyl.f6094a;
            this.b = str == null ? "" : str;
            this.c = i;
            this.f = str2;
            this.d = i2;
            this.e = i3;
        }
    }

    static {
        String str = m65.m("scan_face") + " AND is_recycled != 1  AND no_face != 1  AND group_id > 2";
        f7089a = str;
        b = lda.b("group_id =?  AND ", str);
    }

    @SuppressLint({HttpHeaders.RANGE})
    public static Pair<Integer, Integer> a(long j) {
        Throwable th;
        int i;
        int i2;
        Exception e2;
        Cursor cursor;
        try {
            kg8.d("GroupHelper", "[getCoverCountByGroupId] groupId = " + j);
            int i3 = -1;
            Cursor cursor2 = null;
            try {
                String[] strArr = {"_id"};
                String[] strArr2 = {String.valueOf(j)};
                String str = "best_score";
                if (e) {
                    str = "face_cover_score";
                }
                String str2 = "is_chosen DESC, is_default_cover DESC, " + str + " DESC";
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 6;
                aVar.f = strArr;
                aVar.g = b;
                aVar.h = strArr2;
                aVar.i = "_data";
                aVar.k = str2;
                aVar.m = new e93();
                cursor = (Cursor) j35.b.c(aVar.b());
            } catch (Exception e3) {
                e2 = e3;
            }
            if (cursor != null) {
                try {
                    try {
                    } catch (Exception e4) {
                        e2 = e4;
                        cursor2 = cursor;
                        i2 = -1;
                        kg8.o("GroupHelper", "getCoverCountByGroupId Exception:", e2);
                        yfa.a(cursor2);
                        i = i2;
                        return new Pair<>(Integer.valueOf(i3), Integer.valueOf(i));
                    }
                    if (cursor.moveToNext()) {
                        int i4 = cursor.getInt(cursor.getColumnIndex("_id"));
                        try {
                            i3 = cursor.getCount();
                            kg8.d("GroupHelper", "[getCoverCountByGroupId] coverId = " + i4 + ", faceCount = " + i3 + ", groupId = " + j);
                            i = i3;
                            i3 = i4;
                            yfa.a(cursor);
                        } catch (Exception e5) {
                            e2 = e5;
                            cursor2 = cursor;
                            i2 = i3;
                            i3 = i4;
                            kg8.o("GroupHelper", "getCoverCountByGroupId Exception:", e2);
                            yfa.a(cursor2);
                            i = i2;
                            return new Pair<>(Integer.valueOf(i3), Integer.valueOf(i));
                        }
                        return new Pair<>(Integer.valueOf(i3), Integer.valueOf(i));
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor2 = cursor;
                    yfa.a(cursor2);
                    throw th;
                }
            }
            i = -1;
            yfa.a(cursor);
            return new Pair<>(Integer.valueOf(i3), Integer.valueOf(i));
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static Cursor b(ArrayList arrayList, String[] strArr) {
        String str;
        StringJoiner stringJoiner = new StringJoiner(",");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            stringJoiner.add(String.valueOf(((uwe) ((wmc) it.next())).B));
        }
        StringJoiner stringJoiner2 = new StringJoiner(",");
        for (String str2 : strArr) {
            stringJoiner2.add(str2);
        }
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        String stringJoiner3 = stringJoiner.toString();
        String stringJoiner4 = stringJoiner2.toString();
        if (e) {
            str = "face_cover_score";
        } else {
            str = "best_score";
        }
        aVar.f = vdo.a(xdo.a(" SELECT ", stringJoiner4, ",  max(CASE WHEN is_chosen = 1 THEN 100 WHEN is_default_cover = 1 THEN 10 ELSE 0 END + ", str, ")  FROM scan_face_view WHERE group_id IN ("), stringJoiner3, ") GROUP BY group_id");
        aVar.h = new e93();
        return (Cursor) j35.b.d(new gfi(aVar));
    }

    public static String c(int i) {
        if (i == 0 || i == 1 || i != 2) {
            return "group_id";
        }
        return "merge_group_id";
    }

    public static String d(int i) {
        if (i != 0 && i == 1) {
            return "pet_group_ids";
        }
        return "person_group_ids";
    }

    public static String e(long j) {
        Throwable th;
        Cursor cursor;
        Exception e2;
        kg8.d("GroupHelper", "[getGroupNameByGroupId] groupId = " + j);
        String str = null;
        str = null;
        str = null;
        Cursor cursor2 = null;
        try {
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 9;
            aVar.f = new String[]{"group_name"};
            aVar.g = "group_id = " + j;
            aVar.m = new e93();
            cursor = (Cursor) j35.b.c(aVar.b());
            if (cursor != null) {
                try {
                    try {
                        if (cursor.moveToNext()) {
                            str = cursor.getString(cursor.getColumnIndex("group_name"));
                        }
                    } catch (Exception e3) {
                        e2 = e3;
                        kg8.o("GroupHelper", "getGroupNameByGroupId Exception:", e2);
                        yfa.a(cursor);
                        return str;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor2 = cursor;
                    yfa.a(cursor2);
                    throw th;
                }
            }
        } catch (Exception e4) {
            e2 = e4;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            yfa.a(cursor2);
            throw th;
        }
        yfa.a(cursor);
        return str;
    }

    public static String f(int i) {
        if (i == 0 || i == 1 || i != 2) {
            return "group_id";
        }
        return "merge_group_id";
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:13:0x00a7 */
    public static ArrayList g(long j) {
        Throwable th;
        Cursor cursor;
        Cursor cursor2;
        Exception e2;
        try {
            Cursor cursor3 = null;
            kg8.e("GroupHelper", "[getMediaIdEntryByGroupId] groupId = " + j, null);
            ArrayList arrayList = new ArrayList();
            try {
                String[] strArr = {String.valueOf(j)};
                gfi.a aVar = new gfi.a();
                aVar.f6623a = 0;
                aVar.b = 20;
                aVar.f = " SELECT local_media._id, media_id, local_media.media_type, datetaken FROM scan_face INNER JOIN local_media ON local_media._data=scan_face._data WHERE " + b + " GROUP BY media_id";
                aVar.g = strArr;
                aVar.h = new e93();
                cursor = (Cursor) j35.b.d(new gfi(aVar));
            } catch (Exception e3) {
                e2 = e3;
            }
            if (cursor != null) {
                try {
                } catch (Exception e4) {
                    e2 = e4;
                    cursor3 = cursor;
                    kg8.o("GroupHelper", "getMediaIdEntryByGroupId Exception:", e2);
                    yfa.a(cursor3);
                    cursor2 = cursor3;
                    return arrayList;
                } catch (Throwable th2) {
                    th = th2;
                    yfa.a(cursor);
                    throw th;
                }
                if (cursor.getCount() != 0) {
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
                    yfa.a(cursor);
                    cursor2 = columnIndex3;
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

    public static int h(int i) {
        if (i == 0) {
            return 9;
        }
        if (i == 1) {
            return 44;
        }
        if (i == 2) {
            return 46;
        }
        return 9;
    }

    public static int i(int i) {
        if (i == 0) {
            return 6;
        }
        if (i == 1) {
            return 42;
        }
        if (i == 2) {
            return 47;
        }
        return 6;
    }

    public static HashMap j(ArrayList arrayList, String[] strArr, fue fue) {
        Throwable th;
        Exception e2;
        fue fue2;
        try {
            HashMap hashMap = new HashMap();
            Cursor cursor = null;
            try {
                Cursor b2 = b(arrayList, strArr);
                if (b2 != null) {
                    try {
                        if (b2.getCount() != 0) {
                            kg8.e("GroupHelper", "loadFaceItemFromDb. mediaCount=" + arrayList.size() + ", resultCount=" + b2.getCount(), null);
                            int columnIndex = b2.getColumnIndex("_id");
                            int columnIndex2 = b2.getColumnIndex("media_type");
                            int columnIndex3 = b2.getColumnIndex("group_id");
                            int columnIndex4 = b2.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
                            while (b2.moveToNext()) {
                                int i = b2.getInt(columnIndex);
                                int i2 = b2.getInt(columnIndex2);
                                int i3 = b2.getInt(columnIndex3);
                                int i4 = b2.getInt(columnIndex4);
                                if (i2 == 3) {
                                    fue2 = v1l.g;
                                } else {
                                    fue2 = v1l.f;
                                }
                                qlc qlc = (qlc) j45.g(fue2.c(i));
                                if (qlc instanceof co7) {
                                    co7 co7 = (co7) qlc;
                                    co7.m0(b2, Boolean.FALSE);
                                    hashMap.put(Integer.valueOf(i4), co7);
                                }
                                fue c2 = fue.c(i3);
                                uwe uwe = (uwe) j45.g(c2);
                                if (uwe != null) {
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(qlc);
                                    uwe.C0(arrayList2);
                                } else {
                                    kg8.K("GroupHelper", "coverItemCursor faceAlbum is null, albumPath:" + c2, null);
                                }
                            }
                            yfa.a(b2);
                            return hashMap;
                        }
                    } catch (Exception e3) {
                        e2 = e3;
                        cursor = b2;
                        kg8.e("GroupHelper", "coverItemCursor,", e2);
                        yfa.a(cursor);
                        return new HashMap();
                    } catch (Throwable th2) {
                        th = th2;
                        yfa.a(b2);
                        throw th;
                    }
                }
                kg8.o("GroupHelper", "loadFaceItemFromDb, coverItemCursor is null or empty!", null);
                HashMap hashMap2 = new HashMap();
                yfa.a(b2);
                return hashMap2;
            } catch (Exception e4) {
                e2 = e4;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:20:0x00c1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:17:0x00bc */
    public static ArrayList<a> k(String str, String str2, String str3) {
        Cursor cursor;
        Throwable th;
        Cursor cursor2;
        Exception e2;
        try {
            ArrayList<a> arrayList = new ArrayList<>();
            Cursor cursor3 = null;
            try {
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 9;
                aVar.f = c;
                aVar.g = str;
                aVar.k = str2;
                aVar.l = str3;
                aVar.m = new e93();
                cursor = (Cursor) new ebi(aVar).a();
            } catch (Exception e3) {
                e2 = e3;
            }
            if (cursor != null) {
                try {
                } catch (Exception e4) {
                    e2 = e4;
                    cursor3 = cursor;
                    kg8.K("GroupHelper", "loadPersonGroupEntries,query Exception: ", e2);
                    yfa.a(cursor3);
                    cursor2 = cursor3;
                    return arrayList;
                } catch (Throwable th2) {
                    th = th2;
                    yfa.a(cursor);
                    throw th;
                }
                if (cursor.getCount() != 0) {
                    int columnIndex = cursor.getColumnIndex("group_id");
                    int columnIndex2 = cursor.getColumnIndex("group_name");
                    int columnIndex3 = cursor.getColumnIndex("group_visible");
                    int columnIndex4 = cursor.getColumnIndex("num_all_faces");
                    int columnIndex5 = cursor.getColumnIndex("num_image_faces");
                    int columnIndex6 = cursor.getColumnIndex("num_video_faces");
                    int i = columnIndex;
                    while (cursor.moveToNext()) {
                        long j = cursor.getLong(i);
                        String string = cursor.getString(columnIndex2);
                        cursor.getInt(columnIndex3);
                        int i2 = cursor.getInt(columnIndex4);
                        int i3 = cursor.getInt(columnIndex5);
                        int i4 = cursor.getInt(columnIndex6);
                        arrayList.add(new a(j, string, i2, j + ProxyConfig.MATCH_ALL_SCHEMES + i3 + ProxyConfig.MATCH_ALL_SCHEMES + i4, i3, i4));
                        i = i;
                    }
                    yfa.a(cursor);
                    cursor2 = i;
                    return arrayList;
                }
            }
            kg8.K("GroupHelper", "loadPersonGroupEntries: cursor is null!", null);
            yfa.a(cursor);
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            cursor = cursor2;
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:41:0x0036 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:33:0x00a1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:47:0x00a8 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:29:0x009a */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.io.Closeable, android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void l(java.util.HashMap<java.lang.Integer, com.oplus.aiunit.vision.co7> r7) {
        /*
            boolean r0 = r7.isEmpty()
            r1 = 0
            java.lang.String r2 = "GroupHelper"
            if (r0 == 0) goto L_0x000f
            java.lang.String r7 = "loadRefItemFromDb,faceItemMap is empty!"
            com.oplus.aiunit.vision.kg8.e(r2, r7, r1)
            return
        L_0x000f:
            java.lang.String r0 = "("
            java.lang.StringBuilder r0 = com.oplus.aiunit.vision.wdo.a(r0)
            java.util.Set r3 = r7.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L_0x001d:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0036
            java.lang.Object r4 = r3.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r4 = r4.getKey()
            r0.append(r4)
            java.lang.String r4 = ","
            r0.append(r4)
            goto L_0x001d
        L_0x0036:
            int r3 = r0.length()
            r4 = 1
            int r3 = r3 - r4
            r0.deleteCharAt(r3)
            java.lang.String r3 = ")"
            r0.append(r3)
            java.lang.String[] r3 = com.oplus.aiunit.vision.qwb.h0()     // Catch: Exception -> 0x00a1, all -> 0x009f
            java.lang.String r0 = r0.toString()     // Catch: Exception -> 0x00a1, all -> 0x009f
            android.database.Cursor r0 = com.oplus.aiunit.vision.fwb.f(r0, r3)     // Catch: Exception -> 0x00a1, all -> 0x009f
            if (r0 == 0) goto L_0x0091
            int r3 = r0.getCount()     // Catch: Exception -> 0x009c, all -> 0x009a
            if (r3 != 0) goto L_0x0059
            goto L_0x0091
        L_0x0059:
            java.lang.String r1 = "media_type"
            int r1 = r0.getColumnIndex(r1)     // Catch: Exception -> 0x009c, all -> 0x009a
            java.lang.String r3 = "media_id"
            int r3 = r0.getColumnIndex(r3)     // Catch: Exception -> 0x009c, all -> 0x009a
        L_0x0065:
            boolean r5 = r0.moveToNext()     // Catch: Exception -> 0x009c, all -> 0x009a
            if (r5 == 0) goto L_0x00a8
            int r5 = r0.getInt(r1)     // Catch: Exception -> 0x009c, all -> 0x009a
            int r6 = r0.getInt(r3)     // Catch: Exception -> 0x009c, all -> 0x009a
            if (r5 != r4) goto L_0x0078
            com.oplus.aiunit.vision.fue r5 = com.oplus.aiunit.vision.uvb.q0     // Catch: Exception -> 0x009c, all -> 0x009a
            goto L_0x007a
        L_0x0078:
            com.oplus.aiunit.vision.fue r5 = com.oplus.aiunit.vision.lxb.n0     // Catch: Exception -> 0x009c, all -> 0x009a
        L_0x007a:
            com.oplus.aiunit.vision.fue r5 = r5.c(r6)     // Catch: Exception -> 0x009c, all -> 0x009a
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: Exception -> 0x009c, all -> 0x009a
            java.lang.Object r6 = r7.get(r6)     // Catch: Exception -> 0x009c, all -> 0x009a
            com.oplus.aiunit.vision.co7 r6 = (com.oplus.aiunit.vision.co7) r6     // Catch: Exception -> 0x009c, all -> 0x009a
            if (r6 == 0) goto L_0x0065
            com.oplus.aiunit.vision.qwb r5 = com.oplus.aiunit.vision.qwb.j0(r5, r0)     // Catch: Exception -> 0x009c, all -> 0x009a
            r6.r0 = r5     // Catch: Exception -> 0x009c, all -> 0x009a
            goto L_0x0065
        L_0x0091:
            java.lang.String r7 = "loadRefItemFromDb, cursorRefItem is null or empty!"
            com.oplus.aiunit.vision.kg8.o(r2, r7, r1)     // Catch: Exception -> 0x009c, all -> 0x009a
            com.oplus.aiunit.vision.yfa.a(r0)
            return
        L_0x009a:
            r7 = move-exception
            goto L_0x00ad
        L_0x009c:
            r7 = move-exception
            r1 = r0
            goto L_0x00a2
        L_0x009f:
            r7 = move-exception
            goto L_0x00ac
        L_0x00a1:
            r7 = move-exception
        L_0x00a2:
            java.lang.String r0 = "loadRefItemFromDb, "
            com.oplus.aiunit.vision.kg8.e(r2, r0, r7)     // Catch: all -> 0x009f
            r0 = r1
        L_0x00a8:
            com.oplus.aiunit.vision.yfa.a(r0)
            return
        L_0x00ac:
            r0 = r1
        L_0x00ad:
            com.oplus.aiunit.vision.yfa.a(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.m99.l(java.util.HashMap):void");
    }
}
