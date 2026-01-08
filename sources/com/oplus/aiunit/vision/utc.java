package com.oplus.aiunit.vision;

import android.app.NotificationManager;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.baidu.mapapi.UIMsg;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gfi;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.ld5;
import com.oplus.aiunit.vision.ovc;
import com.oplus.aiunit.vision.x2b;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Pattern;

/* compiled from: MemoriesHelper.java */
/* loaded from: classes8.dex */
public final class utc {

    /* compiled from: MemoriesHelper.java */
    /* loaded from: classes8.dex */
    public class a implements s7a<Void, ContentValues> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f10972a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(boolean z) {
            this.f10972a = z;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.s7a
        public final ContentValues convert(Void r2) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("is_notice", Integer.valueOf(this.f10972a ? 1 : 0));
            return contentValues;
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Throwable, com.oplus.aiunit.vision.utc$b] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x007e  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.utc.b a(android.content.Context r20, java.util.ArrayList r21, java.lang.String r22, java.lang.String r23, com.oplus.aiunit.vision.ovc.b r24) {
        /*
            r1 = r20
            r2 = r21
            r11 = r24
            java.lang.String r12 = "MemoriesHelper"
            if (r2 == 0) goto L_0x00ba
            boolean r0 = r21.isEmpty()
            if (r0 == 0) goto L_0x0012
            goto L_0x00ba
        L_0x0012:
            boolean r0 = android.text.TextUtils.isEmpty(r23)
            if (r0 != 0) goto L_0x0026
            java.util.Random r0 = com.oplus.aiunit.vision.puc.f
            r3 = 2
            int r0 = r0.nextInt(r3)
            int[] r3 = com.oplus.aiunit.vision.puc.b
            r0 = r3[r0]
            r3 = 9003(0x232b, float:1.2616E-41)
            goto L_0x002a
        L_0x0026:
            r3 = 9002(0x232a, float:1.2614E-41)
            r0 = 901(0x385, float:1.263E-42)
        L_0x002a:
            r13 = r0
            r14 = r3
            long r15 = java.lang.System.currentTimeMillis()
            r10 = -1
            com.oplus.aiunit.vision.x2b$a r0 = new com.oplus.aiunit.vision.x2b$a     // Catch: Exception -> 0x0066
            r0.<init>()     // Catch: Exception -> 0x0066
            r3 = 0
            r0.f6623a = r3     // Catch: Exception -> 0x0066
            r3 = 3
            r0.b = r3     // Catch: Exception -> 0x0066
            com.oplus.aiunit.vision.dvc r8 = new com.oplus.aiunit.vision.dvc     // Catch: Exception -> 0x0066
            r3 = r8
            r4 = r22
            r5 = r14
            r6 = r23
            r7 = r24
            r17 = r14
            r14 = r8
            r8 = r15
            r18 = r15
            r15 = r10
            r10 = r13
            r3.<init>(r4, r5, r6, r7, r8, r10)     // Catch: Exception -> 0x0064
            r0.f = r14     // Catch: Exception -> 0x0064
            com.oplus.aiunit.vision.x2b r3 = new com.oplus.aiunit.vision.x2b     // Catch: Exception -> 0x0064
            r3.<init>(r0)     // Catch: Exception -> 0x0064
            android.net.Uri r0 = r3.a()     // Catch: Exception -> 0x0064
            long r3 = android.content.ContentUris.parseId(r0)     // Catch: Exception -> 0x0064
            int r0 = (int) r3
            r3 = 0
            r7 = r0
            goto L_0x0076
        L_0x0064:
            r0 = move-exception
            goto L_0x006c
        L_0x0066:
            r0 = move-exception
            r17 = r14
            r18 = r15
            r15 = r10
        L_0x006c:
            java.lang.String r3 = "createManualMemories exception:"
            java.lang.String r4 = "MemoriesProviderHelper"
            r5 = 0
            com.oplus.aiunit.vision.r6o.a(r3, r0, r4, r5)
            r3 = r5
            r7 = r15
        L_0x0076:
            if (r7 != r15) goto L_0x007e
            java.lang.String r0 = "albumCreateMemories, create memories failed!"
            com.oplus.aiunit.vision.kg8.K(r12, r0, r3)
            return r3
        L_0x007e:
            int r8 = com.oplus.aiunit.vision.gvc.y(r2, r1, r7)
            if (r8 != 0) goto L_0x0085
            return r3
        L_0x0085:
            long r2 = r11.f8241a
            r4 = r22
            java.lang.String r9 = com.oplus.aiunit.vision.puc.b(r1, r4, r2, r13)
            long r2 = r11.f8241a
            long r4 = r11.b
            r1 = r20
            r6 = r17
            java.lang.String r10 = com.oplus.aiunit.vision.ovc.j(r1, r2, r4, r6)
            com.oplus.aiunit.vision.utc$b r11 = new com.oplus.aiunit.vision.utc$b
            r0 = r11
            r1 = r18
            r3 = r7
            r4 = r17
            r5 = r8
            r6 = r9
            r7 = r10
            r0.<init>(r1, r3, r4, r5, r6, r7)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "albumCreateMemories entry:"
            r0.<init>(r1)
            r0.append(r11)
            java.lang.String r0 = r0.toString()
            r1 = 0
            com.oplus.aiunit.vision.kg8.e(r12, r0, r1)
            return r11
        L_0x00ba:
            r0 = 0
            java.lang.String r1 = "albumCreateMemories, pathList is null or empty!"
            com.oplus.aiunit.vision.kg8.K(r12, r1, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.utc.a(android.content.Context, java.util.ArrayList, java.lang.String, java.lang.String, com.oplus.aiunit.vision.ovc$b):com.oplus.aiunit.vision.utc$b");
    }

    public static int b(int i, Context context) {
        Exception e;
        int intValue;
        int i2 = 0;
        try {
            h6n.a aVar = new h6n.a();
            aVar.f6623a = 0;
            aVar.b = 3;
            aVar.e.put("no-notify", "1");
            aVar.g = "_id = " + i;
            aVar.f = new tx7();
            int intValue2 = aVar.a().a().intValue();
            try {
                ld5.a aVar2 = new ld5.a();
                aVar2.f6623a = 0;
                aVar2.b = 4;
                aVar2.e.put("no-notify", "1");
                aVar2.f = "set_id = " + i;
                intValue = intValue2 + aVar2.a().a().intValue();
                NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                StatusBarNotification[] activeNotifications = notificationManager.getActiveNotifications();
                int length = activeNotifications.length;
                while (i2 < length) {
                    StatusBarNotification statusBarNotification = activeNotifications[i2];
                    int id = statusBarNotification.getId();
                    String tag = statusBarNotification.getTag();
                    if (id == 1000 && Integer.parseInt(tag) == i) {
                        notificationManager.cancel(tag, 1000);
                        return intValue;
                    }
                    i2++;
                }
                return intValue;
            } catch (Exception e2) {
                e = e2;
                i2 = intValue;
                kg8.I("MemoriesHelper", "deleteMemories exception:" + e);
                return i2;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    public static CopyOnWriteArrayList c(int i, String str) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        try {
            long currentTimeMillis = System.currentTimeMillis();
            String[] h0 = qwb.h0();
            if (TextUtils.isEmpty(str)) {
                str = "set_id = " + i;
            }
            String str2 = str + " AND " + m65.m("local_media") + " AND " + m65.q("local_media");
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 0;
            aVar.b = 20;
            aVar.f = g(0, 5, str2, "is_big_cover DESC, is_cover DESC, memories_setmap_view.media_score DESC, quality_score DESC, in_video DESC, is_single_face DESC, tag_id ASC ", h0);
            aVar.g = null;
            aVar.h = new wlc();
            List list = (List) new gfi(aVar).a();
            if (list != null && !list.isEmpty()) {
                if (bi8.d0()) {
                    StringBuilder sb = new StringBuilder("getCoverItems, IS_COVER cost time=");
                    kg8 kg8 = kg8.f6299a;
                    sb.append(System.currentTimeMillis() - currentTimeMillis);
                    kg8.E("MemoriesHelper", sb.toString());
                }
                copyOnWriteArrayList.addAll(list);
                return copyOnWriteArrayList;
            }
        } catch (Exception e) {
            kg8.l("MemoriesHelper", 3, "[getCoverItems] an error occur during loading suggestion result cursor to dataSet", e);
        }
        return copyOnWriteArrayList;
    }

    public static List<qlc> d(int i, fue fue) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        wmc wmc = (wmc) j45.g(fue);
        if (!(wmc instanceof ssc)) {
            return copyOnWriteArrayList;
        }
        if (wmc.B() != null) {
            return wmc.s();
        }
        long currentTimeMillis = System.currentTimeMillis();
        b j = j(i);
        StringBuilder sb = new StringBuilder("getCoverItemsByMemoriesId, consume = ");
        kg8 kg8 = kg8.f6299a;
        xn.c(currentTimeMillis, sb, "MemoriesHelper", null);
        if (j != null) {
            return c(i, null);
        }
        kg8.o("MemoriesHelper", "getCoverItemsByMemoriesId, memoriesEntry is null", null);
        return copyOnWriteArrayList;
    }

    public static String e(String str, String[] strArr) {
        StringBuilder sb = new StringBuilder(" WITH ranked_media AS ( SELECT ");
        for (String str2 : strArr) {
            sb.append("local_media.");
            sb.append(str2);
            sb.append(", ");
        }
        return o58.a(sb, "set_id,ROW_NUMBER() OVER ( PARTITION  BY set_id ORDER BY is_big_cover DESC, is_cover DESC, memories_setmap_view.media_score DESC, quality_score DESC, in_video DESC, is_single_face DESC, tag_id ASC ) AS row_num FROM memories_setmap_view INNER JOIN local_media ON local_media._data = memories_setmap_view._data WHERE ", str, ") SELECT  *  FROM ranked_media WHERE row_num <= 5");
    }

    public static Cursor f(ArrayList arrayList) {
        try {
            String E = m65.E("set_id", arrayList);
            String[] h0 = qwb.h0();
            j35 j35 = j35.b;
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 0;
            aVar.b = 20;
            aVar.f = e(E, h0);
            aVar.g = null;
            aVar.h = new e93();
            return (Cursor) j35.d(new gfi(aVar));
        } catch (Exception e) {
            kg8.l("MemoriesHelper", 3, "[getQueryCoversCursor] query Exception: ", e);
            return null;
        }
    }

    public static String g(int i, int i2, String str, String str2, String[] strArr) {
        StringBuilder a2 = wdo.a(" SELECT ");
        for (String str3 : strArr) {
            a2.append("local_media.");
            a2.append(str3);
            a2.append(",");
        }
        if (a2.lastIndexOf(",") == a2.length() - 1) {
            k35.b(a2, -1);
        }
        ydo.a(a2, " FROM ", "memories_setmap_view INNER JOIN local_media ON local_media._data = memories_setmap_view._data", " WHERE ", str);
        if (!TextUtils.isEmpty(str2)) {
            a2.append(" ORDER BY ");
            a2.append(str2);
        }
        if (i2 > 0) {
            a2.append(" LIMIT ");
            a2.append(i);
            a2.append(",");
            a2.append(i2);
        }
        return a2.toString();
    }

    public static boolean h(int i) {
        Throwable th;
        Exception e;
        Cursor cursor;
        try {
            boolean z = false;
            Cursor cursor2 = null;
            try {
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 3;
                aVar.f = new String[]{"is_notice"};
                aVar.g = "_id = " + i;
                aVar.m = new e93();
                cursor = (Cursor) j35.b.c(aVar.b());
            } catch (Exception e2) {
                e = e2;
            }
            if (cursor != null) {
                try {
                } catch (Exception e3) {
                    e = e3;
                    cursor2 = cursor;
                    kg8.n("MemoriesHelper", "isMemoriesNoticeEnable =" + e);
                    yfa.a(cursor2);
                    return false;
                } catch (Throwable th2) {
                    th = th2;
                    cursor2 = cursor;
                    yfa.a(cursor2);
                    throw th;
                }
                if (cursor.getCount() != 0) {
                    int columnIndex = cursor.getColumnIndex("is_notice");
                    if (cursor.moveToNext()) {
                        int i2 = cursor.getInt(columnIndex);
                        kg8.d("MemoriesHelper", "isMemoriesNoticeEnable noticeState:" + i2);
                        if (i2 == 1) {
                            z = true;
                        }
                        yfa.a(cursor);
                        return z;
                    }
                    yfa.a(cursor);
                    return false;
                }
            }
            kg8.I("MemoriesHelper", "isMemoriesNoticeEnable cursor is null");
            yfa.a(cursor);
            return false;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:53:0x01dd */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:55:0x01e2 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:60:0x01f7 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:61:0x01fa */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:87:0x0295 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5, types: [long] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r1v9, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v29, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v34, types: [java.lang.StringBuilder] */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.ArrayList<com.oplus.aiunit.vision.utc.b> i(android.content.Context r36) {
        /*
        // Method dump skipped, instructions count: 669
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.utc.i(android.content.Context):java.util.ArrayList");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0104, code lost:
        r1.close();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.utc.b j(int r23) {
        /*
        // Method dump skipped, instructions count: 273
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.utc.j(int):com.oplus.aiunit.vision.utc$b");
    }

    public static int k(Context context, ArrayList<fue> arrayList, String str, ovc.b bVar) {
        int i;
        if (arrayList.isEmpty()) {
            kg8.K("MemoriesHelper", "manualCreateMemories, pathList is null or empty!", null);
            return 0;
        } else if (TextUtils.isEmpty(str)) {
            return 0;
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            try {
                x2b.a aVar = new x2b.a();
                aVar.f6623a = 0;
                aVar.b = 3;
                aVar.f = new dvc(str, UIMsg.m_AppUI.MSG_CLICK_ITEM, null, bVar, currentTimeMillis, 901);
                i = (int) ContentUris.parseId(new x2b(aVar).a());
            } catch (Exception e) {
                r6o.a("createManualMemories exception:", e, "MemoriesProviderHelper", null);
                i = -1;
            }
            if (i == -1) {
                kg8.K("MemoriesHelper", "manualCreateMemories, create memories failed!", null);
                return 0;
            }
            int y = gvc.y(arrayList, context, i);
            sum.a("manualCreateMemories, insertMeta count:", y, "MemoriesHelper", null);
            return y;
        }
    }

    public static void l(Context context, ArrayList arrayList) {
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            StatusBarNotification[] activeNotifications = notificationManager.getActiveNotifications();
            for (StatusBarNotification statusBarNotification : activeNotifications) {
                int id = statusBarNotification.getId();
                String tag = statusBarNotification.getTag();
                if (id == 1000 && !arrayList.contains(Integer.valueOf(Integer.parseInt(tag)))) {
                    notificationManager.cancel(tag, 1000);
                }
            }
        } catch (Exception e) {
            r6o.a("refreshNotification exception:", e, "MemoriesHelper", null);
        }
    }

    public static void m(int i, boolean z) {
        try {
            h6n.a aVar = new h6n.a();
            aVar.f6623a = 0;
            aVar.b = 3;
            aVar.g = "_id = " + i;
            aVar.f = new a(z);
            aVar.a().a();
        } catch (Exception e) {
            kg8.M("MemoriesHelper", e);
        }
    }

    /* compiled from: MemoriesHelper.java */
    /* loaded from: classes8.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f10973a;
        public final String b;
        public final int c;
        public final String d;
        public final int e;
        public final long f;
        public final String g;
        public final int h;
        public final String i;
        public final String j;

        public b(long j, int i, int i2, int i3, String str, String str2) {
            this.f10973a = i;
            Pattern pattern = jyl.f6094a;
            this.b = str == null ? "" : str;
            this.c = i2;
            this.d = str2 == null ? "" : str2;
            this.e = i3;
            this.f = j;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("MemoriesEntry{mMemoriesId=");
            sb.append(this.f10973a);
            sb.append(", mMemoriesName='");
            sb.append(this.b);
            sb.append("', mMemoriesType=");
            sb.append(this.c);
            sb.append(", mSubTitle='");
            sb.append(this.d);
            sb.append("', mCount=");
            sb.append(this.e);
            sb.append(", mMemoriesTaken=");
            sb.append(this.f);
            sb.append(", mCoverPath='");
            sb.append(this.g);
            sb.append("', mCoverMediaId=");
            sb.append(this.h);
            sb.append(", mIdList='");
            sb.append(this.i);
            sb.append("', mGalleryIdList='");
            return vdo.a(sb, this.j, "'}");
        }

        public b(int i, String str, int i2, String str2, int i3, long j, String str3, int i4) {
            this.f10973a = i;
            Pattern pattern = jyl.f6094a;
            this.b = str == null ? "" : str;
            this.c = i2;
            this.d = str2 == null ? "" : str2;
            this.e = i3;
            this.f = j;
            this.g = str3;
            this.h = i4;
        }

        public b(int i, int i2, String str, String str2, String str3) {
            this.f10973a = i;
            Pattern pattern = jyl.f6094a;
            this.b = str == null ? "" : str;
            this.e = i2;
            this.i = str2;
            this.j = str3;
        }
    }
}
