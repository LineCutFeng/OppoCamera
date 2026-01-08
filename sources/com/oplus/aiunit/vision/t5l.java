package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.aiunit.vision.md7;
import com.oplus.aiunit.vision.yjj;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import kotlin.Lazy;

/* compiled from: SqliteRetrieval.java */
/* loaded from: classes7.dex */
public final class t5l implements jka<g5l, k5l> {

    /* renamed from: a  reason: collision with root package name */
    public pma f10222a;
    public zcd<g5l> b;
    public ofb c;
    public final md7 d = md7.a.f7140a;

    /* compiled from: SqliteRetrieval.java */
    /* loaded from: classes7.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static final t5l f10223a = new t5l();
    }

    public static int e(List list) {
        boolean z;
        int i;
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            k5l k5l = (k5l) it.next();
            if (k5l == null || (!((i = k5l.f3857a) == 8192 || i == 4096) || k5l.d.isEmpty())) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                i2++;
            }
        }
        return i2;
    }

    @Override // com.oplus.aiunit.vision.jka
    public final zcd<g5l> a() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.jka
    public final add<k5l> b() {
        q8l q8l;
        z8l z8l;
        s4j s4j;
        ArrayList arrayList;
        long j;
        boolean z;
        Future future;
        Exception e;
        InterruptedException e2;
        boolean z2;
        int i;
        yjj a2;
        long currentTimeMillis;
        StringBuilder sb;
        int i2;
        int i3;
        long currentTimeMillis2 = System.currentTimeMillis();
        add<k5l> add = new add<>();
        if (this.f10222a == null) {
            yzb.h("SqliteRetrieval", "[retrieve] mSqliteAbility haven't init.");
            return add;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        boolean z3 = false;
        AtomicInteger atomicInteger = new AtomicInteger(0);
        Iterator it = this.b.f12935a.iterator();
        while (it.hasNext()) {
            g5l g5l = (g5l) it.next();
            Future submit = this.d.f7139a.submit(new Callable(g5l) { // from class: com.oplus.aiunit.vision.q5l
                public final /* synthetic */ g5l b;

                {
                    this.b = r2;
                }

