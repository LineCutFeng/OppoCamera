package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.webkit.ProxyConfig;
import com.oplus.aiunit.vision.ld5;
import com.oplus.aiunit.vision.pqi;
import com.oplus.aiunit.vision.x2b;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.h;
import com.oplus.gallery.standard_lib.file.utils.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* compiled from: SyncAlbumConfigUtil.java */
/* loaded from: classes9.dex */
public final class nll {

    /* renamed from: a  reason: collision with root package name */
    public static ArrayList f7645a;
    public static ArrayList b;
    public static ArrayList c;
    public static ArrayList d;

    public static ArrayList a() {
        ArrayList arrayList = new ArrayList();
        if (arrayList.size() == 0) {
            arrayList.add(OplusEnvironment.g());
            if (!TextUtils.isEmpty("/storage/emulated/999")) {
                arrayList.add("/storage/emulated/999");
            }
        }
        return arrayList;
    }

    public static List<String> b(String str) {
        ArrayList arrayList = new ArrayList();
        String[] split = str.split(",");
        if (split != null) {
            return Arrays.asList(split);
        }
        return arrayList;
    }

    public static void c(List<m95> list) {
        o05 o05;
        o05 o052;
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        for (m95 m95 : list) {
            if (m95 == null || (o052 = m95.b) == null) {
                h.z.getClass();
                if (h.B) {
                    kg8.f("SyncAlbumConfigUtil", null, new all(m95, 0));
                }
            } else {
                sb.append("?,");
                arrayList.add(((n05) o052.f11770a).d());
            }
        }
        sb.delete(sb.length() - 1, sb.length());
        String[] strArr = new String[list.size()];
        arrayList.toArray(strArr);
        try {
            ld5.a aVar = new ld5.a();
            aVar.f6623a = 2;
            aVar.b = 4;
            aVar.f = "_dir_path NOT IN ( " + sb.toString() + " )";
            aVar.g = strArr;
            kg8.f("SyncAlbumConfigUtil", null, new Function0(j35.b.b(new ld5(aVar))) { // from class: com.oplus.aiunit.vision.bll

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ int f2424a;

                {
                    this.f2424a = r1;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return "dealConfigAlbumDir, delete=" + this.f2424a;
                }
            });
        } catch (Exception e) {
            mq1.b("dealConfigAlbumDir, e = ", e, "SyncAlbumConfigUtil", null);
        }
        for (m95 m952 : list) {
            if (!(m952 == null || (o05 = m952.b) == null)) {
                Integer num = o05.b;
                h.z.getClass();
                if (h.B) {
                    kg8.f("SyncAlbumConfigUtil", null, new Function0(num, o05) { // from class: com.oplus.aiunit.vision.cll

                        /* renamed from: a  reason: collision with root package name */
                        public final /* synthetic */ Integer f2886a;
                        public final /* synthetic */ o05 b;

                        {
                            this.f2886a = r1;
                            this.b = r2;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return "dealConfigAlbumDir for dirInfoMetaData " + this.f2886a + EventType.EventAssociationExtra.JOINT + this.b;
                        }
                    });
                }
                ContentValues contentValues = new ContentValues();
                if (num != null) {
                    contentValues.put("_configStatus", Integer.valueOf(num.intValue()));
                }
                contentValues.put("_global_id", o05.getSysRecordId());
                contentValues.put("_dir_name", ((n05) o05.f11770a).c());
                contentValues.put("_dir_type", ((n05) o05.f11770a).e());
                contentValues.put("_switch_state", ((n05) o05.f11770a).g());
                contentValues.put("_dir_content_type", ((n05) o05.f11770a).a());
                contentValues.put("_dir_display_name", ((n05) o05.f11770a).b());
                contentValues.put("_operation", (Integer) 20);
                int o = qt3.o(contentValues, "_dir_path=?", new String[]{((n05) o05.f11770a).d()});
                kg8.f("SyncAlbumConfigUtil", null, new rgb(o05, o));
                if (o == 0) {
                    contentValues.put("_dir_path", ((n05) o05.f11770a).d());
                    x2b.a aVar2 = new x2b.a();
                    aVar2.f6623a = 2;
                    aVar2.b = 4;
                    aVar2.f = new ut4(contentValues);
                    q15.c(aVar2);
                }
            }
        }
        kg8.e("SyncAlbumConfigUtil", "dealConfigAlbumDir end", null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0085, code lost:
        if (r4 != null) goto L_0x0087;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int d(java.lang.String r9) {
        /*
            boolean r0 = com.oplus.aiunit.vision.qt3.l()
            r1 = 1
            if (r0 == 0) goto L_0x0008
            return r1
        L_0x0008:
            boolean r0 = android.text.TextUtils.isEmpty(r9)
            if (r0 == 0) goto L_0x0010
            goto L_0x00c1
        L_0x0010:
            java.util.ArrayList r0 = com.oplus.aiunit.vision.nll.d
            r2 = 0
            java.lang.String r3 = "SyncAlbumConfigUtil"
            if (r0 == 0) goto L_0x001d
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x008c
        L_0x001d:
            java.lang.String r0 = "_dir_path"
            java.lang.String[] r4 = new java.lang.String[]{r0}
            java.lang.String r5 = java.lang.String.valueOf(r1)
            r6 = 2
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.String[] r5 = new java.lang.String[]{r5, r6}
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.lang.String r7 = "_dir_type IN (?,?) AND _dir_path LIKE \"%*%\""
            android.database.Cursor r4 = com.oplus.aiunit.vision.qt3.n(r4, r7, r5)
            if (r4 == 0) goto L_0x0080
            int r5 = r4.getCount()     // Catch: all -> 0x00c3
            if (r5 != 0) goto L_0x0044
            goto L_0x0080
        L_0x0044:
            int r0 = r4.getColumnIndex(r0)     // Catch: all -> 0x00c3
        L_0x0048:
            boolean r5 = r4.moveToNext()     // Catch: all -> 0x00c3
            if (r5 == 0) goto L_0x0087
            java.lang.String r5 = r4.getString(r0)     // Catch: all -> 0x00c3
            java.util.List r5 = b(r5)     // Catch: all -> 0x00c3
            java.util.Iterator r5 = r5.iterator()     // Catch: all -> 0x00c3
        L_0x005a:
            boolean r7 = r5.hasNext()     // Catch: all -> 0x00c3
            if (r7 == 0) goto L_0x0048
            java.lang.Object r7 = r5.next()     // Catch: all -> 0x00c3
            java.lang.String r7 = (java.lang.String) r7     // Catch: all -> 0x00c3
            java.lang.String r8 = "*"
            boolean r8 = r7.contains(r8)     // Catch: all -> 0x00c3
            if (r8 == 0) goto L_0x005a
            r6.add(r7)     // Catch: all -> 0x00c3
            boolean r8 = com.oplus.aiunit.vision.bi8.m()     // Catch: all -> 0x00c3
            if (r8 == 0) goto L_0x005a
            com.oplus.aiunit.vision.dll r8 = new com.oplus.aiunit.vision.dll     // Catch: all -> 0x00c3
            r8.<init>(r7)     // Catch: all -> 0x00c3
            com.oplus.aiunit.vision.kg8.f(r3, r2, r8)     // Catch: all -> 0x00c3
            goto L_0x005a
        L_0x0080:
            java.lang.String r0 = "getDefaultWildCardDirs, cursor = null"
            com.oplus.aiunit.vision.kg8.o(r3, r0, r2)     // Catch: all -> 0x00c3
            if (r4 == 0) goto L_0x008a
        L_0x0087:
            r4.close()
        L_0x008a:
            com.oplus.aiunit.vision.nll.d = r6
        L_0x008c:
            java.util.ArrayList r0 = com.oplus.aiunit.vision.nll.d
            java.util.Iterator r0 = r0.iterator()
        L_0x0092:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L_0x00b3
            java.lang.Object r4 = r0.next()
            java.lang.String r4 = (java.lang.String) r4
            boolean r5 = com.oplus.aiunit.vision.dg2.p(r9, r4)
            if (r5 == 0) goto L_0x0092
            boolean r0 = com.oplus.aiunit.vision.bi8.m()
            if (r0 == 0) goto L_0x00c2
            com.oplus.aiunit.vision.jll r0 = new com.oplus.aiunit.vision.jll
            r0.<init>(r9, r4)
            com.oplus.aiunit.vision.kg8.f(r3, r2, r0)
            goto L_0x00c2
        L_0x00b3:
            boolean r0 = com.oplus.aiunit.vision.bi8.m()
            if (r0 == 0) goto L_0x00c1
            com.oplus.aiunit.vision.kll r0 = new com.oplus.aiunit.vision.kll
            r0.<init>(r9)
            com.oplus.aiunit.vision.kg8.f(r3, r2, r0)
        L_0x00c1:
            r1 = 0
        L_0x00c2:
            return r1
        L_0x00c3:
            r9 = move-exception
            if (r4 == 0) goto L_0x00ce
            r4.close()     // Catch: all -> 0x00ca
            goto L_0x00ce
        L_0x00ca:
            r0 = move-exception
            r9.addSuppressed(r0)
        L_0x00ce:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.nll.d(java.lang.String):int");
    }

    public static ArrayList e(String[] strArr, int i, ArrayList arrayList) {
        ArrayList arrayList2;
        String str;
        String str2;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str3 = (String) it.next();
            for (String str4 : strArr) {
                if (!TextUtils.isEmpty(str4)) {
                    for (String str5 : b(str4)) {
                        if (!TextUtils.isEmpty(str5)) {
                            if (str5.endsWith(ProxyConfig.MATCH_ALL_SCHEMES)) {
                                if (str5.startsWith("/")) {
                                    str = eq.a(str3, str5);
                                } else {
                                    str = fq.a(str3, "/", str5);
                                }
                                arrayList4.add(str.replace(ProxyConfig.MATCH_ALL_SCHEMES, "%"));
                            } else {
                                if (str5.startsWith("/")) {
                                    str2 = eq.a(str3, str5);
                                } else {
                                    str2 = fq.a(str3, "/", str5);
                                }
                                arrayList3.add(Integer.valueOf(str2.toLowerCase(Locale.US).hashCode()));
                            }
                        }
                    }
                }
            }
        }
        if (arrayList4.size() > 0) {
            if (i == 0 || i == 3 || i == 4) {
                arrayList2 = ixb.f5668a.g("", arrayList4);
            } else if (i == 2) {
                arrayList2 = ixb.f5668a.g(m65.q("local_media"), arrayList4);
            } else if (i == 1) {
                arrayList2 = ixb.f5668a.g(m65.w("local_media"), arrayList4);
            }
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                arrayList3.addAll(arrayList2);
            }
            return arrayList3;
        }
        arrayList2 = null;
        if (arrayList2 != null) {
            arrayList3.addAll(arrayList2);
        }
        return arrayList3;
    }

    public static void f(String[] strArr) {
        if (strArr == null || strArr.length <= 0) {
            ArrayList arrayList = b;
            if (arrayList != null) {
                arrayList.clear();
            }
            if (qt3.j() < 25) {
                kg8.e("SyncAlbumConfigUtil", "getAllSwitchOffBucketIds, dir is empty", null);
                c = e(new String[0], 0, a());
                return;
            }
            return;
        }
        ArrayList arrayList2 = c;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        b = e(strArr, 0, a());
        kg8.e("SyncAlbumConfigUtil", "getAllSwitchOffBucketIds, has close dir", null);
    }

    public static String[] g(int i) {
        String str;
        Cursor n;
        if (i == 10) {
            str = "_dir_content_type!=20";
        } else if (i == 20) {
            str = "_dir_content_type!=10";
        } else if (i == 0) {
            str = "_dir_content_type==0";
        } else if (i == 5) {
            str = "_dir_content_type==0 OR _switch_state=0";
        } else {
            str = null;
        }
        try {
            n = qt3.n(new String[]{"_dir_path"}, str, null);
        } catch (Exception e) {
            mq1.b("getFilterDirsDB, e = ", e, "SyncAlbumConfigUtil", null);
        }
        if (n == null || n.getCount() <= 0) {
            if (n != null) {
                n.close();
            }
            return null;
        }
        String[] strArr = new String[n.getCount()];
        int columnIndex = n.getColumnIndex("_dir_path");
        int i2 = 0;
        while (n.moveToNext()) {
            int i3 = i2 + 1;
            strArr[i2] = n.getString(columnIndex);
            i2 = i3;
        }
        n.close();
        return strArr;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0007, code lost:
        if (com.oplus.aiunit.vision.nll.b == null) goto L_0x0009;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized java.util.ArrayList h(boolean r1) {
        /*
            java.lang.Class<com.oplus.aiunit.vision.nll> r0 = com.oplus.aiunit.vision.nll.class
            monitor-enter(r0)
            if (r1 != 0) goto L_0x0009
            java.util.ArrayList r1 = com.oplus.aiunit.vision.nll.b     // Catch: all -> 0x0015
            if (r1 != 0) goto L_0x0011
        L_0x0009:
            r1 = 5
            java.lang.String[] r1 = g(r1)     // Catch: all -> 0x0015
            f(r1)     // Catch: all -> 0x0015
        L_0x0011:
            java.util.ArrayList r1 = com.oplus.aiunit.vision.nll.b     // Catch: all -> 0x0015
            monitor-exit(r0)
            return r1
        L_0x0015:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.nll.h(boolean):java.util.ArrayList");
    }

    public static void i(Cursor cursor, HashMap hashMap, HashMap hashMap2, HashMap hashMap3, HashMap hashMap4, ArrayList arrayList, ArrayList arrayList2) {
        int i;
        int i2;
        int i3;
        long j;
        ArrayList arrayList3;
        Cursor cursor2 = cursor;
        HashMap hashMap5 = hashMap;
        if (cursor2 != null && cursor.getCount() > 0) {
            int columnIndex = cursor2.getColumnIndex("_dir_path");
            int columnIndex2 = cursor2.getColumnIndex("_modify_time");
            int columnIndex3 = cursor2.getColumnIndex("_switch_state");
            int columnIndex4 = cursor2.getColumnIndex("_dir_display_name");
            while (cursor.moveToNext()) {
                String string = cursor2.getString(columnIndex);
                int i4 = 0;
                if (TextUtils.isEmpty(string) || !hashMap5.containsKey(string)) {
                    i3 = columnIndex;
                    i2 = columnIndex2;
                    i = columnIndex3;
                    kg8.f("SyncAlbumConfigUtil", null, new lll(string, 0));
                } else {
                    long j2 = cursor2.getLong(columnIndex2);
                    int i5 = cursor2.getInt(columnIndex3);
                    String string2 = cursor2.getString(columnIndex4);
                    hashMap2.put(string, Long.valueOf(j2));
                    Long l = (Long) hashMap5.get(string);
                    if (l == null) {
                        j = 0;
                    } else {
                        j = l.longValue();
                    }
                    Integer num = (Integer) hashMap3.get(string);
                    if (num != null) {
                        i4 = num.intValue();
                    }
                    String str = (String) hashMap4.get(string);
                    i3 = columnIndex;
                    i2 = columnIndex2;
                    i = columnIndex3;
                    kg8.f("SyncAlbumConfigUtil", null, new Function0(i5, i4, j2, j, string, str) { // from class: com.oplus.aiunit.vision.mll

                        /* renamed from: a  reason: collision with root package name */
                        public final /* synthetic */ String f7227a;
                        public final /* synthetic */ long b;
                        public final /* synthetic */ int c;
                        public final /* synthetic */ long d;
                        public final /* synthetic */ int e;
                        public final /* synthetic */ String f;

                        {
                            this.f7227a = r7;
                            this.b = r3;
                            this.c = r1;
                            this.d = r5;
                            this.e = r2;
                            this.f = r8;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            StringBuilder sb = new StringBuilder("prepareUpdateDirPaths, dirPath: ");
                            xr4.c(que.b, this.f7227a, sb, " modifyTime: ");
                            sb.append(this.b);
                            sb.append(" switchStatus: ");
                            sb.append(this.c);
                            sb.append(" compareUpdateTime: ");
                            sb.append(this.d);
                            sb.append(" cloudSwitchStatus: ");
                            sb.append(this.e);
                            sb.append(" cloudDirDisplayName: ");
                            sb.append(this.f);
                            return sb.toString();
                        }
                    });
                    if (j2 <= j) {
                        arrayList3 = arrayList;
                    } else if (i4 != i5 || ((string2 != null && !string2.equals(str)) || (str != null && !str.equals(string2)))) {
                        arrayList2.add(string);
                    } else {
                        arrayList3 = arrayList;
                    }
                    arrayList3.add(string);
                }
                cursor2 = cursor;
                hashMap5 = hashMap;
                columnIndex = i3;
                columnIndex2 = i2;
                columnIndex3 = i;
            }
        }
    }

    public static void j(ArrayList arrayList, ArrayList arrayList2) {
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        ArrayList arrayList5 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            o05 o05 = (o05) it.next();
            if (o05 != null) {
                n05 n05 = (n05) o05.f11770a;
                String d2 = n05.d();
                long longValue = n05.f().longValue();
                int intValue = n05.g().intValue();
                String b2 = n05.b();
                arrayList5.add(d2);
                hashMap.put(d2, Long.valueOf(longValue));
                hashMap2.put(d2, Integer.valueOf(intValue));
                hashMap3.put(d2, b2);
            }
        }
        StringBuilder c2 = ut1.c(arrayList.size(), "_dir_path");
        String[] strArr = new String[arrayList.size()];
        arrayList5.toArray(strArr);
        try {
            Cursor n = qt3.n(new String[]{"_dir_path", "_modify_time", "_switch_state", "_dir_display_name"}, c2.toString(), strArr);
            i(n, hashMap, hashMap4, hashMap2, hashMap3, arrayList3, arrayList4);
            m(arrayList, arrayList4, arrayList3, arrayList2, hashMap4);
            if (n != null) {
                n.close();
            }
        } catch (Exception e) {
            kg8.K("SyncAlbumConfigUtil", "processRecoveryAlbumDirs, e= " + e.toString(), null);
        }
    }

    public static boolean k(@NonNull o05 o05) {
        try {
            boolean z = true;
            for (String str : b(((n05) o05.f11770a).d())) {
                if (!TextUtils.isEmpty(str)) {
                    String str2 = tt7.c + str;
                    z &= pqi.b.a(a.f(str2), str2, ((n05) o05.f11770a).b(), ((n05) o05.f11770a).f().longValue());
                }
            }
            return z;
        } catch (Exception e) {
            kg8.o("SyncAlbumConfigUtil", "updateAlbumCustomNameTable: " + e.toString(), null);
            return false;
        }
    }

    public static Map l(Context context) {
        HashMap hashMap = new HashMap();
        if (context == null) {
            kg8.o("SyncAlbumConfigUtil", "convertFilterDirsMap--context is null", null);
        } else {
            try {
                Cursor n = qt3.n(new String[]{"_dir_name", "_dir_path"}, null, null);
                if (n != null && n.getCount() > 0) {
                    int columnIndex = n.getColumnIndex("_dir_path");
                    int columnIndex2 = n.getColumnIndex("_dir_name");
                    while (n.moveToNext()) {
                        hashMap.put(n.getString(columnIndex), n.getString(columnIndex2));
                    }
                }
                if (n != null) {
                    n.close();
                }
            } catch (Exception e) {
                mq1.b("getFilterDirsDB, e = ", e, "SyncAlbumConfigUtil", null);
            }
        }
        return hashMap;
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x0124  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0132  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void m(java.util.ArrayList r27, java.util.ArrayList r28, java.util.ArrayList r29, java.util.ArrayList r30, java.util.HashMap r31) {
        /*
        // Method dump skipped, instructions count: 540
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.nll.m(java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, java.util.HashMap):void");
    }
}
