package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.acm;
import com.oplus.aiunit.vision.iyb;
import com.oplus.aiunit.vision.pbd;
import com.oplus.gallery.business_lib.model.data.base.timeline.TimeNodeType;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: TimelineMapTitleMaker.java */
/* loaded from: classes8.dex */
public final class bcm {

    /* renamed from: a  reason: collision with root package name */
    public final acm f2311a;
    public final String c;
    public final HashMap<String, b> b = new HashMap<>();
    public final boolean d = bq4.b("is_region_cn");

    /* compiled from: TimelineMapTitleMaker.java */
    /* loaded from: classes8.dex */
    public interface a {
    }

    /* compiled from: TimelineMapTitleMaker.java */
    /* loaded from: classes8.dex */
    public class b extends pbd implements Runnable {
        public final TimeNodeType f;
        public final List<qlc> g;
        public b h;
        public final ccm i = new ccm();
        public final dcm j = new dcm(0);
        public boolean k = true;
        public ArrayList l = null;
        public a m;

        public b(TimeNodeType timeNodeType, ArrayList arrayList) {
            this.f = timeNodeType;
            this.g = arrayList;
        }

        @Override // com.oplus.aiunit.vision.ayb
        public final void a() {
            a aVar;
            int i = this.f2150a;
            if (i == 3) {
                ArrayList d = d(this.f);
                if (this.d.size() <= 0 || d.isEmpty()) {
                    this.f2150a = 0;
                    a aVar2 = this.m;
                    if (aVar2 != null) {
                        ((ogm) aVar2).a(null, null);
                        return;
                    }
                    return;
                }
                this.l = d;
                a aVar3 = this.m;
                if (aVar3 != null) {
                    ((ogm) aVar3).a(d, e());
                }
            } else if (i == 4 && (aVar = this.m) != null) {
                ((ogm) aVar).a(null, null);
            }
        }

        public final ArrayList d(TimeNodeType timeNodeType) {
            eq4 eq4;
            String str;
            ArrayList arrayList = new ArrayList();
            CopyOnWriteArrayList<pbd.a> copyOnWriteArrayList = this.d;
            if (copyOnWriteArrayList.size() <= 0) {
                return arrayList;
            }
            if (TimeNodeType.YEAR.equals(timeNodeType) || TimeNodeType.MONTH.equals(timeNodeType)) {
                ArrayList arrayList2 = new ArrayList();
                CopyOnWriteArrayList copyOnWriteArrayList2 = (CopyOnWriteArrayList) copyOnWriteArrayList.clone();
                copyOnWriteArrayList2.sort(this.i);
                Iterator it = copyOnWriteArrayList2.iterator();
                while (it.hasNext()) {
                    pbd.a aVar = (pbd.a) it.next();
                    if (!(aVar == null || (eq4 = aVar.b) == null)) {
                        String e = eq4.e(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, 3, 4, false);
                        if (!TextUtils.isEmpty(e)) {
                            arrayList2.add(e);
                        }
                    }
                }
                arrayList.addAll(arrayList2);
            } else {
                eq4 e2 = e();
                if (e2 != null) {
                    str = e2.e(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, 3, 4, false);
                } else {
                    str = "";
                }
                arrayList.add(str);
            }
            return arrayList;
        }

        public final eq4 e() {
            eq4 eq4;
            Iterator it = ((CopyOnWriteArrayList) this.d.clone()).iterator();
            pbd.a aVar = null;
            while (it.hasNext()) {
                pbd.a aVar2 = (pbd.a) it.next();
                if (aVar2 != null && (eq4 = aVar2.b) != null && !TextUtils.isEmpty(eq4.e(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, 3, 4, false)) && (aVar == null || aVar2.c > aVar.c)) {
                    aVar = aVar2;
                }
            }
            if (aVar != null) {
                return aVar.b;
            }
            return null;
        }

        public final void f() {
            boolean z;
            acm acm = bcm.this.f2311a;
            synchronized (acm) {
                this.f2150a = 6;
                acm.b bVar = acm.c;
                synchronized (bVar) {
                    z = false;
                    if (!bVar.b.containsKey(this)) {
                        bVar.b.put(this, this);
                        b bVar2 = bVar.f1869a;
                        if (bVar2 == null) {
                            z = true;
                        }
                        this.h = bVar2;
                        bVar.f1869a = this;
                    }
                }
                if (z) {
                    acm.notifyAll();
                }
            }
        }

