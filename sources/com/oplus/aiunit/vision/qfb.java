package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gfi;
import com.oplus.aiunit.vision.r0m;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Job;

/* compiled from: KeywordCacheManager.kt */
@SourceDebugExtension({"SMAP\nKeywordCacheManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KeywordCacheManager.kt\ncom/oplus/gallery/framework/abilities/search/cache/KeywordCacheManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,464:1\n1855#2,2:465\n1855#2,2:469\n1855#2:471\n1856#2:474\n215#3,2:467\n37#4,2:472\n*S KotlinDebug\n*F\n+ 1 KeywordCacheManager.kt\ncom/oplus/gallery/framework/abilities/search/cache/KeywordCacheManager\n*L\n118#1:465,2\n216#1:469,2\n239#1:471\n239#1:474\n185#1:467,2\n249#1:472,2\n*E\n"})
/* loaded from: classes9.dex */
public final class qfb {

    /* renamed from: a  reason: collision with root package name */
    public final Context f8969a;
    public final hw8 b;
    public final nt7 c;
    public final mfb d = new mfb();
    public Job e;
    public CopyOnWriteArraySet<a> f;

    /* compiled from: KeywordCacheManager.kt */
    /* loaded from: classes9.dex */
    public interface a {
        void a();
    }

    /* compiled from: KeywordCacheManager.kt */
    @SourceDebugExtension({"SMAP\nKeywordCacheManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KeywordCacheManager.kt\ncom/oplus/gallery/framework/abilities/search/cache/KeywordCacheManager$KeywordCacheUpdateTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,464:1\n1#2:465\n*E\n"})
    /* loaded from: classes9.dex */
    public final class b implements r0m.b<Void> {

        /* renamed from: a  reason: collision with root package name */
        public final mfb f8970a;
        public final int b;
        public final /* synthetic */ qfb c;

