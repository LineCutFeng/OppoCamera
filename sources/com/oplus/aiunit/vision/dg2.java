package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.os.Environment;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.webkit.ProxyConfig;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gfi;
import com.oplus.gallery.business_lib.model.data.base.utils.MediaSetUtils;
import com.oplus.gallery.business_lib.model.data.local.set.c;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;

/* compiled from: BucketHelper.java */
/* loaded from: classes8.dex */
public final class dg2 {

    /* renamed from: a  reason: collision with root package name */
    public static final String f3253a = "/" + Environment.DIRECTORY_PICTURES.toLowerCase();
    public static final String b = "/" + Environment.DIRECTORY_MOVIES.toLowerCase();
    public static final String c = "/" + Environment.DIRECTORY_DOWNLOADS.toLowerCase();
    public static final String d = vdo.a(new StringBuilder(" SELECT "), e(qwb.h0(), "COUNT (*) AS groupCount"), " FROM local_media WHERE %s GROUP BY bucket_id HAVING (date_modified * 1000000 + _id) =  MAX (date_modified * 1000000 + _id) ORDER BY date_modified DESC ");

    public static void a(SparseArray sparseArray, boolean z) {
        if (z) {
            List<Integer> c2 = eg2.c();
            ArrayList arrayList = new ArrayList();
            for (Integer num : c2) {
                int intValue = num.intValue();
                if (sparseArray.contains(intValue)) {
                    arrayList.add(Integer.valueOf(intValue));
                }
            }
            if (arrayList.isEmpty()) {
                sparseArray.put(c2.get(0).intValue(), new a(c2.get(0).intValue(), 512, "随身卡包（Card case）", c.G.c()));
            }
        }
    }

