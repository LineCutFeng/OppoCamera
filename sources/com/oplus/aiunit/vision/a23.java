package com.oplus.aiunit.vision;

import android.database.Cursor;
import android.text.TextUtils;
import com.oplus.aiunit.vision.md7;
import com.oplus.aiunit.vision.yjj;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CaptionRetrieval.kt */
/* loaded from: classes7.dex */
public final class a23 implements jka<n13, r13<? extends n13>> {

    /* renamed from: a  reason: collision with root package name */
    public final q03 f1757a;
    public final pma b;
    public zcd<n13> c;
    public final md7 d = md7.a.f7140a;

    public a23(q03 q03, pma pma) {
        Intrinsics.checkNotNullParameter(q03, "proxy");
        Intrinsics.checkNotNullParameter(pma, "mSqliteAbility");
        this.f1757a = q03;
        this.b = pma;
    }

    @Override // com.oplus.aiunit.vision.jka
    public final zcd<n13> a() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.jka
    public final add<r13<? extends n13>> b() {
        ArrayList arrayList;
        ArrayList arrayList2;
        String str;
        add<r13<? extends n13>> add;
        HashMap hashMap;
        String str2;
        Future future;
        ExecutionException e;
        String str3;
        TimeoutException e2;
        InterruptedException e3;
        long currentTimeMillis;
        String str4;
        String str5 = "[retrieve] ";
        String str6 = ", failed.";
        q8l q8l = q8l.c;
        z8l z8l = z8l.c;
        s4j s4j = s4j.c;
        add<r13<? extends n13>> add2 = new add<>();
        zcd<n13> zcd = this.c;
        if (zcd == null || (arrayList = zcd.f12935a) == null) {
            return add2;
        }
        HashMap hashMap2 = new HashMap();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            n13 n13 = (n13) it.next();
            Future submit = this.d.f7139a.submit(new Callable(this) { // from class: com.oplus.aiunit.vision.z13
                public final /* synthetic */ a23 b;

                {
                    this.b = r2;
                }

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    boolean z;
                    Iterator it2;
                    long j;
                    String str7;
                    String str8;
                    n13 n132;
                    int i;
                    int i2;
                    u43 u43;
                    Unit unit;
                    Unit unit2;
                    skj n;
                    Unit unit3;
                    LinkedHashMap linkedHashMap;
                    Unit unit4;
                    n13 n133 = n13.this;
                    Intrinsics.checkNotNullParameter(n133, "$request");
                    a23 a23 = this.b;
                    Intrinsics.checkNotNullParameter(a23, "this$0");
                    String str9 = "CaptionRetrieval";
                    if (n133.a() == 2) {
                        u43 u432 = (u43) n133;
                        a23.getClass();
                        v43 v43 = new v43();
                        Intrinsics.checkNotNullParameter(u432, "<set-?>");
                        v43.c = u432;
                        v43.b = u432.c;
                        v43.f3857a = u432.b;
                        v43.e = a23.b;
                        try {
                            Cursor c = a23.c(u432);
                            Cursor cursor = c;
                            if (cursor != null && cursor.getCount() > 0) {
                                int columnIndex = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
                                int columnIndex2 = cursor.getColumnIndex("_id");
                                int columnIndex3 = cursor.getColumnIndex("media_type");
                                int columnIndex4 = cursor.getColumnIndex("datetaken");
                                int columnIndex5 = cursor.getColumnIndex("score");
                                xt0 xt0 = null;
                                while (cursor.moveToNext()) {
                                    xt0 xt02 = new xt0(0, 0, 0.0f, 0.0f, GalleryOpenProvider.TYPE_RECOMMEND_ALL);
                                    xt02.b = cursor.getInt(columnIndex);
                                    xt02.f12256a = cursor.getInt(columnIndex2);
                                    xt02.c = cursor.getInt(columnIndex3);
                                    xt02.d = cursor.getLong(columnIndex4);
                                    if (columnIndex5 >= 0) {
                                        xt02.h = cursor.getFloat(columnIndex5) + u432.h;
                                    } else {
                                        xt02.h = u432.h + 0.9f;
                                    }
                                    xt02.i = xt02.h;
                                    if (xt0 == null || xt02.f12256a < xt0.f12256a) {
                                        xt0 = xt02;
                                    }
                                    v43.d.add(xt02);
                                }
                                v43.g = xt0;
                            }
                            Unit unit5 = Unit.INSTANCE;
                            CloseableKt.closeFinally(c, null);
                        } catch (Exception e4) {
                            yzb.c(str9, "[retrieve] retrieve failed", e4);
                        }
                        String simpleName = u43.class.getSimpleName();
                        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                        ng1.a(simpleName, lda.b("sql = ", u432.f), v43.d);
                        return CollectionsKt.listOf(v43);
                    }
                    o03 o03 = null;
                    int i3 = 1;
                    if (n133.a() != 1) {
                        return CollectionsKt.emptyList();
                    }
                    a23.getClass();
                    long currentTimeMillis2 = System.currentTimeMillis();
                    List listOf = CollectionsKt.listOf((o03) n133);
                    q03 q03 = a23.f1757a;
                    q03.getClass();
                    Intrinsics.checkNotNullParameter(listOf, "requests");
                    ArrayList arrayList4 = new ArrayList();
                    m5a m5a = q03.f8765a;
                    if (m5a == null || !pq4.f8611a.f || !q03.d) {
                        z = false;
                    } else {
                        z = true;
                    }
                    q8l q8l2 = q8l.c;
                    o4j o4j = o4j.c;
                    String str10 = "CaptionEngineProxy";
                    if (!z) {
                        yzb.h(str10, "[search] CaptionEngine disabled.");
                        Lazy<yjj> lazy = yjj.b;
                        yjj.b.a().b(o4j, z8l.c, q8l2, -1, "[search] CaptionEngine disabled.");
                    } else {
                        if (m5a != null) {
                            m5a.m();
                        }
                        Iterator it3 = listOf.iterator();
                        while (it3.hasNext()) {
                            n13 n134 = (n13) it3.next();
                            long currentTimeMillis3 = System.currentTimeMillis();
                            int size = arrayList4.size();
                            if (n134.a() == i3) {
                                if (n134 instanceof o03) {
                                    o03 = (o03) n134;
                                }
                                if (o03 != null) {
                                    m5a m5a2 = q03.f8765a;
                                    if (m5a2 == null || (n = m5a2.n(o03.c)) == null) {
                                        it2 = it3;
                                        str7 = str9;
                                        j = currentTimeMillis2;
                                        i = size;
                                        n132 = n134;
                                        str8 = str10;
                                    } else {
                                        long[] jArr = n.b;
                                        int length = jArr.length;
                                        it2 = it3;
                                        float[] fArr = n.c;
                                        if (length != fArr.length) {
                                            yzb.h(str10, "[processEmbeddingSearch] Invalid arrays: idSize=" + jArr.length + ", scoreSize=" + fArr.length);
                                            q03.a(o03, n, CollectionsKt.emptyList(), arrayList4, 1);
                                            str7 = str9;
                                            j = currentTimeMillis2;
                                            str8 = str10;
                                            i = size;
                                            n132 = n134;
                                        } else {
                                            int i4 = size;
                                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                            Iterator it4 = CollectionsKt.zip(ArraysKt.toList(jArr), ArraysKt.toList(fArr)).iterator();
                                            while (it4.hasNext()) {
                                                Object next = it4.next();
                                                Integer valueOf = Integer.valueOf((int) (((Number) ((Pair) next).component1()).longValue() / ((long) 100000000)));
                                                Object obj = linkedHashMap2.get(valueOf);
                                                if (obj == null) {
                                                    obj = new ArrayList();
                                                    linkedHashMap2.put(valueOf, obj);
                                                }
                                                ((List) obj).add(next);
                                                it4 = it4;
                                                n134 = n134;
                                                i4 = i4;
                                            }
                                            List list = (List) linkedHashMap2.get(1);
                                            if (list != null) {
                                                linkedHashMap = linkedHashMap2;
                                                str7 = str9;
                                                i = i4;
                                                j = currentTimeMillis2;
                                                n132 = n134;
                                                str8 = str10;
                                                q03.a(o03, n, list, arrayList4, 1);
                                                unit3 = Unit.INSTANCE;
                                            } else {
                                                str7 = str9;
                                                linkedHashMap = linkedHashMap2;
                                                i = i4;
                                                j = currentTimeMillis2;
                                                str8 = str10;
                                                n132 = n134;
                                                unit3 = null;
                                            }
                                            if (unit3 == null) {
                                                q03.a(o03, n, CollectionsKt.emptyList(), arrayList4, 1);
                                            }
                                            List list2 = (List) linkedHashMap.get(2);
                                            if (list2 != null) {
                                                q03.a(o03, n, list2, arrayList4, 2);
                                                unit4 = Unit.INSTANCE;
                                            } else {
                                                unit4 = null;
                                            }
                                            if (unit4 == null) {
                                                q03.a(o03, n, CollectionsKt.emptyList(), arrayList4, 2);
                                            }
                                        }
                                    }
                                    unit2 = Unit.INSTANCE;
                                } else {
                                    it2 = it3;
                                    str7 = str9;
                                    j = currentTimeMillis2;
                                    i = size;
                                    n132 = n134;
                                    str8 = str10;
                                    unit2 = null;
                                }
                                if (unit2 == null) {
                                    yzb.h(str8, "[search] Failed to cast request to CaptionEmbeddingRequest, rawQuery: " + n132.f3427a);
                                }
                            } else {
                                it2 = it3;
                                str7 = str9;
                                j = currentTimeMillis2;
                                i = size;
                                n132 = n134;
                                str8 = str10;
                                if (n132 instanceof u43) {
                                    u43 = (u43) n132;
                                } else {
                                    u43 = null;
                                }
                                if (u43 != null) {
                                    v43 v432 = new v43();
                                    Intrinsics.checkNotNullParameter(u43, "<set-?>");
                                    v432.c = u43;
                                    v432.b = u43.d;
                                    v432.f3857a = u43.b;
                                    v432.e = q03.b;
                                    m5a m5a3 = q03.f8765a;
                                    if (m5a3 != null) {
                                        m5a3.t0();
                                    }
                                    String simpleName2 = u43.class.getSimpleName();
                                    Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
                                    ng1.a(simpleName2, lda.b("query = ", u43.c), v432.d);
                                    arrayList4.add(v432);
                                    unit = Unit.INSTANCE;
                                } else {
                                    unit = null;
                                }
                                if (unit == null) {
                                    yzb.h(str8, "[search] Failed to cast request to CaptionTextRequest, rawQuery: " + n132.f3427a);
                                }
                            }
                            int size2 = arrayList4.size();
                            int i5 = size2 - i;
                            if (size2 < i || i >= arrayList4.size()) {
                                int size3 = arrayList4.size();
                                StringBuilder a2 = bl2.a("[logSearchResult] Invalid response count: before=", i, ", after=", size2, ", listSize=");
                                a2.append(size3);
                                yzb.h(str8, a2.toString());
                                i2 = 0;
                            } else {
                                i2 = 0;
                                for (r13 r13 : arrayList4.subList(i, size2)) {
                                    i2 += r13.d.size();
                                }
                            }
                            String str11 = n132.f3427a;
                            int a3 = n132.a();
                            String str12 = n132.c;
                            String f = yzb.f(currentTimeMillis3);
                            StringBuilder b = xr4.b("[search] rawQuery: ", str11, ", captionRetrievalType: ", a3, ", query: ");
                            q2o.a(b, str12, ", responseCount: ", i5, ", totalDataSize: ");
                            b.append(i2);
                            b.append(", ");
                            b.append(f);
                            yzb.a(str8, b.toString());
                            o03 = null;
                            i3 = 1;
                            it3 = it2;
                            str10 = str8;
                            str9 = str7;
                            currentTimeMillis2 = j;
                        }
                    }
                    yzb.a(str9, "[retrieve] " + yzb.f(currentTimeMillis2) + ", responses size: " + arrayList4.size());
                    Lazy<yjj> lazy2 = yjj.b;
                    yjj.b.a().b(o4j, d9l.c, q8l2, System.currentTimeMillis() - currentTimeMillis2, bic.a("[retrieve] finished. responses size: ", arrayList4.size()));
                    return arrayList4;
                }
            });
            Intrinsics.checkNotNullExpressionValue(submit, "submit(...)");
            arrayList3.add(submit);
            hashMap2.put(submit, n13);
        }
        Iterator it2 = arrayList3.iterator();
        while (true) {
            boolean hasNext = it2.hasNext();
            arrayList2 = add2.f1877a;
            if (!hasNext) {
                break;
            }
            Future future2 = (Future) it2.next();
            try {
                try {
                    currentTimeMillis = System.currentTimeMillis();
                    try {
                        Map<Integer, u8j> map = mt0.f7319a;
                        try {
                            try {
                                List list = (List) future2.get(pq4.f8611a.E, TimeUnit.MILLISECONDS);
                                Intrinsics.checkNotNull(list);
                                if (!list.isEmpty()) {
                                    try {
                                        str4 = st0.h(((r13) list.get(0)).f3857a);
                                    } catch (ExecutionException e4) {
                                        e = e4;
                                        str = str5;
                                        add = add2;
                                        hashMap = hashMap2;
                                        str2 = str6;
                                        future = future2;
                                        String str7 = "[retrieve] request: " + hashMap.get(future) + ", thread: " + mr4.a() + str2;
                                        yzb.i("CaptionRetrieval", str7, e);
                                        Lazy<yjj> lazy = yjj.b;
                                        yjj a2 = yjj.b.a();
                                        String a3 = eq.a(str7, e.getMessage());
                                        str6 = str2;
                                        a2.b(s4j, z8l, q8l, -1, a3);
                                        hashMap2 = hashMap;
                                        add2 = add;
                                        str5 = str;
                                    }
                                } else {
                                    str4 = "";
                                }
                                arrayList2.addAll(list);
                                yzb.a("CaptionRetrieval", str5 + str4 + yzb.f(currentTimeMillis));
                                Lazy<yjj> lazy2 = yjj.b;
                                str = str5;
                                hashMap = hashMap2;
                                str3 = str6;
                                future = future2;
                                add = add2;
                            } catch (ExecutionException e5) {
                                e = e5;
                                str = str5;
                                add = add2;
                                hashMap = hashMap2;
                                str3 = str6;
                                future = future2;
                            }
                        } catch (InterruptedException e6) {
                            e3 = e6;
                            str = str5;
                            add = add2;
                            hashMap = hashMap2;
                            str3 = str6;
                            future = future2;
                        } catch (TimeoutException e7) {
                            e2 = e7;
                            str = str5;
                            add = add2;
                            hashMap = hashMap2;
                            str3 = str6;
                            future = future2;
                        }
                    } catch (ExecutionException e8) {
                        e = e8;
                        str = str5;
                        str3 = str6;
                        hashMap = hashMap2;
                        future = future2;
                        add = add2;
                    }
                } catch (ExecutionException e9) {
                    e = e9;
                    str = str5;
                    hashMap = hashMap2;
                    add = add2;
                }
            } catch (InterruptedException e10) {
                e3 = e10;
                str = str5;
                str3 = str6;
                hashMap = hashMap2;
                future = future2;
                add = add2;
            } catch (TimeoutException e11) {
                e2 = e11;
                str = str5;
                str3 = str6;
                hashMap = hashMap2;
                future = future2;
                add = add2;
            }
            try {
                yjj.b.a().b(s4j, z8l, q8l, System.currentTimeMillis() - currentTimeMillis, str5 + str4);
            } catch (InterruptedException e12) {
                e3 = e12;
                String str8 = "[retrieve] request: " + hashMap.get(future) + ", thread: " + mr4.a() + ", InterruptedException failed.";
                yzb.i("CaptionRetrieval", str8, e3);
                Lazy<yjj> lazy3 = yjj.b;
                yjj.b.a().b(s4j, z8l, q8l, -1, eq.a(str8, e3.getMessage()));
                Thread.currentThread().interrupt();
                hashMap2 = hashMap;
                str6 = str3;
                add2 = add;
                str5 = str;
            } catch (ExecutionException e13) {
                e = e13;
                str2 = str3;
                String str7 = "[retrieve] request: " + hashMap.get(future) + ", thread: " + mr4.a() + str2;
                yzb.i("CaptionRetrieval", str7, e);
                Lazy<yjj> lazy = yjj.b;
                yjj a2 = yjj.b.a();
                String a3 = eq.a(str7, e.getMessage());
                str6 = str2;
                a2.b(s4j, z8l, q8l, -1, a3);
                hashMap2 = hashMap;
                add2 = add;
                str5 = str;
            } catch (TimeoutException e14) {
                e2 = e14;
                Object obj = hashMap.get(future);
                String a4 = mr4.a();
                StringBuilder sb = new StringBuilder("[retrieve] request: ");
                sb.append(obj);
                sb.append(", thread: ");
                sb.append(a4);
                str6 = str3;
                sb.append(str6);
                String sb2 = sb.toString();
                yzb.i("CaptionRetrieval", sb2, e2);
                Lazy<yjj> lazy4 = yjj.b;
                yjj.b.a().b(s4j, z8l, q8l, -1, eq.a(sb2, e2.getMessage()));
                hashMap2 = hashMap;
                add2 = add;
                str5 = str;
            }
            hashMap2 = hashMap;
            str6 = str3;
            add2 = add;
            str5 = str;
        }
        int i = 0;
        Iterator it3 = arrayList2.iterator();
        v43 v43 = null;
        while (it3.hasNext()) {
            r13 r13 = (r13) it3.next();
            if (r13 instanceof v43) {
                i++;
                if (v43 == null) {
                    v43 = (v43) r13;
                } else {
                    v43.d.addAll(r13.d);
                    it3.remove();
                }
            }
        }
        if (v43 != null) {
            v43.h = i;
        }
        return add2;
    }

    public final Cursor c(u43 u43) {
        if (TextUtils.isEmpty(u43.f)) {
            return null;
        }
        String h = st0.h(u43.b);
        String str = u43.f;
        yzb.a("CaptionRetrieval", "[buildCursor] " + h + ", querySQL: " + str);
        return this.b.a(u43.f);
    }
}
