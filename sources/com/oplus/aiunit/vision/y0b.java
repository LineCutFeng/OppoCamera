package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.oplus.aiunit.vision.md7;
import com.oplus.andes.photos.kit.search.common.DataObserver$Operation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IndexSyncDataQueue.java */
/* loaded from: classes7.dex */
public final class y0b {
    public final tjc b;
    public final CopyOnWriteArrayList c;

    /* renamed from: a  reason: collision with root package name */
    public final ConcurrentLinkedQueue f12343a = new ConcurrentLinkedQueue();
    public final AtomicBoolean d = new AtomicBoolean(false);

    /* compiled from: IndexSyncDataQueue.java */
    /* loaded from: classes7.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f12344a;

        static {
            int[] iArr = new int[DataObserver$Operation.values().length];
            f12344a = iArr;
            try {
                iArr[DataObserver$Operation.INSERT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12344a[DataObserver$Operation.UPDATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12344a[DataObserver$Operation.DELETE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12344a[DataObserver$Operation.SYNCHRONIZE_ALL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public y0b(tjc tjc) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.c = copyOnWriteArrayList;
        this.b = tjc;
        md7.a.f7140a.f7139a.submit(new aql(this, 3));
        copyOnWriteArrayList.size();
    }

    public static void a(pde pde, boolean z, int i) {
        o35 o35 = pde.f;
        DataObserver$Operation dataObserver$Operation = pde.f8445a;
        if (o35 == null) {
            yzb.h("IndexSyncDataQueue", "[doDataSyncCallback] " + dataObserver$Operation + ", callBack == null.");
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        o35.onResult(i);
        yzb.a("IndexSyncDataQueue", "[doDataSynCallback] " + dataObserver$Operation + ", " + yzb.f(currentTimeMillis));
    }

    public static void b(ArrayList arrayList, List list) {
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            if (str != null && !str.isEmpty()) {
                arrayList.add(str);
            }
        }
    }

    public static ArrayList d(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            gjc gjc = (gjc) it.next();
            int indexOf = arrayList.indexOf(gjc);
            if (indexOf >= 0) {
                gjc gjc2 = (gjc) list.get(indexOf);
                yzb.a("IndexSyncDataQueue", "[preMergeMediaDataList] repeat MediaDataEntry: " + gjc2 + ", " + gjc);
                arrayList.set(indexOf, e(DataObserver$Operation.UPDATE, gjc2, gjc));
            } else {
                arrayList.add(gjc);
            }
        }
        return arrayList;
    }

    public static gjc e(DataObserver$Operation dataObserver$Operation, gjc gjc, gjc gjc2) {
        DataObserver$Operation dataObserver$Operation2;
        List<String> list;
        gjc gjc3 = new gjc(gjc.f4606a, gjc2.b, gjc2.c, gjc2.d, gjc2.e, gjc2.f, gjc2.g, gjc2.h, gjc2.i, gjc2.j, gjc2.k, null, gjc2.m, gjc2.n, null, null, gjc2.q, gjc2.r, gjc2.s, gjc2.t, gjc2.u, gjc2.v, gjc2.w, null, null, null, null, null, gjc2.C, gjc2.D, gjc2.E, gjc2.F, gjc2.G, gjc2.H, gjc2.I, 0, gjc.K + 1);
        int i = gjc3.b;
        if (i == -1 || i == 0) {
            gjc3.b = gjc.b;
        }
        int i2 = gjc3.c;
        if (i2 == -1 || i2 == 0) {
            gjc3.c = gjc.c;
        }
        if (gjc3.d == -1 || gjc3.c == 0) {
            gjc3.d = gjc.d;
        }
        if (gjc3.f.isEmpty()) {
            String str = gjc.f;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            gjc3.f = str;
        }
        if (TextUtils.isEmpty(gjc3.h)) {
            gjc3.h = gjc.h;
        }
        if (TextUtils.isEmpty(gjc3.i)) {
            gjc3.i = gjc.i;
        }
        if (TextUtils.isEmpty(gjc3.j)) {
            gjc3.j = gjc.j;
        }
        Long l = gjc3.k;
        if (l == null || l.longValue() == 0) {
            gjc3.k = gjc.k;
        }
        if (TextUtils.isEmpty(gjc3.m)) {
            gjc3.m = gjc.m;
        }
        if (TextUtils.isEmpty(gjc3.n)) {
            gjc3.n = gjc.n;
        }
        Long l2 = gjc3.q;
        if (l2 == null || l2.longValue() == 0) {
            gjc3.q = gjc.q;
        }
        if (TextUtils.isEmpty(gjc3.r)) {
            gjc3.r = gjc.r;
        }
        if (TextUtils.isEmpty(gjc3.s)) {
            gjc3.s = gjc.s;
        }
        if (TextUtils.isEmpty(gjc3.t)) {
            gjc3.t = gjc.t;
        }
        if (TextUtils.isEmpty(gjc3.u)) {
            gjc3.u = gjc.u;
        }
        if (TextUtils.isEmpty(gjc3.v)) {
            gjc3.v = gjc.v;
        }
        if (TextUtils.isEmpty(gjc3.w)) {
            gjc3.w = gjc.w;
        }
        if (gjc3.C == -1) {
            gjc3.C = gjc.C;
        }
        if (gjc3.D == -1) {
            gjc3.D = gjc.D;
        }
        if (gjc3.E == -1) {
            gjc3.E = gjc.E;
        }
        if (gjc3.F == -1) {
            gjc3.F = gjc.F;
        }
        if (gjc3.G == -1) {
            gjc3.G = gjc.G;
        }
        if (TextUtils.isEmpty(gjc3.H)) {
            gjc3.H = gjc.H;
        }
        if (TextUtils.isEmpty(gjc3.I)) {
            gjc3.I = gjc.I;
        }
        ArrayList arrayList = new ArrayList();
        List<String> list2 = gjc.l;
        if (list2 != null) {
            b(arrayList, list2);
        }
        List<String> list3 = gjc2.l;
        if (list3 != null) {
            dataObserver$Operation2 = dataObserver$Operation;
            if (dataObserver$Operation2 == DataObserver$Operation.DELETE) {
                arrayList.removeAll(list3);
            } else {
                b(arrayList, list3);
            }
        } else {
            dataObserver$Operation2 = dataObserver$Operation;
        }
        gjc3.l = arrayList;
        ArrayList arrayList2 = new ArrayList();
        List<String> list4 = gjc.o;
        if (list4 != null) {
            b(arrayList2, list4);
        }
        List<String> list5 = gjc2.o;
        if (list5 != null) {
            if (dataObserver$Operation2 == DataObserver$Operation.DELETE) {
                arrayList2.removeAll(list5);
            } else {
                b(arrayList2, list5);
            }
        }
        gjc3.o = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        List<String> list6 = gjc.p;
        if (list6 != null) {
            b(arrayList3, list6);
        }
        List<String> list7 = gjc2.p;
        if (!(list7 == null || (list = gjc2.o) == null)) {
            if (dataObserver$Operation2 == DataObserver$Operation.DELETE) {
                arrayList3.removeAll(list7);
            } else if (list.size() == gjc2.p.size()) {
                for (int i3 = 0; i3 < gjc2.o.size(); i3++) {
                    String str2 = gjc2.o.get(i3);
                    String str3 = gjc2.p.get(i3);
                    if (str3 != null && !str3.isEmpty()) {
                        int indexOf = arrayList2.indexOf(str2);
                        if (dataObserver$Operation2 != DataObserver$Operation.UPDATE || indexOf < 0 || indexOf >= arrayList3.size()) {
                            arrayList3.add(gjc2.p.get(i3));
                        } else {
                            arrayList3.remove(indexOf);
                            arrayList3.add(indexOf, gjc2.p.get(i3));
                        }
                    }
                }
            }
        }
        gjc3.p = arrayList3;
        ArrayList arrayList4 = new ArrayList();
        List<String> list8 = gjc.A;
        if (list8 != null) {
            b(arrayList4, list8);
        }
        List<String> list9 = gjc2.A;
        if (list9 != null) {
            if (dataObserver$Operation2 == DataObserver$Operation.DELETE) {
                arrayList4.removeAll(list9);
            } else {
                b(arrayList4, list9);
            }
        }
        gjc3.A = arrayList4;
        ArrayList arrayList5 = new ArrayList();
        List<String> list10 = gjc.B;
        if (list10 != null) {
            b(arrayList5, list10);
        }
        List<String> list11 = gjc2.B;
        if (list11 != null) {
            if (dataObserver$Operation2 == DataObserver$Operation.DELETE) {
                arrayList5.removeAll(list11);
            } else {
                b(arrayList5, list11);
            }
        }
        gjc3.B = arrayList5;
        ArrayList arrayList6 = new ArrayList();
        List<String> list12 = gjc.z;
        if (list12 != null) {
            b(arrayList6, list12);
        }
        List<String> list13 = gjc2.z;
        if (list13 != null) {
            if (dataObserver$Operation2 == DataObserver$Operation.DELETE) {
                arrayList6.removeAll(list13);
            } else {
                b(arrayList6, list13);
            }
        }
        gjc3.z = arrayList6;
        ArrayList arrayList7 = new ArrayList();
        List<String> list14 = gjc.y;
        if (list14 != null) {
            b(arrayList7, list14);
        }
        List<String> list15 = gjc2.y;
        if (list15 != null) {
            if (dataObserver$Operation2 == DataObserver$Operation.DELETE) {
                arrayList7.removeAll(list15);
            } else {
                b(arrayList7, list15);
            }
        }
        gjc3.y = arrayList7;
        ArrayList arrayList8 = new ArrayList();
        List<String> list16 = gjc.x;
        if (list16 != null) {
            b(arrayList8, list16);
        }
        List<String> list17 = gjc2.x;
        if (list17 != null) {
            if (dataObserver$Operation2 == DataObserver$Operation.DELETE) {
                arrayList8.removeAll(list17);
            } else {
                b(arrayList8, list17);
            }
        }
        gjc3.x = arrayList8;
        return gjc3;
    }

    public final void c() {
        if (this.b == null) {
            yzb.h("IndexSyncDataQueue", "[loadAllEntries] mMediaDataRepository == null.");
            return;
        }
        synchronized (this.c) {
            this.c.clear();
            List<gjc> a2 = this.b.a();
            this.c.addAll(a2);
            yzb.a("IndexSyncDataQueue", "[loadAllEntries] allEntries.size: " + a2.size());
        }
    }
}