    public static void b(ArrayList arrayList, String[] strArr) {
        if (strArr != null) {
            for (String str : strArr) {
                if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
        }
    }

    public static String c(String str, ArrayList arrayList) {
        StringBuilder sb = new StringBuilder(" AND (");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            String str2 = (String) arrayList.get(i);
            if (!TextUtils.isEmpty(str)) {
                sb.append(str);
                sb.append(".");
            }
            sb.append("_data LIKE \"");
            sb.append(str2);
            sb.append("%\"");
            if (i != size - 1) {
                sb.append(" OR ");
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public static void d(ArrayList<String> arrayList, StringBuilder sb, String[] strArr) {
        int size = arrayList.size();
        if (size > 0 && strArr.length > 0) {
            StringBuilder sb2 = new StringBuilder();
            for (int i = 0; i < size; i++) {
                String str = arrayList.get(i);
                if (!str.endsWith(ProxyConfig.MATCH_ALL_SCHEMES)) {
                    for (String str2 : strArr) {
                        sb2.setLength(0);
                        sb2.append(str2);
                        sb2.append(tt7.c);
                        sb2.append(str);
                        sb.append(com.oplus.gallery.standard_lib.file.utils.a.e(sb2.toString()));
                        sb.append(",");
                    }
                }
            }
            sb.deleteCharAt(sb.length() - 1);
        }
    }

    public static String e(String[] strArr, String... strArr2) {
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        if (strArr != null) {
            int length = strArr.length;
            int i = 0;
            while (i < length) {
                String str = strArr[i];
                if (!z) {
                    sb.append(",");
                }
                sb.append(str);
                i++;
                z = false;
            }
        }
        int length2 = strArr2.length;
        int i2 = 0;
        while (i2 < length2) {
            String str2 = strArr2[i2];
            if (!z) {
                sb.append(",");
            }
            sb.append(str2);
            i2++;
            z = false;
        }
        return sb.toString();
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x00a2 A[LOOP:1: B:26:0x009c->B:28:0x00a2, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void f(android.util.SparseArray r6, java.util.HashSet r7) {
        /*
            java.lang.String r0 = "bucket_id"
            boolean r1 = r7.isEmpty()
            if (r1 != 0) goto L_0x00b6
            int r1 = r6.size()
            if (r1 != 0) goto L_0x0010
            goto L_0x00b6
        L_0x0010:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = " bucket_id IN ("
            r1.<init>(r2)
            java.util.Iterator r2 = r7.iterator()
        L_0x001b:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0034
            java.lang.Object r3 = r2.next()
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r1.append(r3)
            java.lang.String r3 = ","
            r1.append(r3)
            goto L_0x001b
        L_0x0034:
            int r2 = r1.length()
            int r2 = r2 + -1
            r1.deleteCharAt(r2)
            java.lang.String r2 = ")"
            r1.append(r2)
            r2 = 0
            com.oplus.aiunit.vision.ebi$a r3 = new com.oplus.aiunit.vision.ebi$a     // Catch: Exception -> 0x008c, all -> 0x008a
            r3.<init>()     // Catch: Exception -> 0x008c, all -> 0x008a
            r4 = 0
            r3.f6623a = r4     // Catch: Exception -> 0x008c, all -> 0x008a
            r3.b = r4     // Catch: Exception -> 0x008c, all -> 0x008a
            java.lang.String[] r5 = new java.lang.String[]{r0}     // Catch: Exception -> 0x008c, all -> 0x008a
            r3.f = r5     // Catch: Exception -> 0x008c, all -> 0x008a
            java.lang.String r1 = r1.toString()     // Catch: Exception -> 0x008c, all -> 0x008a
            r3.g = r1     // Catch: Exception -> 0x008c, all -> 0x008a
            com.oplus.aiunit.vision.e93 r1 = new com.oplus.aiunit.vision.e93     // Catch: Exception -> 0x008c, all -> 0x008a
            r1.<init>()     // Catch: Exception -> 0x008c, all -> 0x008a
            r3.m = r1     // Catch: Exception -> 0x008c, all -> 0x008a
            r3.i = r0     // Catch: Exception -> 0x008c, all -> 0x008a
            com.oplus.aiunit.vision.ebi r0 = new com.oplus.aiunit.vision.ebi     // Catch: Exception -> 0x008c, all -> 0x008a
            r0.<init>(r3)     // Catch: Exception -> 0x008c, all -> 0x008a
            java.lang.Object r0 = r0.a()     // Catch: Exception -> 0x008c, all -> 0x008a
            android.database.Cursor r0 = (android.database.Cursor) r0     // Catch: Exception -> 0x008c, all -> 0x008a
            if (r0 == 0) goto L_0x0086
        L_0x006f:
            boolean r1 = r0.moveToNext()     // Catch: Exception -> 0x0083, all -> 0x0081
            if (r1 == 0) goto L_0x0086
            int r1 = r0.getInt(r4)     // Catch: Exception -> 0x0083, all -> 0x0081
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: Exception -> 0x0083, all -> 0x0081
            r7.remove(r1)     // Catch: Exception -> 0x0083, all -> 0x0081
            goto L_0x006f
        L_0x0081:
            r6 = move-exception
            goto L_0x00b2
        L_0x0083:
            r1 = move-exception
            r2 = r0
            goto L_0x008e
        L_0x0086:
            com.oplus.aiunit.vision.yfa.a(r0)
            goto L_0x0098
        L_0x008a:
            r6 = move-exception
            goto L_0x00b1
        L_0x008c:
            r0 = move-exception
            r1 = r0
        L_0x008e:
            java.lang.String r0 = "BucketHelper"
            java.lang.String r3 = "checkExist error:"
            com.oplus.aiunit.vision.kg8.K(r0, r3, r1)     // Catch: all -> 0x008a
            com.oplus.aiunit.vision.yfa.a(r2)
        L_0x0098:
            java.util.Iterator r7 = r7.iterator()
        L_0x009c:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L_0x00b0
            java.lang.Object r0 = r7.next()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r6.remove(r0)
            goto L_0x009c
        L_0x00b0:
            return
        L_0x00b1:
            r0 = r2
        L_0x00b2:
            com.oplus.aiunit.vision.yfa.a(r0)
            throw r6
        L_0x00b6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.dg2.f(android.util.SparseArray, java.util.HashSet):void");
    }

    public static void g(SparseArray sparseArray, HashMap hashMap) {
        a aVar;
        for (Map.Entry entry : hashMap.entrySet()) {
            ArrayList arrayList = (ArrayList) entry.getValue();
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        aVar = null;
                        break;
                    }
                    aVar = (a) sparseArray.get(((Integer) it.next()).intValue());
                    if (aVar != null) {
                        break;
                    }
                }
                if (aVar != null) {
                    StringBuilder a2 = wdo.a(OplusEnvironment.g());
                    a2.append(aVar.c);
                    String sb = a2.toString();
                    int e = com.oplus.gallery.standard_lib.file.utils.a.e(sb);
                    String substring = sb.substring(sb.lastIndexOf("/") + 1);
                    aVar.f3254a = e;
                    aVar.b = substring;
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        int intValue = ((Integer) arrayList.get(i)).intValue();
                        a aVar2 = (a) sparseArray.get(intValue);
                        if (aVar2 != null) {
                            t(aVar, aVar2);
                            sparseArray.remove(intValue);
                        }
                    }
                    sparseArray.put(aVar.f3254a, aVar);
                    kg8.e("BucketHelper", "dealWithMergePathAlbum, merge into firstBucketEntry, mBucketId:" + aVar.f3254a + ", path:" + sb, null);
                }
            }
        }
    }

    public static void h(HashMap<String, List<a>> hashMap, a aVar, String str) {
        if (!TextUtils.isEmpty(str)) {
            List<a> list = hashMap.get(str);
            if (list == null) {
                list = new ArrayList<>();
            }
            list.add(aVar);
            hashMap.put(str, list);
        }
    }

    public static String i(String str) {
        StringBuilder a2 = yxh.a("bucket_id = ", str, " AND media_type IN (1,3)");
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = new String[]{"bucket_id", "_data"};
        aVar.g = a2.toString();
        aVar.m = new bel("_data");
        aVar.l = "1";
        String str2 = (String) aVar.b().a();
        if (TextUtils.isEmpty(str2)) {
            return "";
        }
        return str2.substring(0, str2.lastIndexOf(tt7.c));
    }

    public static String j(int i, Context context) {
        StringBuilder sb = new StringBuilder("((cshot_id = 0 ) OR local_media._id IN ( SELECT local_media._id FROM local_media WHERE (cshot_id != 0 ) GROUP BY cshot_id HAVING _data =  MIN (_data)))");
        Pattern pattern = m65.f7057a;
        if (i == 1) {
            sb.append(" AND media_type = 1");
        } else if (i == 2) {
            sb.append(" AND media_type = 3");
        } else if (i == 256) {
            sb.append(" AND ");
            sb.append(gvc.s(context));
        } else if (i == 1024) {
            sb.append(" AND (media_type != 3 AND mime_type != 'image/gif')");
        }
        return sb.toString();
    }

    public static String k(String str) {
        String str2 = null;
        if (str == null) {
            return null;
        }
        String[] a2 = OplusEnvironment.a();
        for (String str3 : a2) {
            if (str.startsWith(str3)) {
                int length = str3.length();
                int lastIndexOf = str.lastIndexOf("/");
                if (lastIndexOf >= length) {
                    str2 = str.substring(length, lastIndexOf);
                } else {
                    kg8.I("BucketHelper", "getBucketPathFromData no bucket");
                }
            }
        }
        if (str2 != null) {
            return str2;
        }
        return str;
    }

    public static String l() {
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList(Arrays.asList(avj.b()));
        arrayList.addAll(Arrays.asList(avj.a()));
        if (!arrayList.isEmpty()) {
            sb.append(" OR (_id IN ( SELECT local_media._id FROM local_media WHERE (cshot_id != 0 ) GROUP BY cshot_id HAVING _data =  MIN (_data))");
            Pattern pattern = m65.f7057a;
            sb.append(c(null, arrayList));
            sb.append(")");
        }
        return sb.toString();
    }

    public static void m(@NonNull HashSet hashSet, @NonNull HashMap hashMap, @NonNull LinkedHashMap linkedHashMap) {
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            a aVar = (a) entry.getValue();
            if (!TextUtils.isEmpty(str) && aVar != null) {
                String str2 = f3253a;
                if (str.startsWith(str2) && hashSet.contains(str.substring(str2.length()))) {
                    h(hashMap, aVar, str.substring(str2.length()));
                }
                String str3 = b;
                if (str.startsWith(str3) && hashSet.contains(str.substring(str3.length()))) {
                    h(hashMap, aVar, str.substring(str3.length()));
                }
                String str4 = c;
                if (str.startsWith(str4) && hashSet.contains(str.substring(str4.length()))) {
                    h(hashMap, aVar, str.substring(str4.length()));
                }
            }
        }
    }

    public static ArrayList n(List list) {
        ArrayList arrayList = new ArrayList();
        String[] a2 = OplusEnvironment.a();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!TextUtils.isEmpty(str)) {
                for (String str2 : a2) {
                    StringBuilder sb = new StringBuilder(str2);
                    String str3 = tt7.c;
                    if (!str.startsWith(str3)) {
                        sb.append(str3);
                    }
                    sb.append(str);
                    if (!str.endsWith(str3)) {
                        sb.append(str3);
                    }
                    arrayList.add(sb.toString());
                }
            }
        }
        return arrayList;
    }

    public static String o(ArrayList<String> arrayList, String[] strArr) {
        int size = arrayList.size();
        if (size <= 0 || strArr.length <= 0) {
            return "";
        }
        StringBuilder a2 = wdo.a("(");
        for (int i = 0; i < size; i++) {
            for (String str : strArr) {
                a2.append("_data LIKE \"");
                a2.append(str + tt7.c + arrayList.get(i) + "/%");
                a2.append("\" OR ");
            }
        }
        a2.delete(a2.length() - 4, a2.length());
        a2.append(")");
        return a2.toString();
    }

    public static boolean p(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        String substring = str2.substring(0, str2.lastIndexOf("/") + 1);
        String str3 = com.oplus.gallery.standard_lib.file.utils.a.f15554a;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(substring)) {
            return false;
        }
        return str.toLowerCase().startsWith(substring.toLowerCase());
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:59:0x01ea */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x019f  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x025a  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.util.SparseArray q(android.content.Context r37, boolean r38) {
        /*
        // Method dump skipped, instructions count: 664
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.dg2.q(android.content.Context, boolean):android.util.SparseArray");
    }

    /* JADX WARNING: Removed duplicated region for block: B:122:0x029f  */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x02d1  */
    /* JADX WARNING: Removed duplicated region for block: B:134:0x0302  */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x00a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00b7  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00bf  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00c3  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00d7  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00fa  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x020b  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x0227  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.dg2.a[][] r(int r22, android.content.Context r23) {
        /*
        // Method dump skipped, instructions count: 814
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.dg2.r(int, android.content.Context):com.oplus.aiunit.vision.dg2$a[][]");
    }

    public static void s(SparseArray sparseArray, LinkedHashMap linkedHashMap) {
        for (int i = 0; i < sparseArray.size(); i++) {
            a aVar = (a) sparseArray.valueAt(i);
            String lowerCase = aVar.c.toLowerCase();
            a aVar2 = (a) linkedHashMap.get(lowerCase);
            if (aVar2 != null) {
                t(aVar2, aVar);
            } else {
                for (String str : OplusEnvironment.a()) {
                    StringBuilder a2 = wdo.a(str);
                    a2.append(aVar.c);
                    int e = com.oplus.gallery.standard_lib.file.utils.a.e(a2.toString());
                    Integer valueOf = Integer.valueOf(e);
                    ArrayList arrayList = aVar.d;
                    if (!arrayList.contains(valueOf)) {
                        arrayList.add(Integer.valueOf(e));
                    }
                }
                linkedHashMap.put(lowerCase, aVar);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x005d, code lost:
        if (r4.i.p() < r5.i.p()) goto L_0x0072;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0069, code lost:
        if (r0 < 0) goto L_0x0072;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0070, code lost:
        if (r4.g >= r5.g) goto L_0x0074;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0072, code lost:
        r0 = true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void t(com.oplus.aiunit.vision.dg2.a r4, com.oplus.aiunit.vision.dg2.a r5) {
        /*
            int r0 = r4.f3254a
            int r1 = r5.f3254a
            if (r0 == r1) goto L_0x0083
            java.util.ArrayList r0 = r5.d
            java.util.Iterator r0 = r0.iterator()
        L_0x000c:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0030
            java.lang.Object r1 = r0.next()
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            java.util.ArrayList r3 = r4.d
            boolean r2 = r3.contains(r2)
            if (r2 != 0) goto L_0x000c
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r3.add(r1)
            goto L_0x000c
        L_0x0030:
            int r0 = r4.h
            int r1 = r5.h
            int r0 = r0 + r1
            r4.h = r0
            com.oplus.aiunit.vision.qlc r0 = r4.i
            if (r0 == 0) goto L_0x0060
            com.oplus.aiunit.vision.qlc r1 = r5.i
            if (r1 != 0) goto L_0x0040
            goto L_0x0060
        L_0x0040:
            long r0 = r0.p()
            com.oplus.aiunit.vision.qlc r2 = r5.i
            long r2 = r2.p()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L_0x004f
            goto L_0x0074
        L_0x004f:
            com.oplus.aiunit.vision.qlc r0 = r4.i
            long r0 = r0.p()
            com.oplus.aiunit.vision.qlc r2 = r5.i
            long r2 = r2.p()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L_0x006c
            goto L_0x0072
        L_0x0060:
            long r0 = r4.f
            long r2 = r5.f
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L_0x0069
            goto L_0x0074
        L_0x0069:
            if (r0 >= 0) goto L_0x006c
            goto L_0x0072
        L_0x006c:
            int r0 = r4.g
            int r1 = r5.g
            if (r0 >= r1) goto L_0x0074
        L_0x0072:
            r0 = 1
            goto L_0x0075
        L_0x0074:
            r0 = 0
        L_0x0075:
            if (r0 == 0) goto L_0x0083
            long r0 = r5.f
            r4.f = r0
            com.oplus.aiunit.vision.qlc r0 = r5.i
            r4.i = r0
            int r5 = r5.g
            r4.g = r5
        L_0x0083:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.dg2.t(com.oplus.aiunit.vision.dg2$a, com.oplus.aiunit.vision.dg2$a):void");
    }

    public static Cursor u(Context context, int i, boolean z) {
        boolean z2;
        String str;
        gfi.a aVar = new gfi.a();
        boolean z3 = false;
        aVar.f6623a = 0;
        aVar.b = 20;
        int i2 = 1;
        if (z || (i & 3) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            if (z || (i & 3) == 2) {
                z3 = true;
            }
            if (!z3) {
                String str2 = "is_pending = 0  AND (invalid IN (0,4)) AND " + m65.q("local_media");
                int i3 = i & 3;
                if (i3 == 1) {
                    str2 = eq.a(str2, " AND media_type = 1");
                } else if (i3 == 2) {
                    str2 = eq.a(str2, " AND media_type = 3");
                }
                String a2 = eq.a(str2, " AND (((cshot_id = 0 )");
                if ((i & 256) != 0) {
                    StringBuilder b2 = zm7.b(a2, " AND ");
                    b2.append(gvc.s(context));
                    a2 = b2.toString();
                } else if ((i & 1024) != 0) {
                    a2 = eq.a(a2, " AND (media_type != 3 AND mime_type != 'image/gif')");
                }
                StringBuilder b3 = zm7.b(a2, ")");
                b3.append(l());
                b3.append(")");
                str = b3.toString();
                aVar.f = String.format(Locale.US, d, MediaSetUtils.a(i, str));
                aVar.h = new e93();
                return (Cursor) cg2.a(aVar);
            }
        }
        if ((i & 3) == 2) {
            i2 = 3;
        }
        StringBuilder a3 = be8.a("media_type = ", i2, " AND (invalid IN (0,4)) AND ");
        a3.append(m65.q("local_media"));
        a3.append(" AND ((cshot_id = 0 )");
        a3.append(l());
        a3.append(")");
        str = a3.toString();
        aVar.f = String.format(Locale.US, d, MediaSetUtils.a(i, str));
        aVar.h = new e93();
        return (Cursor) cg2.a(aVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:101:0x022c  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00af  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00e1  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00f7  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x01d0  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x01d8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.util.SparseArray v(android.database.Cursor r31, com.oplus.aiunit.vision.zb0 r32, int r33, boolean r34, java.util.HashSet r35, java.util.HashSet r36) {
        /*
        // Method dump skipped, instructions count: 631
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.dg2.v(android.database.Cursor, com.oplus.aiunit.vision.zb0, int, boolean, java.util.HashSet, java.util.HashSet):android.util.SparseArray");
    }

    /* compiled from: BucketHelper.java */
    /* loaded from: classes8.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public int f3254a;
        public String b;
        public final String c;
        public final ArrayList d;
        public final int e;
        public long f;
        public int g;
        public int h;
        public qlc i;

        public a(int i, int i2, String str, String str2) {
            ArrayList arrayList = new ArrayList();
            this.d = arrayList;
            this.g = -1;
            this.h = 0;
            this.f3254a = i;
            Pattern pattern = jyl.f6094a;
            this.b = str == null ? "" : str;
            this.c = str2;
            arrayList.add(Integer.valueOf(i));
            this.e = i2;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            for (int i = 0; i < aVar.d.size(); i++) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size() || !Objects.equals(aVar.d.get(i), arrayList.get(i))) {
                    return false;
                }
            }
            return true;
        }

        public final int hashCode() {
            return this.f3254a;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder(" bucketId:");
            sb.append(this.f3254a);
            sb.append(" bucketName:");
            sb.append(this.b);
            sb.append(" bucketPath:");
            sb.append(this.c);
            sb.append(" mType:");
            sb.append(this.e);
            sb.append(" bucketIds:");
            ArrayList arrayList = this.d;
            if (arrayList != null && !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    sb.append(((Integer) it.next()).intValue());
                    sb.append(",");
                }
            }
            return sb.toString();
        }

        public a(int i, String str, String str2, int i2, long j, int i3, String str3, int i4, qwb qwb) {
            ArrayList arrayList = new ArrayList();
            this.d = arrayList;
            this.g = -1;
            this.h = 0;
            this.f3254a = i;
            Pattern pattern = jyl.f6094a;
            this.b = str == null ? "" : str;
            this.c = str2;
            arrayList.add(Integer.valueOf(i));
            this.e = i2;
            this.f = j;
            this.g = i3;
            this.h = i4;
            this.i = qwb;
            if (avj.f(str2, this.b).equalsIgnoreCase(str2)) {
                this.e = 128;
            }
        }
    }
}
