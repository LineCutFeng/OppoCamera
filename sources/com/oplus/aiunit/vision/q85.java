package com.oplus.aiunit.vision;

import androidx.collection.SimpleArrayMap;
import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import com.bumptech.glide.c;
import com.oplus.aiunit.vision.ixi;
import com.oplus.aiunit.vision.nom;
import com.oplus.aiunit.vision.r85;
import com.oplus.aiunit.vision.w2d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: DecodeHelper.java */
/* loaded from: classes5.dex */
public final class q85<Transcode> {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f8859a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public c c;
    public Object d;
    public int e;
    public int f;
    public Class<?> g;
    public r85.e h;
    public uie i;
    public Map<Class<?>, mum<?>> j;
    public Class<Transcode> k;
    public boolean l;
    public boolean m;
    public heb n;
    public Priority o;
    public cl5 p;
    public boolean q;
    public boolean r;

    public final ArrayList a() {
        boolean z = this.m;
        ArrayList arrayList = this.b;
        if (!z) {
            this.m = true;
            arrayList.clear();
            ArrayList b = b();
            int size = b.size();
            for (int i = 0; i < size; i++) {
                w2d.a aVar = (w2d.a) b.get(i);
                if (!arrayList.contains(aVar.f11534a)) {
                    arrayList.add(aVar.f11534a);
                }
                int i2 = 0;
                while (true) {
                    List<heb> list = aVar.b;
                    if (i2 < list.size()) {
                        if (!arrayList.contains(list.get(i2))) {
                            arrayList.add(list.get(i2));
                        }
                        i2++;
                    }
                }
            }
        }
        return arrayList;
    }

