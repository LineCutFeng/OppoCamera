package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.icu.util.Calendar;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gfi;
import com.oplus.aiunit.vision.r0m;
import com.oplus.gallery.framework.datatmp.R$string;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import com.videoeditor.requestconverter.utils.TextUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* compiled from: MemoriesScannerHelper.java */
/* loaded from: classes8.dex */
public final class ovc {

    /* compiled from: MemoriesScannerHelper.java */
    /* loaded from: classes8.dex */
    public class a implements s7a<Void, ContentValues> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Map.Entry f8240a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(Map.Entry entry) {
            this.f8240a = entry;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.s7a
        public final ContentValues convert(Void r1) {
            return (ContentValues) this.f8240a.getValue();
        }
    }

    /* compiled from: MemoriesScannerHelper.java */
    /* loaded from: classes8.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public long f8241a;
        public long b;

        public final String toString() {
            return "mStart:" + uam.j(this.f8241a) + ",mEnd:" + uam.j(this.b);
        }
    }

    /* compiled from: MemoriesScannerHelper.java */
    /* loaded from: classes8.dex */
    public static class c {

        /* compiled from: MemoriesScannerHelper.java */
        /* loaded from: classes8.dex */
        public class a implements Comparator<Long> {
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // java.util.Comparator
            public final int compare(Long l, Long l2) {
                return l.compareTo(l2);
            }
        }