        public b(qfb qfb, mfb mfb, int i) {
            Intrinsics.checkNotNullParameter(mfb, "keywordCache");
            this.c = qfb;
            this.f8970a = mfb;
            this.b = i;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.r0m.b
        public final Void a(r0m.c cVar) {
            Object obj;
            List<Integer> list;
            List<Integer> list2;
            Unit unit;
            int i;
            boolean z;
            int i2;
            if (!b(cVar)) {
                long currentTimeMillis = System.currentTimeMillis();
                qi8.d("KeywordCacheUpdateTask.run");
                if ((this.b & 1) != 0) {
                    boolean b = b(cVar);
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    String[] strArr = {"datetaken"};
                    String str = cjj.f2821a;
                    Pattern pattern = m65.f7057a;
                    try {
                        Result.Companion companion = Result.Companion;
                        ebi.a aVar = new ebi.a();
                        aVar.f6623a = 0;
                        aVar.b = 0;
                        aVar.f = strArr;
                        aVar.g = "((cshot_id = 0 ) OR local_media._id IN ( SELECT local_media._id FROM local_media WHERE (cshot_id != 0 ) GROUP BY cshot_id HAVING _data =  MIN (_data)))";
                        aVar.k = "datetaken DESC";
                        aVar.m = new e93();
                        aVar.e.put("DISTINCT", "datetaken");
                        Cursor cursor = (Cursor) new ebi(aVar).a();
                        if (cursor != null) {
                            Cursor cursor2 = cursor;
                            Cursor cursor3 = cursor2;
                            while (cursor3.moveToNext()) {
                                long j = cursor3.getLong(cursor3.getColumnIndex("datetaken"));
                                String b2 = uam.b(j, "yyyy");
                                String b3 = uam.b(j, "MM");
                                if (!TextUtils.isEmpty(b2)) {
                                    try {
                                        Intrinsics.checkNotNull(b2);
                                        i = Integer.parseInt(b2);
                                    } catch (NumberFormatException e) {
                                        kg8.o("Search.KeywordCacheManager", "[queryYearsAndMonth] getYear：NumberFormatException= " + e, null);
                                        i = 0;
                                    }
                                    if (!arrayList.contains(Integer.valueOf(i))) {
                                        arrayList.add(Integer.valueOf(i));
                                    }
                                }
                                Intrinsics.checkNotNull(b3);
                                if (b3.length() > 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    try {
                                        i2 = Integer.parseInt(b3);
                                    } catch (NumberFormatException e2) {
                                        kg8.o("Search.KeywordCacheManager", "[queryYearsAndMonth] getMonth：NumberFormatException= " + e2, null);
                                        i2 = 0;
                                    }
                                    if (!arrayList2.contains(Integer.valueOf(i2))) {
                                        arrayList2.add(Integer.valueOf(i2));
                                    }
                                }
                            }
                            Unit unit2 = Unit.INSTANCE;
                            CloseableKt.closeFinally(cursor2, null);
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        obj = Result.m99constructorimpl(unit);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable r0 = Result.m102exceptionOrNullimpl(obj);
                    if (r0 != null) {
                        kg8.o("Search.KeywordCacheManager", "queryYearsAndMonthOfPhotoing Query valid years in MediaProvider failed!", r0);
                    }
                    hashMap.put("key_month", arrayList2);
                    hashMap.put("key_year", arrayList);
                    List list3 = (List) hashMap.get("key_year");
                    if (list3 != null) {
                        list = Collections.unmodifiableList(list3);
                    } else {
                        list = null;
                    }
                    List list4 = (List) hashMap.get("key_month");
                    if (list4 != null) {
                        list2 = Collections.unmodifiableList(list4);
                    } else {
                        list2 = null;
                    }
                    mfb mfb = this.f8970a;
                    if (b) {
                        list = null;
                    }
                    mfb.f7161a = list;
                    mfb mfb2 = this.f8970a;
                    if (b) {
                        list2 = null;
                    }
                    mfb2.b = list2;
                    if (b) {
                        this.f8970a.j = null;
                    } else {
                        qfb qfb = this.c;
                        qfb.getClass();
                        qfb.d.j = new ConcurrentHashMap<>(qfb.c.e(k25.f()));
                    }
                }
                if ((this.b & 16) != 0) {
                    if (b(cVar)) {
                        this.f8970a.c = null;
                        this.f8970a.d = null;
                    }
                    this.c.d(false);
                    this.c.f();
                }
                if ((this.b & 8) != 0) {
                    if (b(cVar)) {
                        this.f8970a.g = null;
                    } else {
                        this.c.e(false);
                    }
                }
                if ((this.b & 2) != 0) {
                    boolean b4 = b(cVar);
                    mfb mfb3 = this.f8970a;
                    qfb qfb2 = this.c;
                    if (b4) {
                        mfb3.h = null;
                    } else {
                        qfb2.c(false);
                    }
                    if (b4) {
                        mfb3.i = null;
                    } else {
                        qfb2.getClass();
                        qfb2.d.i = new ConcurrentHashMap<>(k25.d());
                    }
                }
                if ((this.b & 4) != 0) {
                    if (b(cVar)) {
                        this.f8970a.k = null;
                    } else {
                        this.c.b(false);
                    }
                }
                if ((this.b & 32) != 0) {
                    if (b(cVar)) {
                        this.f8970a.l = null;
                    } else {
                        qfb qfb3 = this.c;
                        ArrayList e3 = k25.e(qfb3.f8969a);
                        if (e3 != null) {
                            qfb3.d.l = Collections.unmodifiableList(e3);
                        }
                    }
                }
                StringBuilder sb = new StringBuilder("[run] KeywordCacheUpdateTask costTime:");
                kg8 kg8 = kg8.f6299a;
                sb.append(System.currentTimeMillis() - currentTimeMillis);
                kg8.e("Search.KeywordCacheManager", sb.toString(), null);
                qi8.g();
            }
            return null;
        }

        public final boolean b(r0m.c cVar) {
            if (cVar != null) {
                return cVar.isCancelled();
            }
            return false;
        }
    }

    public qfb(Context context, hw8 hw8, nt7 nt7) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hw8, "geoCacheService");
        Intrinsics.checkNotNullParameter(nt7, "festivalSelector");
        this.f8969a = context;
        this.b = hw8;
        this.c = nt7;
    }