    public final ArrayList b() {
        boolean z = this.l;
        ArrayList arrayList = this.f8859a;
        if (!z) {
            this.l = true;
            arrayList.clear();
            List e = this.c.a().e(this.d);
            int size = e.size();
            for (int i = 0; i < size; i++) {
                w2d.a a2 = ((w2d) e.get(i)).a(this.d, this.e, this.f, this.i);
                if (a2 != null) {
                    arrayList.add(a2);
                }
            }
        }
        return arrayList;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r18v0, resolved type: java.lang.Class<Data> */
    /* JADX WARN: Multi-variable type inference failed */
    public final <Data> xsb<Data, ?, Transcode> c(Class<Data> cls) {
        xsb<Data, ?, Transcode> xsb;
        xsb<Data, ?, Transcode> xsb2;
        Object obj;
        ArrayList arrayList;
        boolean z;
        dyi dyi;
        boolean z2;
        Registry a2 = this.c.a();
        Class<?> cls2 = this.g;
        Class cls3 = (Class<Transcode>) this.k;
        ysb ysb = a2.i;
        fbd andSet = ysb.b.getAndSet(null);
        if (andSet == null) {
            andSet = new fbd();
        }
        andSet.f4064a = cls;
        andSet.b = cls2;
        andSet.c = cls3;
        synchronized (ysb.f12697a) {
            xsb = (xsb<Data, ?, Transcode>) ysb.f12697a.get(andSet);
        }
        ysb.b.set(andSet);
        a2.i.getClass();
        if (ysb.c.equals(xsb)) {
            return null;
        }
        if (xsb != null) {
            return xsb;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = a2.c.b(cls, cls2).iterator();
        while (it.hasNext()) {
            Class<?> cls4 = (Class) it.next();
            Iterator it2 = a2.f.a(cls4, cls3).iterator();
            while (it2.hasNext()) {
                Class cls5 = (Class) it2.next();
                ixi ixi = a2.c;
                synchronized (ixi) {
                    arrayList = new ArrayList();
                    Iterator it3 = ixi.f5670a.iterator();
                    while (it3.hasNext()) {
                        List<ixi.a> list = (List) ixi.b.get((String) it3.next());
                        if (list != null) {
                            for (ixi.a aVar : list) {
                                if (!aVar.f5671a.isAssignableFrom(cls) || !cls4.isAssignableFrom(aVar.b)) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                if (z2) {
                                    arrayList.add(aVar.c);
                                }
                            }
                        }
                    }
                }
                nom nom = a2.f;
                synchronized (nom) {
                    if (cls5.isAssignableFrom(cls4)) {
                        dyi = a15.f1745a;
                    } else {
                        Iterator it4 = nom.f7687a.iterator();
                        while (it4.hasNext()) {
                            nom.a aVar2 = (nom.a) it4.next();
                            if (!aVar2.f7688a.isAssignableFrom(cls4) || !cls5.isAssignableFrom(aVar2.b)) {
                                z = false;
                                continue;
                            } else {
                                z = true;
                                continue;
                            }
                            if (z) {
                                dyi = aVar2.c;
                            }
                        }
                        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls4 + " to " + cls5);
                    }
                }
                arrayList2.add(new s85(cls, cls4, cls5, arrayList, dyi, a2.j));
            }
        }
        if (arrayList2.isEmpty()) {
            xsb2 = null;
        } else {
            xsb2 = new xsb<>(cls, cls2, cls3, arrayList2, a2.j);
        }
        ysb ysb2 = a2.i;
        synchronized (ysb2.f12697a) {
            SimpleArrayMap simpleArrayMap = ysb2.f12697a;
            fbd fbd = new fbd(cls, cls2, cls3);
            if (xsb2 != null) {
                obj = xsb2;
            } else {
                obj = ysb.c;
            }
            simpleArrayMap.put(fbd, obj);
        }
        return xsb2;
    }

    public final List<Class<?>> d() {
        List<Class<?>> list;
        ArrayList d;
        Registry a2 = this.c.a();
        Class<?> cls = this.d.getClass();
        Class<?> cls2 = this.g;
        Class cls3 = this.k;
        i3d i3d = a2.h;
        fbd andSet = i3d.f5334a.getAndSet(null);
        if (andSet == null) {
            andSet = new fbd(cls, cls2, cls3);
        } else {
            andSet.f4064a = cls;
            andSet.b = cls2;
            andSet.c = cls3;
        }
        synchronized (i3d.b) {
            list = i3d.b.get(andSet);
        }
        i3d.f5334a.set(andSet);
        ArrayList arrayList = list;
        if (list == null) {
            ArrayList arrayList2 = new ArrayList();
            y2d y2d = a2.f1248a;
            synchronized (y2d) {
                d = y2d.f12375a.d(cls);
            }
            Iterator it = d.iterator();
            while (it.hasNext()) {
                Iterator it2 = a2.c.b((Class) it.next(), cls2).iterator();
                while (it2.hasNext()) {
                    Class cls4 = (Class) it2.next();
                    if (!a2.f.a(cls4, cls3).isEmpty() && !arrayList2.contains(cls4)) {
                        arrayList2.add(cls4);
                    }
                }
            }
            i3d i3d2 = a2.h;
            List<Class<?>> unmodifiableList = Collections.unmodifiableList(arrayList2);
            synchronized (i3d2.b) {
                i3d2.b.put(new fbd(cls, cls2, cls3), unmodifiableList);
            }
            arrayList = arrayList2;
        }
        return arrayList;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0027, code lost:
        r0 = (com.oplus.aiunit.vision.l77<X>) r2.b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final <X> com.oplus.aiunit.vision.l77<X> e(X r5) {
        /*
            r4 = this;
            com.bumptech.glide.c r4 = r4.c
            com.bumptech.glide.Registry r4 = r4.a()
            com.oplus.aiunit.vision.u77 r4 = r4.b
            java.lang.Class r0 = r5.getClass()
            monitor-enter(r4)
            java.util.ArrayList r1 = r4.f10687a     // Catch: all -> 0x003a
            java.util.Iterator r1 = r1.iterator()     // Catch: all -> 0x003a
        L_0x0013:
            boolean r2 = r1.hasNext()     // Catch: all -> 0x003a
            if (r2 == 0) goto L_0x002b
            java.lang.Object r2 = r1.next()     // Catch: all -> 0x003a
            com.oplus.aiunit.vision.u77$a r2 = (com.oplus.aiunit.vision.u77.a) r2     // Catch: all -> 0x003a
            java.lang.Class<T> r3 = r2.f10688a     // Catch: all -> 0x003a
            boolean r3 = r3.isAssignableFrom(r0)     // Catch: all -> 0x003a
            if (r3 == 0) goto L_0x0013
            com.oplus.aiunit.vision.l77<T> r0 = r2.b     // Catch: all -> 0x003a
            monitor-exit(r4)
            goto L_0x002d
        L_0x002b:
            monitor-exit(r4)
            r0 = 0
        L_0x002d:
            if (r0 == 0) goto L_0x0030
            return r0
        L_0x0030:
            com.bumptech.glide.Registry$NoSourceEncoderAvailableException r4 = new com.bumptech.glide.Registry$NoSourceEncoderAvailableException
            java.lang.Class r5 = r5.getClass()
            r4.<init>(r5)
            throw r4
        L_0x003a:
            r5 = move-exception
            monitor-exit(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.q85.e(java.lang.Object):com.oplus.aiunit.vision.l77");
    }

    public final <Z> mum<Z> f(Class<Z> cls) {
        mum<Z> mum = (mum<Z>) this.j.get(cls);
        if (mum == null) {
            Iterator<Map.Entry<Class<?>, mum<?>>> it = this.j.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Class<?>, mum<?>> next = it.next();
                if (next.getKey().isAssignableFrom(cls)) {
                    mum = (mum<Z>) next.getValue();
                    break;
                }
            }
        }
        if (mum != null) {
            return mum;
        }
        if (!this.j.isEmpty() || !this.q) {
            return m5n.b;
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }
}