        public final void g(ArrayList arrayList) {
            int size = arrayList.size();
            pbd.a[] aVarArr = new pbd.a[size];
            Object[] objArr = new pbd.b[size];
            int i = size - 1;
            for (int i2 = i; i2 >= 0; i2--) {
                objArr[i2] = (pbd.b) arrayList.get(i2);
            }
            for (int i3 = i; i3 >= 0; i3--) {
                pbd.b bVar = objArr[i3];
                pbd.a aVar = new pbd.a();
                aVarArr[i3] = aVar;
                aVar.b = tyb.f10576a.b(bVar.b, bVar.f8420a, 1);
                pbd.a aVar2 = aVarArr[i3];
                aVar2.f8419a = bVar.c;
                aVar2.c = bVar.d;
            }
            while (i >= 0) {
                pbd.a aVar3 = aVarArr[i];
                if (aVar3.b != null) {
                    CopyOnWriteArrayList<pbd.a> copyOnWriteArrayList = this.d;
                    int size2 = copyOnWriteArrayList.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= size2) {
                            i4 = -1;
                            break;
                        }
                        pbd.a aVar4 = copyOnWriteArrayList.get(i4);
                        if (aVar4 != null && aVar4.equals(aVar3)) {
                            break;
                        }
                        i4++;
                    }
                    if (i4 != -1 && i4 < this.d.size()) {
                        pbd.a remove = this.d.remove(i4);
                        aVar3.f8419a += remove.f8419a;
                        long j = remove.c;
                        if (j > aVar3.c) {
                            aVar3.c = j;
                            aVar3.b = remove.b;
                        }
                    }
                    this.d.add(aVar3);
                    arrayList.remove(objArr[i]);
                }
                i--;
            }
            if (arrayList.isEmpty()) {
                b(3);
                return;
            }
            synchronized (this.b) {
                if (TimeNodeType.DAY.equals(this.f)) {
                    this.c.sort(this.j);
                    this.e |= 1;
                }
            }
            b(2);
            iyb b = iyb.b();
            synchronized (b) {
                if (b.d == null) {
                    iyb.a aVar5 = new iyb.a();
                    b.d = aVar5;
                    aVar5.f5680a = true;
                    aVar5.start();
                    kg8.e("LocationGeocoder", "ensureThreadCreated", null);
                }
                b.f5679a.add(new WeakReference<>(this));
                try {
                    b.notifyAll();
                } catch (Exception e) {
                    kg8.o("LocationGeocoder", "add notify err", e);
                }
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:32:0x0053 A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:38:0x0004 A[SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void h(java.util.List<com.oplus.aiunit.vision.qlc> r7) {
            /*
                r6 = this;
                java.util.Iterator r0 = r7.iterator()
            L_0x0004:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L_0x0060
                java.lang.Object r1 = r0.next()
                com.oplus.aiunit.vision.qlc r1 = (com.oplus.aiunit.vision.qlc) r1
                boolean r2 = r1 instanceof com.oplus.aiunit.vision.uvb
                if (r2 == 0) goto L_0x0017
                com.oplus.aiunit.vision.uvb r1 = (com.oplus.aiunit.vision.uvb) r1
                goto L_0x001d
            L_0x0017:
                boolean r2 = r1 instanceof com.oplus.aiunit.vision.lxb
                if (r2 == 0) goto L_0x0004
                com.oplus.aiunit.vision.lxb r1 = (com.oplus.aiunit.vision.lxb) r1
            L_0x001d:
                boolean r2 = r1.Y()
                if (r2 != 0) goto L_0x0004
                long r2 = r1.h()
                r4 = 16
                long r2 = r2 & r4
                r4 = 0
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 != 0) goto L_0x0004
                java.util.concurrent.CopyOnWriteArrayList<com.oplus.aiunit.vision.pbd$a> r2 = r6.d
                boolean r2 = r2.isEmpty()
                if (r2 == 0) goto L_0x0004
                int r2 = r1.G()
                r3 = 3
                if (r2 == r3) goto L_0x0050
                java.lang.String r2 = r1.H()
                long r3 = r1.x()
                boolean r2 = com.oplus.gallery.foundation.exif.raw.b.k(r3, r2)
                if (r2 == 0) goto L_0x004e
                goto L_0x0050
            L_0x004e:
                r2 = 0
                goto L_0x0051
            L_0x0050:
                r2 = 1
            L_0x0051:
                if (r2 == 0) goto L_0x0004
                com.oplus.gallery.business_lib.api.IMediaDBSyncDM r2 = com.oplus.aiunit.vision.e01.f()
                com.oplus.aiunit.vision.ecm r3 = new com.oplus.aiunit.vision.ecm
                r3.<init>(r6, r1, r7)
                r2.f(r1, r3)
                goto L_0x0004
            L_0x0060:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bcm.b.h(java.util.List):void");
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i;
            boolean z;
            qwb qwb;
            if (this.f2150a != 5) {
                if (bcm.this.d) {
                    List<qlc> list = this.g;
                    if (list != null) {
                        i = list.size();
                    } else {
                        i = 0;
                    }
                    if (i > 0) {
                        this.k = false;
                        synchronized (this.b) {
                            h(list);
                            this.c.clear();
                            z = false;
                            for (int i2 = i - 1; i2 >= 0; i2--) {
                                if (list.get(i2) instanceof uvb) {
                                    qwb = (uvb) list.get(i2);
                                } else if (list.get(i2) instanceof lxb) {
                                    qwb = (lxb) list.get(i2);
                                }
                                double[] dArr = new double[2];
                                qwb.B(dArr);
                                if ((qwb.h() & 16) != 0 && (TextUtils.isEmpty(bcm.this.c) || bcm.this.c.contains(String.valueOf(qwb.z())))) {
                                    pbd.b bVar = new pbd.b(((double) ((int) (dArr[1] * 1000000.0d))) / 1000000.0d, ((double) ((int) (dArr[0] * 1000000.0d))) / 1000000.0d);
                                    bVar.d = qwb.q();
                                    if (!this.c.contains(bVar)) {
                                        bVar.c = 1;
                                        this.c.add(bVar);
                                    } else {
                                        ArrayList<pbd.b> arrayList = this.c;
                                        pbd.b bVar2 = arrayList.get(arrayList.indexOf(bVar));
                                        bVar2.c++;
                                        bVar2.d = Math.max(bVar2.d, qwb.q());
                                    }
                                    z = true;
                                }
                            }
                        }
                    } else {
                        this.k = true;
                        z = false;
                    }
                    if (z) {
                        synchronized (this.b) {
                            g(this.c);
                        }
                        return;
                    }
                }
                if (this.k) {
                    this.f2150a = 1;
                    c();
                } else if (this.d.size() > 0) {
                    this.f2150a = 3;
                    if (this.l == null) {
                        this.l = d(this.f);
                    }
                    a aVar = this.m;
                    if (aVar != null) {
                        ((ogm) aVar).a(this.l, e());
                    }
                } else {
                    this.f2150a = 0;
                    c();
                    a aVar2 = this.m;
                    if (aVar2 != null) {
                        ((ogm) aVar2).a(null, null);
                    }
                }
            }
        }

        @Override // java.lang.Object
        @NonNull
        public final String toString() {
            return " Type=" + this.f + "; Version=0; State=" + this.f2150a + "; AddressList.mSize=" + this.d.size();
        }
    }

    public bcm(TimeNodeType timeNodeType, String str) {
        this.f2311a = new acm(timeNodeType);
        this.c = str;
    }

    public final synchronized void a() {
        kg8.b("TimelineMapTitleMaker", 3, "clearCache.");
        for (b bVar : this.b.values()) {
            iyb.b().c(bVar);
        }
        this.b.clear();
        acm acm = this.f2311a;
        synchronized (acm) {
            acm.b bVar2 = acm.c;
            synchronized (bVar2) {
                bVar2.b.clear();
                bVar2.f1869a = null;
            }
        }
    }

    public final synchronized b b(TimeNodeType timeNodeType, String str, ArrayList arrayList, boolean z, ogm ogm) {
        b bVar;
        if (this.b.containsKey(str)) {
            bVar = this.b.get(str);
            if (!(ogm == null || bVar == null)) {
                ogm.a(bVar.l, bVar.e());
            }
        } else if (!z || arrayList == null || arrayList.isEmpty()) {
            bVar = null;
        } else {
            b bVar2 = new b(timeNodeType, arrayList);
            bVar2.f2150a = -1;
            this.b.put(str, bVar2);
            bVar2.m = ogm;
            int i = bVar2.f2150a;
            if (i == -1 || i == 5) {
                synchronized (bVar2.b) {
                    bVar2.d.clear();
                }
                bVar2.f();
            }
            bVar = bVar2;
        }
        return bVar;
    }
}
