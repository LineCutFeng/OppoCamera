package com.baidu.platform.comapi.map.c0.f;

import android.util.Pair;
import android.view.MotionEvent;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.c0.a;
import com.baidu.platform.comapi.map.c0.d;
import com.baidu.platform.comapi.map.c0.e.b;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: OptSelector.java */
/* loaded from: classes.dex */
public class b implements b.a {
    private d b;
    private MapController c;
    private a e;
    private int f;

    /* renamed from: a  reason: collision with root package name */
    private LinkedList<a.C0047a> f1131a = new LinkedList<>();
    private boolean d = false;

    public b(MapController mapController) {
        d dVar = new d();
        this.b = dVar;
        this.c = mapController;
        this.f = dVar.c / 3;
    }

    private void c(com.baidu.platform.comapi.map.c0.e.b bVar) {
        if (this.c.isOverlookGestureEnable()) {
            this.e.a(bVar, (Pair<a.d, a.d>) null);
            c cVar = new c(this.c);
            this.e = cVar;
            cVar.a(bVar);
        }
    }

    private void d(com.baidu.platform.comapi.map.c0.e.b bVar) {
        if (this.f1131a.size() < 5) {
            this.f1131a.addLast(bVar.c);
            this.b.a(bVar.d);
        } else if (!this.d && this.f1131a.size() == 5 && a()) {
            c(bVar);
        }
    }

    @Override // com.baidu.platform.comapi.map.c0.e.b.a
    public boolean a(com.baidu.platform.comapi.map.c0.e.b bVar, MotionEvent motionEvent) {
        d(bVar);
        if (this.f1131a.size() == 1) {
            this.e.a(bVar);
        }
        this.e.a(bVar, motionEvent);
        return true;
    }

    @Override // com.baidu.platform.comapi.map.c0.e.b.a
    public boolean b(com.baidu.platform.comapi.map.c0.e.b bVar) {
        this.f1131a.clear();
        this.b.b();
        this.e = new d(this.c);
        this.d = false;
        return true;
    }

    @Override // com.baidu.platform.comapi.map.c0.e.b.a
    public boolean a(com.baidu.platform.comapi.map.c0.e.b bVar) {
        Pair<a.d, a.d> c = this.b.c();
        this.b.a();
        this.e.a(bVar, c);
        return true;
    }

    private boolean a() {
        int i;
        double d;
        this.d = true;
        Iterator<a.C0047a> it = this.f1131a.iterator();
        while (it.hasNext()) {
            Double valueOf = Double.valueOf(a.d.a(a.f1117a.c(), it.next().c()));
            if (Math.abs(valueOf.doubleValue()) > 45.0d && Math.abs(valueOf.doubleValue()) < 135.0d) {
                return false;
            }
        }
        Pair<a.d, a.d> c = this.b.c();
        a.d dVar = (a.d) c.first;
        a.d dVar2 = (a.d) c.second;
        boolean z = Math.abs(dVar.b) > ((double) this.f) && Math.abs(dVar2.b) > ((double) this.f);
        a.C0047a first = this.f1131a.getFirst();
        a.C0047a last = this.f1131a.getLast();
        a.C0047a aVar = new a.C0047a(last.f1118a, first.f1118a);
        a.C0047a aVar2 = new a.C0047a(last.b, first.b);
        if (dVar.b <= 0.0d || dVar2.b <= 0.0d) {
            a.d c2 = aVar.c();
            a.C0047a aVar3 = a.b;
            i = (int) a.d.a(c2, aVar3.c());
            d = a.d.a(aVar2.c(), aVar3.c());
        } else {
            a.d c3 = aVar.c();
            a.C0047a aVar4 = a.c;
            i = (int) a.d.a(c3, aVar4.c());
            d = a.d.a(aVar2.c(), aVar4.c());
        }
        boolean z2 = Math.abs(i) < 40 && Math.abs((int) d) < 40;
        if (!z || !z2) {
            return false;
        }
        return true;
    }
}