                /* JADX WARNING: Removed duplicated region for block: B:40:0x01c9  */
                @Override // java.util.concurrent.Callable
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public final java.lang.Object call() {
                    /*
                    // Method dump skipped, instructions count: 491
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.q5l.call():java.lang.Object");
                }
            });
            arrayList2.add(submit);
            hashMap.put(submit, g5l);
        }
        Iterator it2 = arrayList2.iterator();
        while (true) {
            boolean hasNext = it2.hasNext();
            q8l = q8l.c;
            z8l = z8l.c;
            s4j = s4j.c;
            arrayList = add.f1877a;
            if (!hasNext) {
                break;
            }
            Future future2 = (Future) it2.next();
            try {
                g5l g5l2 = (g5l) hashMap.get(future2);
                if (g5l2 == null || !((i3 = g5l2.b) == 8192 || i3 == 4096)) {
                    z2 = z3;
                } else {
                    z2 = true;
                }
            } catch (InterruptedException e3) {
                e2 = e3;
                j = currentTimeMillis2;
            } catch (ExecutionException | TimeoutException e4) {
                e = e4;
                j = currentTimeMillis2;
            }
            if (!z2 || atomicInteger.get() < 5) {
                long currentTimeMillis3 = System.currentTimeMillis();
                Map<Integer, u8j> map = mt0.f7319a;
                j = currentTimeMillis2;
                try {
                    List list = (List) future2.get(pq4.f8611a.E, TimeUnit.MILLISECONDS);
                    atomicInteger.addAndGet(e(list));
                    arrayList.addAll(list);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("[retrieve] ");
                    if (!list.isEmpty()) {
                        i = ((k5l) list.get(0)).f3857a;
                    } else {
                        i = 0;
                    }
                    sb2.append(st0.h(i));
                    sb2.append(", ");
                    sb2.append(yzb.f(currentTimeMillis3));
                    yzb.a("SqliteRetrieval", sb2.toString());
                    Lazy<yjj> lazy = yjj.b;
                    a2 = yjj.b.a();
                    currentTimeMillis = System.currentTimeMillis() - currentTimeMillis3;
                    sb = new StringBuilder();
                    sb.append("[retrieve] ");
                    if (!list.isEmpty()) {
                        z = false;
                        try {
                            i2 = ((k5l) list.get(0)).f3857a;
                        } catch (InterruptedException e5) {
                            e2 = e5;
                            z3 = false;
                            future = future2;
                            z = z3;
                            String str = "[retrieve] request: " + hashMap.get(future) + ", thread: " + mr4.a() + ", InterruptedException failed.";
                            yzb.i("SqliteRetrieval", str, e2);
                            Lazy<yjj> lazy2 = yjj.b;
                            yjj a3 = yjj.b.a();
                            StringBuilder a4 = wdo.a(str);
                            a4.append(e2.getMessage());
                            a3.b(s4j, z8l, q8l, -1, a4.toString());
                            Thread.currentThread().interrupt();
                            z3 = z;
                            currentTimeMillis2 = j;
                        } catch (ExecutionException | TimeoutException e6) {
                            e = e6;
                            z3 = false;
                            future = future2;
                            z = z3;
                            String str2 = "[retrieve] request: " + hashMap.get(future) + ", thread: " + mr4.a() + ", failed.";
                            yzb.i("SqliteRetrieval", str2, e);
                            Lazy<yjj> lazy3 = yjj.b;
                            yjj.b.a().b(s4j, z8l, q8l, -1, mz4.b(e, wdo.a(str2)));
                            z3 = z;
                            currentTimeMillis2 = j;
                        }
                    } else {
                        z = false;
                        i2 = 0;
                    }
                } catch (InterruptedException e7) {
                    e2 = e7;
                    future = future2;
                    z = false;
                } catch (ExecutionException | TimeoutException e8) {
                    e = e8;
                    future = future2;
                    z = false;
                }
                try {
                    sb.append(st0.h(i2));
                    String sb3 = sb.toString();
                    future = future2;
                    try {
                        a2.b(s4j, z8l, q8l, currentTimeMillis, sb3);
                    } catch (InterruptedException e9) {
                        e2 = e9;
                        String str = "[retrieve] request: " + hashMap.get(future) + ", thread: " + mr4.a() + ", InterruptedException failed.";
                        yzb.i("SqliteRetrieval", str, e2);
                        Lazy<yjj> lazy2 = yjj.b;
                        yjj a3 = yjj.b.a();
                        StringBuilder a4 = wdo.a(str);
                        a4.append(e2.getMessage());
                        a3.b(s4j, z8l, q8l, -1, a4.toString());
                        Thread.currentThread().interrupt();
                        z3 = z;
                        currentTimeMillis2 = j;
                    } catch (ExecutionException | TimeoutException e10) {
                        e = e10;
                        String str2 = "[retrieve] request: " + hashMap.get(future) + ", thread: " + mr4.a() + ", failed.";
                        yzb.i("SqliteRetrieval", str2, e);
                        Lazy<yjj> lazy3 = yjj.b;
                        yjj.b.a().b(s4j, z8l, q8l, -1, mz4.b(e, wdo.a(str2)));
                        z3 = z;
                        currentTimeMillis2 = j;
                    }
                } catch (InterruptedException e11) {
                    e2 = e11;
                    future = future2;
                    z3 = z;
                    z = z3;
                    String str = "[retrieve] request: " + hashMap.get(future) + ", thread: " + mr4.a() + ", InterruptedException failed.";
                    yzb.i("SqliteRetrieval", str, e2);
                    Lazy<yjj> lazy2 = yjj.b;
                    yjj a3 = yjj.b.a();
                    StringBuilder a4 = wdo.a(str);
                    a4.append(e2.getMessage());
                    a3.b(s4j, z8l, q8l, -1, a4.toString());
                    Thread.currentThread().interrupt();
                    z3 = z;
                    currentTimeMillis2 = j;
                } catch (ExecutionException | TimeoutException e12) {
                    e = e12;
                    future = future2;
                    z3 = z;
                    z = z3;
                    String str2 = "[retrieve] request: " + hashMap.get(future) + ", thread: " + mr4.a() + ", failed.";
                    yzb.i("SqliteRetrieval", str2, e);
                    Lazy<yjj> lazy3 = yjj.b;
                    yjj.b.a().b(s4j, z8l, q8l, -1, mz4.b(e, wdo.a(str2)));
                    z3 = z;
                    currentTimeMillis2 = j;
                }
                z3 = z;
                currentTimeMillis2 = j;
            } else {
                yzb.a("SqliteRetrieval", "[retrieve] labelResultCnt.getAndIncrement() >= 5");
            }
        }
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            k5l k5l = (k5l) it3.next();
            int i4 = k5l.f3857a;
            if (i4 == 16384) {
                k5l k5l2 = (k5l) hashMap2.get(k5l.b);
                if (k5l2 == null) {
                    hashMap2.put(k5l.b, k5l);
                } else {
                    k5l2.d.addAll(k5l.d);
                    it3.remove();
                }
            } else if (i4 == 1536 || i4 == 1792) {
                k5l k5l3 = (k5l) hashMap3.get(k5l.b);
                if (k5l3 == null) {
                    hashMap3.put(k5l.b, k5l);
                } else {
                    k5l3.d.addAll(k5l.d);
                    k5l3.d = (List) k5l3.d.stream().distinct().collect(Collectors.toList());
                    it3.remove();
                }
            }
        }
        yzb.a("SqliteRetrieval", "[retrieve] finished, All Sqlite retrieval " + yzb.f(currentTimeMillis2));
        Lazy<yjj> lazy4 = yjj.b;
        yjj.b.a().b(s4j, z8l, q8l, System.currentTimeMillis() - currentTimeMillis2, "[retrieve] finished.");
        return add;
    }

    public final Cursor c(g5l g5l) {
        String str = g5l.e;
        if (str == null || str.isEmpty()) {
            return null;
        }
        yzb.a("SqliteRetrieval", "[buildCursor] " + st0.h(g5l.b) + ", querySQL: " + g5l.e);
        return this.f10222a.a(g5l.e);
    }

    public final void d(g5l g5l, ArrayList arrayList) {
        k5l k5l = new k5l();
        k5l.c = g5l;
        k5l.b = g5l.d;
        int i = g5l.b;
        k5l.f3857a = i;
        k5l.h = g5l.g;
        if (i == 144 || i == 160 || i == 16 || i == 4096 || i == 8192) {
            int i2 = 0;
            try {
                String str = g5l.c;
                if (str.contains(",")) {
                    str = str.split(",")[0];
                }
                i2 = Integer.parseInt(str);
            } catch (Exception e) {
                yzb.i("SqliteRetrieval", "[setGroupId] parse groupId error.", e);
            }
            k5l.f = i2;
        }
        try {
            Cursor c = c(g5l);
            if (c != null && c.getCount() > 0) {
                int columnIndex = c.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
                int columnIndex2 = c.getColumnIndex("_id");
                int columnIndex3 = c.getColumnIndex("media_type");
                int columnIndex4 = c.getColumnIndex("datetaken");
                int columnIndex5 = c.getColumnIndex("score");
                int columnIndex6 = c.getColumnIndex("andes_kit_match_type");
                xt0 xt0 = null;
                while (c.moveToNext()) {
                    xt0 xt02 = new xt0();
                    xt02.b = c.getInt(columnIndex);
                    xt02.f12256a = c.getInt(columnIndex2);
                    xt02.k = k5l.f;
                    xt02.c = c.getInt(columnIndex3);
                    xt02.d = c.getLong(columnIndex4);
                    xt02.l = g5l.h;
                    if (columnIndex6 != -1) {
                        xt02.e = c.getInt(columnIndex6);
                    }
                    if (columnIndex5 >= 0) {
                        xt02.h = c.getFloat(columnIndex5);
                    } else {
                        xt02.h = g5l.f + 0.9f;
                    }
                    xt02.i = xt02.h;
                    if (xt0 == null) {
                        xt0 = xt02;
                    }
                    k5l.d.add(xt02);
                }
                k5l.g = xt0;
            }
            if (c != null) {
                c.close();
            }
        } catch (Exception e2) {
            yzb.c("SqliteRetrieval", "[retrieve] retrieve failed", e2);
        }
        if (k5l.f3857a == 144) {
            int f = f(k5l.f);
            xt0 xt03 = new xt0();
            xt03.f12256a = f;
            xt03.c = 1;
            k5l.g = xt03;
        }
        arrayList.add(k5l);
        String simpleName = g5l.class.getSimpleName();
        ng1.a(simpleName, "NormalSql = " + g5l.e, k5l.d);
    }

    public final int f(int i) {
        pma pma = this.f10222a;
        int i2 = 0;
        if (pma == null) {
            zv7.b("[getPersonCoverId] personId: ", i, ", sqliteAbility == null", "SqliteRetrieval");
            return 0;
        }
        String a2 = onb.a("SELECT _id FROM scan_face WHERE group_id = ", i, " AND (scan_face.invalid IN (0, 4)) AND is_recycled != 1 AND no_face != 1 AND group_id > 2 GROUP BY _data ORDER BY is_chosen DESC,is_default_cover DESC,best_score DESC LIMIT 1");
        yzb.a("SqlGenerator", "[getPersonCoverIdSql] sql: " + a2);
        Cursor a3 = pma.a(a2);
        try {
            int columnIndex = a3.getColumnIndex("_id");
            if (a3.moveToNext()) {
                i2 = a3.getInt(columnIndex);
            }
            a3.close();
            yzb.a("SqliteRetrieval", "[getPersonCoverId] personId: " + i + ", personCoverId: " + i2);
            return i2;
        } catch (Throwable th) {
            if (a3 != null) {
                try {
                    a3.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