    public final void a() {
        CopyOnWriteArraySet<a> copyOnWriteArraySet;
        Context context = this.f8969a;
        if ((xxb.d(context) || xxb.h(context)) && (copyOnWriteArraySet = this.f) != null) {
            for (a aVar : copyOnWriteArraySet) {
                aVar.a();
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:42:0x0140  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x014d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(boolean r21) {
        /*
        // Method dump skipped, instructions count: 739
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qfb.b(boolean):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00ae, code lost:
        r7 = (java.util.List) r3.get(java.lang.Integer.valueOf(r7));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00b8, code lost:
        if (r7 == null) goto L_0x00c0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00ba, code lost:
        kotlin.jvm.internal.Intrinsics.checkNotNull(r9);
        r7.add(r9);
     */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0090 A[Catch: all -> 0x00ce, TryCatch #4 {all -> 0x00da, blocks: (B:11:0x0028, B:13:0x002d, B:41:0x00c8, B:42:0x00d5, B:15:0x004a, B:17:0x0050, B:19:0x0056, B:20:0x006b, B:22:0x0084, B:28:0x0090, B:30:0x00a4, B:35:0x00ae, B:37:0x00ba, B:38:0x00c0, B:40:0x00c6), top: B:72:0x0028 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(boolean r14) {
        /*
        // Method dump skipped, instructions count: 426
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qfb.c(boolean):void");
    }

    public final void d(boolean z) {
        String str;
        boolean z2;
        hw8 hw8 = this.b;
        hw8.getClass();
        this.d.c = Collections.unmodifiableList(new ArrayList(hw8.b.d().values()));
        List<String[]> list = this.d.c;
        if (list != null) {
            HashSet hashSet = new HashSet();
            for (String[] strArr : list) {
                int length = strArr.length;
                for (int i = 1; i < length; i++) {
                    String str2 = strArr[i];
                    if (str2 != null) {
                        str = StringsKt.trim((CharSequence) str2).toString();
                    } else {
                        str = null;
                    }
                    if (str == null || str.length() == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        Locale locale = Locale.getDefault();
                        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                        String lowerCase = str.toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        hashSet.add(lowerCase);
                    }
                }
            }
            this.d.d = Collections.unmodifiableSet(hashSet);
        }
        if (z) {
            a();
        }
    }

    public final void e(boolean z) {
        Throwable th;
        Cursor cursor;
        Exception e;
        mfb mfb = this.d;
        ConcurrentHashMap<Integer, String> concurrentHashMap = mfb.g;
        String str = m99.f7089a;
        HashMap hashMap = new HashMap();
        Cursor cursor2 = null;
        try {
            try {
                String format = String.format(Locale.ENGLISH, " %s != '' OR %s != null ", "person", "person");
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 6;
                aVar.f = new String[]{" DISTINCT group_name AS person,group_id"};
                aVar.g = format;
                aVar.m = new e93();
                cursor = (Cursor) new ebi(aVar).a();
                if (cursor != null) {
                    try {
                        if (cursor.getCount() != 0) {
                            int columnIndex = cursor.getColumnIndex("person");
                            int columnIndex2 = cursor.getColumnIndex("group_id");
                            while (cursor.moveToNext()) {
                                String string = cursor.getString(columnIndex);
                                int i = cursor.getInt(columnIndex2);
                                if (string != null) {
                                    hashMap.put(Integer.valueOf(i), string);
                                }
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        cursor2 = cursor;
                        kg8.o("GroupHelper", "queryAllPersonIdNameMap Exception:", e);
                        yfa.a(cursor2);
                        ConcurrentHashMap<Integer, String> concurrentHashMap2 = new ConcurrentHashMap<>(hashMap);
                        mfb.g = concurrentHashMap2;
                        if (z) {
                            return;
                        }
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
            ConcurrentHashMap<Integer, String> concurrentHashMap2 = new ConcurrentHashMap<>(hashMap);
            mfb.g = concurrentHashMap2;
            if (z && !Intrinsics.areEqual(concurrentHashMap, concurrentHashMap2)) {
                a();
            }
        } catch (Throwable th3) {
            th = th3;
            cursor = cursor2;
        }
    }

    public final void f() {
        ArrayList<String> arrayList;
        boolean z;
        efh efh = efh.f3663a;
        synchronized (efh.b) {
            long currentTimeMillis = System.currentTimeMillis();
            String format = String.format(Locale.ENGLISH, " SELECT %s, %s FROM %s ", "name", "alias", "poi_route");
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 2;
            aVar.b = 7;
            aVar.h = new e93();
            aVar.f = format;
            aVar.g = null;
            gfi a2 = aVar.a();
            arrayList = new ArrayList();
            Cursor cursor = (Cursor) j35.b.d(a2);
            if (cursor == null || cursor.getCount() <= 0) {
                if (cursor != null) {
                    cursor.close();
                }
                kg8.c("PoiDBHelper", 3, new Function0(currentTimeMillis) { // from class: com.oplus.aiunit.vision.cgh

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ long f2789a;

                    {
                        this.f2789a = r1;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        StringBuilder sb = new StringBuilder("[getAllAddress] costTime:");
                        kg8 kg8 = kg8.f6299a;
                        return gg8.a(System.currentTimeMillis(), this.f2789a, sb);
                    }
                });
            } else {
                int columnIndex = cursor.getColumnIndex("name");
                int columnIndex2 = cursor.getColumnIndex("alias");
                while (cursor.moveToNext()) {
                    String string = cursor.getString(columnIndex);
                    String string2 = cursor.getString(columnIndex2);
                    if (string != null && !string.isEmpty()) {
                        arrayList.add(string);
                    }
                    if (string2 != null && !string2.isEmpty()) {
                        arrayList.addAll(Arrays.asList(string2.split(",")));
                    }
                }
                cursor.close();
            }
        }
        Intrinsics.checkNotNullExpressionValue(arrayList, "getAllAddress(...)");
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (String str : arrayList) {
            String obj = StringsKt.trim((CharSequence) str).toString();
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = obj.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                hashSet.add(lowerCase);
                ArrayList arrayList3 = new ArrayList(7);
                arrayList3.add(lowerCase);
                for (int i = 1; i < 6; i++) {
                    arrayList3.add("");
                }
                arrayList3.add(lowerCase);
                arrayList2.add(arrayList3.toArray(new String[0]));
            }
        }
        this.d.e = Collections.unmodifiableSet(hashSet);
        this.d.f = Collections.unmodifiableList(arrayList2);
    }
}
