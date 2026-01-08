package com.oplus.aiunit.vision;

import android.database.Cursor;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.gfi;
import com.oplus.gallery.foundation.database.album.entry.CoverItem;
import com.oplus.gallery.foundation.database.album.entry.a;
import com.oplus.gallery.foundation.database.album.entry.b;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Triple;

/* compiled from: InnerBucketHelper.java */
/* loaded from: classes9.dex */
public final class v1b {
    public static void a(SparseArray sparseArray, HashMap hashMap, HashMap hashMap2, LinkedHashMap linkedHashMap) {
        int i;
        boolean z;
        for (Map.Entry entry : hashMap.entrySet()) {
            ArrayList arrayList = (ArrayList) entry.getValue();
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (sparseArray.get(((Integer) it.next()).intValue()) != null) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
                if (!z) {
                    continue;
                } else {
                    String str = (String) entry.getKey();
                    a aVar = new a(com.oplus.gallery.standard_lib.file.utils.a.e(str), 1, com.oplus.gallery.standard_lib.file.utils.a.i(str), str);
                    aVar.c(arrayList);
                    Set set = (Set) hashMap2.get(str);
                    if (set != null) {
                        aVar.e(set);
                    }
                    int size = arrayList.size();
                    for (i = 0; i < size; i++) {
                        int intValue = ((Integer) arrayList.get(i)).intValue();
                        b bVar = (b) sparseArray.get(intValue);
                        if (bVar != null) {
                            h(aVar, bVar);
                            sparseArray.remove(intValue);
                        }
                    }
                    linkedHashMap.put(str, aVar);
                    if (sparseArray.size() == 0) {
                        return;
                    }
                }
            }
        }
    }

    public static void b(@NonNull HashSet hashSet, @NonNull HashMap hashMap, @NonNull HashMap hashMap2, @NonNull LinkedHashMap linkedHashMap, boolean z) {
        int i;
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            a aVar = (a) entry.getValue();
            if (aVar != null && !TextUtils.isEmpty(str)) {
                Pair d = d(aVar.c, str, hashSet, kj0.d);
                if (d == null) {
                    d = d(aVar.c, str, hashSet, kj0.e);
                }
                if (d == null) {
                    d = d(aVar.c, str, hashSet, kj0.f);
                }
                if (d != null) {
                    int i2 = aVar.d;
                    if (z) {
                        i = 8;
                    } else {
                        i = 16;
                    }
                    aVar.d = i2 | i;
                    String str2 = (String) d.getSecond();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(str2);
                    arrayList.add(kj0.f6343a + str2);
                    arrayList.add(kj0.b + str2);
                    arrayList.add(kj0.c + str2);
                    ArrayList arrayList2 = new ArrayList();
                    String[] a2 = OplusEnvironment.a();
                    for (String str3 : a2) {
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(Integer.valueOf(com.oplus.gallery.standard_lib.file.utils.a.e(str3 + ((String) it2.next()))));
                        }
                    }
                    aVar.c(arrayList2);
                    aVar.e(arrayList);
                    String str4 = (String) d.getFirst();
                    if (!TextUtils.isEmpty(str4)) {
                        List list = (List) hashMap.get(str4);
                        if (list == null) {
                            list = new ArrayList();
                        }
                        list.add(aVar);
                        hashMap.put(str4, list);
                    }
                    hashMap2.put((String) d.getFirst(), (String) d.getSecond());
                    it.remove();
                }
            }
        }
    }

    @NonNull
    public static String[] c() {
        String[] d = avj.d(false);
        int length = d.length;
        String[] d2 = avj.d(true);
        int length2 = d2.length;
        int i = length + length2 + 2;
        String[] strArr = new String[i];
        System.arraycopy(d2, 0, strArr, 0, length2);
        oj5 oj5 = oj5.i;
        strArr[length2] = oj5.e();
        System.arraycopy(d, 0, strArr, length2 + 1, length);
        strArr[i - 1] = oj5.d();
        return strArr;
    }

    public static Pair d(String str, String str2, HashSet hashSet, String str3) {
        String str4;
        if (!str2.startsWith(str3)) {
            return null;
        }
        int length = str3.length();
        String substring = str2.substring(length);
        if (!hashSet.contains(substring)) {
            str4 = null;
            substring = null;
        } else if (str.length() > length) {
            str4 = str.substring(length);
        } else {
            str4 = null;
        }
        if (substring == null || str4 == null) {
            return null;
        }
        return new Pair(substring, str4);
    }

    public static boolean e(List<a> list) {
        for (a aVar : list) {
            if (aVar != null && (aVar.d & 8) == 8) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:101:0x02fe  */
    /* JADX WARNING: Removed duplicated region for block: B:147:0x041b  */
    /* JADX WARNING: Removed duplicated region for block: B:153:0x0447  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x00a9  */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x0322 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.ci0 f() {
        /*
        // Method dump skipped, instructions count: 1167
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.v1b.f():com.oplus.aiunit.vision.ci0");
    }

    public static void g(SparseArray sparseArray, LinkedHashMap linkedHashMap) {
        for (int i = 0; i < sparseArray.size(); i++) {
            b bVar = (b) sparseArray.valueAt(i);
            String lowerCase = bVar.c.toLowerCase();
            a aVar = (a) linkedHashMap.get(lowerCase);
            if (aVar != null) {
                h(aVar, bVar);
            } else {
                for (String str : OplusEnvironment.a()) {
                    StringBuilder a2 = wdo.a(str);
                    a2.append(bVar.c);
                    bVar.a(com.oplus.gallery.standard_lib.file.utils.a.e(a2.toString()));
                }
                a aVar2 = new a(com.oplus.gallery.standard_lib.file.utils.a.e(lowerCase), 1, bVar.b, bVar.c);
                h(aVar2, bVar);
                linkedHashMap.put(lowerCase, aVar2);
            }
        }
    }

    public static void h(a aVar, b bVar) {
        aVar.c(bVar.e);
        aVar.a(bVar);
        j(aVar, bVar);
    }

    public static void i(a aVar, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a aVar2 = (a) it.next();
            if (aVar2 != null) {
                aVar.e(aVar2.f);
                aVar.c(aVar2.e);
                Iterator it2 = aVar2.g.iterator();
                while (it2.hasNext()) {
                    b bVar = (b) it2.next();
                    if (bVar != null) {
                        h(aVar, bVar);
                    }
                }
            }
        }
    }

    public static void j(a aVar, b bVar) {
        aVar.f(aVar.i + bVar.g);
        aVar.g(aVar.h + bVar.f);
        CoverItem coverItem = aVar.n;
        if (coverItem == null || dm0.q(coverItem, bVar.n, aVar.p, aVar.f13970a)) {
            aVar.n = bVar.n;
        }
    }

    public static Cursor k() {
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        Pattern pattern = m65.f7057a;
        aVar.f = String.format(Locale.US, kj0.g, "(invalid IN (0,4)) AND (((cshot_id = 0 )) OR (_id IN ( SELECT local_media._id FROM local_media WHERE (cshot_id != 0 ) GROUP BY cshot_id HAVING _data =  MIN (_data))))");
        aVar.h = new e93();
        return (Cursor) aVar.a().a();
    }

    public static Triple<SparseArray<b>, SparseArray<b>, Long> l(Cursor cursor) {
        SparseArray sparseArray = new SparseArray();
        SparseArray sparseArray2 = new SparseArray();
        int columnIndex = cursor.getColumnIndex("maxModifiedTime");
        int columnIndex2 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME);
        LinkedHashMap g = dm0.g(cursor);
        long j = 0;
        while (cursor.moveToNext()) {
            int i = cursor.getInt(10);
            j = Math.max(cursor.getLong(columnIndex), j);
            String string = cursor.getString(columnIndex2);
            if (m65.I(cursor.getLong(17))) {
                String string2 = cursor.getString(2);
                Pattern pattern = jyl.f6094a;
                if (string == null) {
                    string = "";
                }
                b bVar = new b(i, string, com.oplus.gallery.standard_lib.file.utils.a.j(string2), com.oplus.gallery.standard_lib.file.utils.a.n(string2));
                bVar.c(cursor, g);
                sparseArray2.put(i, bVar);
            } else {
                String string3 = cursor.getString(2);
                Pattern pattern2 = jyl.f6094a;
                if (string == null) {
                    string = "";
                }
                b bVar2 = new b(i, string, com.oplus.gallery.standard_lib.file.utils.a.j(string3), com.oplus.gallery.standard_lib.file.utils.a.n(string3));
                bVar2.c(cursor, g);
                sparseArray.put(i, bVar2);
            }
        }
        return new Triple<>(sparseArray, sparseArray2, Long.valueOf(j));
    }
}