        public static String a(ArrayList<Long> arrayList) {
            if (arrayList == null || arrayList.isEmpty()) {
                return null;
            }
            Collections.sort(arrayList, new a());
            StringBuilder sb = new StringBuilder();
            Iterator<Long> it = arrayList.iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append(",");
            }
            sb.deleteCharAt(sb.length() - 1);
            return sb.toString();
        }
    }

    public static ArrayList a(HashMap hashMap, int i) {
        HashMap hashMap2 = new HashMap();
        for (Map.Entry entry : hashMap.entrySet()) {
            String str = (String) entry.getKey();
            ArrayList arrayList = (ArrayList) entry.getValue();
            if (arrayList != null && arrayList.size() == i) {
                ArrayList arrayList2 = (ArrayList) hashMap2.get(arrayList);
                if (arrayList2 == null) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(str);
                    hashMap2.put(arrayList, arrayList3);
                } else {
                    arrayList2.add(str);
                }
            }
        }
        ArrayList arrayList4 = new ArrayList(hashMap2.entrySet());
        Collections.sort(arrayList4, new nvc());
        return arrayList4;
    }

    public static int b(long j, long j2) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date(j));
        long f = f(instance);
        instance.setTime(new Date(j2));
        return (int) (Math.abs(f(instance) - f) / TextUtil.ONE_DAY);
    }

    public static b c(List<qlc> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        b bVar = new b();
        for (qlc qlc : list) {
            long q = qlc.q();
            long j = bVar.f8241a;
            if (j == 0 || j > q) {
                bVar.f8241a = q;
            }
            long j2 = bVar.b;
            if (j2 == 0 || j2 < q) {
                bVar.b = q;
            }
        }
        return bVar;
    }

    public static b d(ArrayList arrayList) {
        Cursor cursor;
        Exception e;
        Throwable th;
        Throwable th2;
        b bVar = new b();
        Cursor cursor2 = null;
        try {
            String[] strArr = {"MIN(datetaken)", "MAX(datetaken)"};
            StringBuilder sb = new StringBuilder();
            sb.append("_id IN (");
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                sb.append(((fue) it.next()).b);
                sb.append(",");
            }
            int lastIndexOf = sb.lastIndexOf(",");
            if (lastIndexOf != -1) {
                sb.deleteCharAt(lastIndexOf);
            }
            sb.append(")");
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.f = strArr;
            aVar.g = sb.toString();
            aVar.m = new e93();
            cursor = (Cursor) new ebi(aVar).a();
        } catch (Exception e2) {
            e = e2;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            th2 = th;
            cursor = cursor2;
            yfa.a(cursor);
            throw th2;
        }
        if (cursor != null) {
            try {
            } catch (Exception e3) {
                e = e3;
                try {
                    kg8.K("MemoriesScannerHelper", "getDateRangeOfPathList exception:" + e, null);
                    yfa.a(cursor);
                    return bVar;
                } catch (Throwable th4) {
                    cursor2 = cursor;
                    th = th4;
                    th2 = th;
                    cursor = cursor2;
                    yfa.a(cursor);
                    throw th2;
                }
            } catch (Throwable th5) {
                th2 = th5;
                yfa.a(cursor);
                throw th2;
            }
            if (cursor.getCount() != 0) {
                if (cursor.moveToNext()) {
                    bVar.f8241a = cursor.getLong(cursor.getColumnIndexOrThrow("MIN(datetaken)"));
                    bVar.b = cursor.getLong(cursor.getColumnIndexOrThrow("MAX(datetaken)"));
                }
                yfa.a(cursor);
                return bVar;
            }
        }
        yfa.a(cursor);
        return bVar;
    }

    public static long e(Calendar calendar) {
        calendar.set(11, 23);
        calendar.set(12, 59);
        calendar.set(13, 59);
        calendar.set(14, 999);
        return calendar.getTime().getTime();
    }

    public static long f(Calendar calendar) {
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTime().getTime();
    }

    public static int g(long j, long j2) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date(j));
        long f = f(instance);
        instance.setTime(new Date(j2));
        return (int) ((f(instance) - f) / TextUtil.ONE_DAY);
    }

    public static b h(int i) {
        b bVar = new b();
        Calendar instance = Calendar.getInstance();
        if (i > 0) {
            instance.add(5, 1);
            bVar.f8241a = f(instance);
            instance.add(5, i - 1);
            bVar.b = e(instance);
        } else if (i < 0) {
            instance.add(5, i);
            bVar.f8241a = f(instance);
            instance.add(5, -1 - i);
            bVar.b = e(instance);
        } else {
            bVar.f8241a = f(instance);
            bVar.b = e(instance);
        }
        return bVar;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:51:0x0073 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:42:0x000d */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:53:0x0073 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r3v0. Raw type applied. Possible types: java.util.LinkedHashMap, java.util.LinkedHashMap<com.oplus.aiunit.vision.ovc$b, java.lang.Integer>, java.util.AbstractMap */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public static LinkedHashMap<b, Integer> i(Context context, int i, int i2) {
        Throwable th;
        Exception e;
        int i3;
        Cursor cursor;
        b bVar = 0;
        if (context == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            try {
                String r = gvc.r(context);
                String str = r.replace("_data ", "local_media._data ") + " AND scene_id = " + i2 + " AND " + cjj.f2821a;
                gfi.a aVar = new gfi.a();
                i3 = 0;
                aVar.f6623a = 0;
                aVar.b = 20;
                aVar.h = new e93();
                aVar.f = "SELECT local_media.datetaken FROM local_media INNER JOIN scan_label ON local_media._data=scan_label._data WHERE " + str;
                aVar.g = null;
                cursor = (Cursor) j35.b.d(aVar.a());
            } catch (Exception e2) {
                e = e2;
            }
            if (cursor != null) {
                try {
                } catch (Exception e3) {
                    e = e3;
                    bVar = cursor;
                    kg8.I("MemoriesScannerHelper", "getItemDataRangeSizeByLabelId exception:" + e);
                    yfa.a(bVar);
                    return linkedHashMap;
                } catch (Throwable th2) {
                    th = th2;
                    bVar = cursor;
                    yfa.a(bVar);
                    throw th;
                }
                if (cursor.getCount() != 0) {
                    int columnIndex = cursor.getColumnIndex("datetaken");
                    while (cursor.moveToNext()) {
                        long j = cursor.getLong(columnIndex);
                        bVar = bVar;
                        if (bVar == 0) {
                            bVar = m(j);
                        }
                        if (j < bVar.f8241a || j > bVar.b) {
                            if (i3 >= i) {
                                linkedHashMap.put(bVar, Integer.valueOf(i3));
                            }
                            bVar = m(j);
                            i3 = 1;
                        } else {
                            i3++;
                        }
                    }
                    if (bVar != 0 && i3 >= i) {
                        linkedHashMap.put(bVar, Integer.valueOf(i3));
                    }
                    yfa.a(cursor);
                    return linkedHashMap;
                }
            }
            yfa.a(cursor);
            return linkedHashMap;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static String j(Context context, long j, long j2, int i) {
        StringBuilder sb = new StringBuilder();
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(j);
        Calendar instance2 = Calendar.getInstance();
        instance2.setTimeInMillis(j2);
        if (i == 1006 || i == 1007) {
            sb.append(uam.w(new Date(j)));
        } else if (i == 1004) {
            sb.append(uam.k(context, j));
        } else if (i != 1001 && i != 1002 && i != 1003 && i != 1005 && instance.get(1) != instance2.get(1)) {
            sb.append(uam.w(new Date(j)));
            sb.append(context.getResources().getString(R$string.model_memory_title_time_middle));
            sb.append(uam.w(new Date(j2)));
        } else if (instance.get(2) == instance2.get(2)) {
            if (instance.get(5) == instance2.get(5)) {
                sb.append(uam.v(new Date(j)));
            } else {
                sb.append(uam.k(context, j));
            }
        } else if (j2 - j <= 2592000000L) {
            sb.append(uam.v(new Date(j)));
            sb.append(context.getResources().getString(R$string.model_memory_title_time_middle));
            sb.append(uam.v(new Date(j2)));
        } else {
            sb.append(uam.k(context, j));
            sb.append(context.getResources().getString(R$string.model_memory_title_time_middle));
            sb.append(uam.k(context, j2));
        }
        return sb.toString();
    }

    public static b k(int i) {
        b bVar = new b();
        Calendar instance = Calendar.getInstance();
        instance.add(2, i);
        instance.set(5, 1);
        bVar.f8241a = f(instance);
        instance.set(5, instance.getActualMaximum(5));
        bVar.b = e(instance);
        return bVar;
    }

    public static int l(long j, long j2) {
        Date date = new Date(j);
        Date date2 = new Date(j2);
        Calendar instance = Calendar.getInstance();
        Calendar instance2 = Calendar.getInstance();
        instance.setTime(date);
        instance2.setTime(date2);
        return Math.abs((instance2.get(2) + ((instance2.get(1) - instance.get(1)) * 12)) - instance.get(2));
    }

    public static b m(long j) {
        b bVar = new b();
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date(j));
        bVar.f8241a = f(instance);
        bVar.b = e(instance);
        return bVar;
    }

    public static b n(int i) {
        b bVar = new b();
        Calendar instance = Calendar.getInstance();
        instance.setFirstDayOfWeek(2);
        int i2 = instance.get(7);
        if (i2 == 1) {
            instance.add(5, -1);
            i2 = instance.get(7);
        }
        instance.add(5, i * 7);
        instance.add(5, instance.getFirstDayOfWeek() - i2);
        bVar.f8241a = f(instance);
        instance.add(5, 6);
        bVar.b = e(instance);
        return bVar;
    }

    public static int o(long j, long j2) {
        int i;
        Date date = new Date(j);
        Date date2 = new Date(j2);
        Calendar instance = Calendar.getInstance();
        Calendar instance2 = Calendar.getInstance();
        instance.setTime(date);
        instance.setFirstDayOfWeek(2);
        instance2.setTime(date2);
        instance2.setFirstDayOfWeek(2);
        int i2 = instance2.get(1) - instance.get(1);
        if (instance.before(instance2)) {
            i = instance2.get(3) + (0 - instance.get(3));
        } else {
            i = instance.get(3) + (0 - instance2.get(3));
            instance = instance2;
        }
        for (int i3 = 0; i3 < Math.abs(i2); i3++) {
            i += instance.getActualMaximum(3);
            instance.add(1, 1);
        }
        return i;
    }

    public static boolean p(Context context) {
        String str;
        int i;
        if (context != null) {
            str = r8j.g(context, null, "last_travel_locale", null);
        } else {
            str = null;
        }
        String locale = Locale.getDefault().toString();
        int i2 = iw8.j.g;
        if (context != null) {
            i = r8j.d(context, null, "userprofile_areaListConfigVersion", 0);
        } else {
            i = 0;
        }
        if (!NetworkMonitor.d || !hh2.f() || !hh2.d() || (Objects.equals(str, locale) && i2 <= i)) {
            kg8.y("MemoriesScannerHelper", "needRefreshExistTravel: not need refresh");
            return false;
        }
        StringBuilder a2 = xdo.a("needRefreshExistTravel, last:", str, ", current:", locale, ", lastVersion: ");
        a2.append(i);
        a2.append(", currentVersion: ");
        a2.append(i2);
        kg8.d("MemoriesScannerHelper", a2.toString());
        return true;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:64:0x01cb */
    /* JADX DEBUG: Multi-variable search result rejected for r3v11, resolved type: int */
    /* JADX DEBUG: Multi-variable search result rejected for r3v13, resolved type: int */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x011a A[Catch: all -> 0x01f0, TryCatch #0 {all -> 0x01f0, blocks: (B:5:0x0038, B:8:0x0040, B:9:0x0063, B:11:0x0069, B:14:0x0081, B:16:0x0087, B:19:0x008c, B:21:0x00a1, B:22:0x00a4, B:26:0x00bb, B:29:0x00c5, B:32:0x00d8, B:34:0x00e9, B:37:0x00f1, B:40:0x0104, B:42:0x0114, B:44:0x011a, B:45:0x0120, B:73:0x01e4), top: B:81:0x0038 }] */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x01e2 A[ORIG_RETURN, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean q(android.content.Context r18) {
        /*
        // Method dump skipped, instructions count: 504
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ovc.q(android.content.Context):boolean");
    }

    public static void r(Context context) {
        if (context == null) {
            kg8.d("MemoriesScannerHelper", "refreshExistTravelAsyn, context is null.");
            return;
        }
        ew4.c(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new r0m.b(context.getApplicationContext(), context) { // from class: com.oplus.aiunit.vision.mvc

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Context f7347a;
            public final /* synthetic */ Context b;

            {
                this.f7347a = r1;
                this.b = r2;
            }

            @Override // com.oplus.aiunit.vision.r0m.b
            public final Object a(r0m.c cVar) {
                Context context2 = this.f7347a;
                if (ovc.p(context2) && ovc.q(context2)) {
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                    Intrinsics.checkNotNullParameter(locale, "locale");
                    Context context3 = this.b;
                    if (context3 != null) {
                        r8j.l(context3, null, "last_travel_locale", locale.toString());
                    }
                    int i = iw8.j.g;
                    if (context3 != null) {
                        r8j.j(context3, null, "userprofile_areaListConfigVersion", i);
                    }
                }
                return null;
            }
        }, null);
    }
}
