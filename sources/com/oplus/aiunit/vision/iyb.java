package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pbd;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: LocationGeocoder.java */
/* loaded from: classes8.dex */
public final class iyb {
    public static volatile iyb e;

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList<WeakReference<ayb>> f5679a = new ArrayList<>();
    public xyb b;
    public volatile Locale c;
    public a d;

    /* compiled from: LocationGeocoder.java */
    /* loaded from: classes8.dex */
    public class a extends Thread {

        /* renamed from: a  reason: collision with root package name */
        public boolean f5680a = false;

        public a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            boolean z;
            ayb ayb;
            int size;
            pbd.a[] aVarArr;
            pbd.b[] bVarArr;
            setName("LocationGeocoder");
            setPriority(5);
            while (this.f5680a && !isInterrupted()) {
                synchronized (iyb.this) {
                    if (iyb.this.f5679a.size() == 0 && this.f5680a) {
                        try {
                            iyb.this.wait();
                        } catch (InterruptedException unused) {
                            kg8.K("LocationGeocoder", "Geocoder InterruptedException", null);
                            return;
                        }
                    }
                    z = true;
                    if (iyb.this.f5679a.size() > 0) {
                        ArrayList<WeakReference<ayb>> arrayList = iyb.this.f5679a;
                        ayb = arrayList.remove(arrayList.size() - 1).get();
                    } else {
                        ayb = null;
                    }
                }
                if (ayb != null) {
                    if (ayb instanceof pbd) {
                        pbd pbd = (pbd) ayb;
                        synchronized (pbd.b) {
                            size = pbd.c.size();
                            if (size > 0) {
                                bVarArr = new pbd.b[size];
                                aVarArr = new pbd.a[size];
                                for (int i = size - 1; i >= 0; i--) {
                                    bVarArr[i] = pbd.c.get(i);
                                }
                            } else {
                                bVarArr = null;
                                aVarArr = null;
                            }
                        }
                        if (bVarArr != null) {
                            if ((pbd.e & 1) == 0) {
                                z = false;
                            }
                            for (int i2 = size - 1; i2 >= 0; i2--) {
                                xyb a2 = iyb.a(iyb.this);
                                pbd.b bVar = bVarArr[i2];
                                eq4 b = a2.b(bVar.b, bVar.f8420a, 3);
                                kg8.e("LocationGeocoder", "lookupAddress: location=" + ayb + " address=" + b, null);
                                pbd.a aVar = new pbd.a();
                                aVarArr[i2] = aVar;
                                aVar.b = b;
                                pbd.b bVar2 = bVarArr[i2];
                                aVar.f8419a = bVar2.c;
                                aVar.c = bVar2.d;
                                if (z && b != null) {
                                    break;
                                }
                            }
                        }
                        synchronized (pbd.b) {
                            if (pbd.f2150a != 5) {
                                if (aVarArr != null) {
                                    for (int i3 = size - 1; i3 >= 0; i3--) {
                                        pbd.a aVar2 = aVarArr[i3];
                                        pbd.b bVar3 = bVarArr[i3];
                                        if (aVar2 != null) {
                                            if (aVar2.b != null) {
                                                CopyOnWriteArrayList<pbd.a> copyOnWriteArrayList = pbd.d;
                                                int size2 = copyOnWriteArrayList.size();
                                                int i4 = 0;
                                                while (true) {
                                                    if (i4 >= size2) {
                                                        i4 = -1;
                                                        break;
                                                    }
                                                    pbd.a aVar3 = copyOnWriteArrayList.get(i4);
                                                    if (aVar3 != null && aVar3.equals(aVar2)) {
                                                        break;
                                                    }
                                                    i4++;
                                                }
                                                if (i4 != -1) {
                                                    pbd.a remove = pbd.d.remove(i4);
                                                    aVar2.f8419a += remove.f8419a;
                                                    long j = remove.c;
                                                    if (j > aVar2.c) {
                                                        aVar2.c = j;
                                                        aVar2.b = remove.b;
                                                    }
                                                }
                                                pbd.d.add(aVar2);
                                                pbd.c.remove(bVar3);
                                            } else {
                                                kg8.o("LocationGeocoder", "Geocoder.run null address  size = " + size + ", i = " + i3 + ", geoPos = " + bVar3, null);
                                            }
                                        }
                                    }
                                }
                                if (!pbd.d.isEmpty()) {
                                    pbd.b(3);
                                } else {
                                    pbd.b(4);
                                }
                            }
                        }
                    } else if (iyb.a(iyb.this).b(0.0d, 0.0d, 3) != null) {
                        ayb.b(3);
                    } else {
                        ayb.b(4);
                    }
                }
            }
            k3c.a(new StringBuilder("run: GeoThread exit isTriggered="), this.f5680a, "LocationGeocoder", null);
        }
    }

    public iyb() {
        if (this.d == null) {
            a aVar = new a();
            this.d = aVar;
            aVar.f5680a = true;
            aVar.start();
            kg8.e("LocationGeocoder", "ensureThreadCreated", null);
        }
    }

    public static xyb a(iyb iyb) {
        iyb.getClass();
        Locale a2 = xxb.a(zt4.f13129a);
        if (iyb.b == null || !a2.equals(iyb.c)) {
            synchronized (iyb) {
                if (iyb.b == null || !a2.equals(iyb.c)) {
                    iyb.c = a2;
                    iyb.b = new xyb(zt4.f13129a);
                }
            }
        }
        return iyb.b;
    }

    public static iyb b() {
        if (e == null) {
            synchronized (iyb.class) {
                if (e == null) {
                    e = new iyb();
                }
            }
        }
        return e;
    }

    public final synchronized void c(ayb ayb) {
        for (int i = 0; i < this.f5679a.size(); i++) {
            if (this.f5679a.get(i).get() == ayb) {
                this.f5679a.remove(i).get();
                return;
            }
        }
    }
}
