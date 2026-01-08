package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.graphics.Rect;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.BitmapDescriptorFactory;
import com.baidu.mapapi.map.Marker;
import com.baidu.mapapi.map.MarkerOptions;
import com.baidu.mapapi.map.Overlay;
import com.oplus.aiunit.vision.dda;
import com.oplus.aiunit.vision.fx8;
import com.oplus.aiunit.vision.tne;
import com.oplus.gallery.framework.abilities.map.IMapAbility;
import com.oplus.gallery.framework.abilities.map.LatLng;
import com.oplus.gallery.framework.mapability.R$drawable;
import java.text.DecimalFormat;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OverlayAdapter.java */
/* loaded from: classes9.dex */
public final class tne implements fx8.c {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f10433a;
    public final v8c b;
    public final e6c c;
    public final Context d;
    public final iwh f;
    public o5o g;
    public o5o h;
    public ArrayList<fx8.a> i;
    public final bkb n;
    public b o;
    public dka q;
    public final Point e = new Point(Integer.MAX_VALUE, Integer.MAX_VALUE);
    public final CopyOnWriteArrayList<a> j = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<a> k = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<a> l = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<a> m = new CopyOnWriteArrayList<>();
    public final int p = m6m.d(0);

    /* compiled from: OverlayAdapter.java */
    /* loaded from: classes9.dex */
    public class a {

        /* renamed from: a  reason: collision with root package name */
        public boolean f10434a = false;
        public volatile int b = -1;
        public fx8.e c;
        public c d;
        public ArrayList<fue> e;
        public final dda.b f;

        public a(fx8.e eVar, ArrayList<fue> arrayList) {
            Overlay overlay;
            Marker marker;
            Bitmap decodeResource = BitmapFactory.decodeResource(tne.this.d.getResources(), R$drawable.map_marker_default_bg);
            h7c h7c = null;
            this.f = null;
            dda.d dVar = new dda.d(new LatLng(((double) eVar.b) / 1000000.0d, ((double) eVar.c) / 1000000.0d), decodeResource);
            e6c e6c = tne.this.c;
            e6c.getClass();
            Intrinsics.checkNotNullParameter(dVar, "markerOption");
            kg8.c("BaiduMapImpl", 3, new y5c(dVar));
            LatLng latLng = dVar.f3208a;
            MarkerOptions markerOptions = new MarkerOptions();
            markerOptions.position(new com.baidu.mapapi.model.LatLng(latLng.getLatitude(), latLng.getLongitude()));
            int i = dVar.c;
            if (i != -1) {
                markerOptions.zIndex(i);
            }
            Bitmap bitmap = dVar.b;
            if (bitmap != null) {
                markerOptions.icon(BitmapDescriptorFactory.fromBitmap(bitmap));
            }
            markerOptions.visible(dVar.d);
            LinkedHashMap linkedHashMap = e6c.t;
            dda.b bVar = (dda.b) linkedHashMap.get(latLng);
            if (bVar == null) {
                BaiduMap baiduMap = e6c.d;
                if (baiduMap != null) {
                    overlay = baiduMap.addOverlay(markerOptions);
                } else {
                    overlay = null;
                }
                if (overlay instanceof Marker) {
                    marker = (Marker) overlay;
                } else {
                    marker = null;
                }
                if (marker != null) {
                    h7c = new h7c(marker);
                    linkedHashMap.put(latLng, h7c);
                }
                kg8.c("BaiduMapImpl", 3, new z5c(h7c));
                bVar = h7c;
            } else {
                kg8.c("BaiduMapImpl", 3, new a6c(bVar));
            }
            this.f = bVar;
            this.c = eVar;
            this.e = arrayList;
            c cVar = new c();
            this.d = cVar;
            cVar.d = this;
            cVar.l();
        }

        public final void a(boolean z) {
            c cVar;
            if (z && (cVar = this.d) != null) {
                boolean z2 = true;
                if (cVar.f9270a != 1) {
                    z2 = false;
                }
                if (z2) {
                    this.d.j();
                    this.d = null;
                }
            }
            if (this.f10434a) {
                this.f10434a = false;
            }
        }

        public final void b() {
            if (this.d != null) {
                if (!this.f10434a) {
                    kg8.G(3, "OverlayAdapter", "notifyChanged valid false this: " + this + ", mBelongState: " + this.b + ", put into valid");
                } else if (this.b != 0) {
                    kg8.G(3, "OverlayAdapter", "notifyChanged valid true this: " + this + ", mBelongState: " + this.b + ", not valid, no need to put into mValidItems");
                    return;
                } else {
                    tne.this.k.remove(this);
                    if (!tne.this.j.contains(this)) {
                        tne.this.j.add(this);
                    }
                    kg8.G(3, "OverlayAdapter", "notifyChanged valid true this: " + this + ", mBelongState: " + this.b + ", put into valid");
                }
                tne.this.e();
            }
        }

        public final String toString() {
            boolean z;
            StringBuffer stringBuffer = new StringBuffer("[");
            stringBuffer.append(this.c);
            stringBuffer.append(' ');
            stringBuffer.append(this.f10434a);
            stringBuffer.append(' ');
            StringBuilder sb = new StringBuilder("markerIsNull = ");
            dda.b bVar = this.f;
            if (bVar == null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            stringBuffer.append(sb.toString());
            stringBuffer.append(' ');
            stringBuffer.append("marker = " + System.identityHashCode(bVar) + " marker content: " + bVar);
            stringBuffer.append(']');
            return stringBuffer.toString();
        }
    }

    /* compiled from: OverlayAdapter.java */
    /* loaded from: classes9.dex */
    public interface b {
        void a(ArrayList<fue> arrayList, Point point);
    }

    /* compiled from: OverlayAdapter.java */
    /* loaded from: classes9.dex */
    public class c extends r42 {
        public a d;

        public c() {
        }

        @Override // com.oplus.aiunit.vision.r42
        public final void i(Bitmap bitmap) {
            r7c r7c;
            boolean z;
            int i;
            String str;
            IMapAbility.MarkerType markerType;
            fx8.e eVar;
            if (bitmap == null) {
                a aVar = this.d;
                aVar.f10434a = false;
                aVar.b();
                return;
            }
            a aVar2 = this.d;
            if (aVar2 == null || (eVar = aVar2.c) == null) {
                r7c = null;
            } else {
                r7c = eVar.f4327a;
            }
            if (r7c == null) {
                kg8.j(3, "OverlayAdapter", "onLoadComplete item == null, return");
                return;
            }
            if (r7c.b == 3) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                i = 0;
            } else {
                i = r7c.c;
            }
            Bitmap C = w52.C(bitmap, i, false);
            int size = this.d.e.size();
            if (size == 1) {
                str = "";
            } else {
                Pattern pattern = jyl.f6094a;
                str = new DecimalFormat("#,###").format((long) size);
            }
            tne tne = tne.this;
            if (tne.f10433a) {
                markerType = IMapAbility.MarkerType.SMALL;
            } else {
                markerType = IMapAbility.MarkerType.NORMAL;
            }
            Bitmap a2 = tne.n.a(C, str, markerType);
            dda.b bVar = this.d.f;
            if (bVar != null) {
                bVar.b(a2);
            }
            a aVar3 = this.d;
            aVar3.f10434a = true;
            aVar3.b();
        }

        @Override // com.oplus.aiunit.vision.r42
        public final void k(Bitmap bitmap) {
            synchronized (bitmap) {
                w42.g(bitmap);
            }
        }

        @Override // com.oplus.aiunit.vision.r42
        public final o5o n(wd8 wd8) {
            kg8.b("OverlayAdapter", 3, "submitBitmapTask OverlayLoader :" + this.d + ", this: " + this);
            this.d.a(false);
            r7c r7c = this.d.c.f4327a;
            tne tne = tne.this;
            return tne.f.i(new q9c(r7c, tne.p, tne.q), this);
        }
    }

    public tne(Context context, iwh iwh, v8c v8c, boolean z) {
        this.d = context;
        this.f = iwh;
        this.b = v8c;
        this.f10433a = z;
        e6c e6c = v8c.b;
        this.c = e6c;
        this.n = new bkb(context);
        e6c.m(new nok(this));
    }

    public static a g(fcb fcb, fx8.e eVar, ArrayList arrayList, CopyOnWriteArrayList copyOnWriteArrayList, boolean z) {
        a aVar = null;
        for (int i = 0; i < copyOnWriteArrayList.size(); i++) {
            if (fcb.isCancelled()) {
                return aVar;
            }
            aVar = (a) copyOnWriteArrayList.get(i);
            if (eVar.f4327a == aVar.c.f4327a) {
                if (z) {
                    copyOnWriteArrayList.remove(i);
                }
                aVar.e = arrayList;
                dda.b bVar = aVar.f;
                if (bVar != null) {
                    fx8.e eVar2 = aVar.c;
                    bVar.a(new LatLng(((double) eVar2.b) / 1000000.0d, ((double) eVar2.c) / 1000000.0d));
                    if (eVar.f4327a != aVar.c.f4327a || !aVar.f10434a) {
                        aVar.f10434a = false;
                        aVar.c = eVar;
                        c cVar = aVar.d;
                        if (cVar != null) {
                            cVar.j();
                        }
                        c cVar2 = new c();
                        aVar.d = cVar2;
                        cVar2.d = aVar;
                        cVar2.l();
                    }
                }
                return aVar;
            }
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.fx8.c
    public final Rect a() {
        e6c e6c = this.b.b;
        if (e6c != null) {
            return e6c.h();
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.fx8.c
    public final void b(int i, int i2, Rect rect, HashMap<Map.Entry<Double, Double>, Point> hashMap) {
        e6c e6c;
        if (rect != null && (e6c = this.c) != null) {
            double d = ((double) i2) / 1000000.0d;
            double d2 = ((double) i) / 1000000.0d;
            AbstractMap.SimpleEntry simpleEntry = new AbstractMap.SimpleEntry(Double.valueOf(d), Double.valueOf(d2));
            Point point = this.e;
            Point orDefault = hashMap.getOrDefault(simpleEntry, point);
            if (orDefault == point) {
                orDefault = e6c.d(new LatLng(d, d2));
                hashMap.put(new AbstractMap.SimpleEntry(Double.valueOf(d), Double.valueOf(d2)), orDefault);
            }
            if (orDefault == null) {
                return;
            }
            if (orDefault.equals(Integer.MAX_VALUE, Integer.MAX_VALUE)) {
                kg8.b("OverlayAdapter", 3, "getPaddingRegion error: point is MAX_VALUE");
                return;
            }
            int i3 = orDefault.x;
            bkb bkb = this.n;
            int i4 = bkb.b;
            rect.left = i3 - i4;
            int i5 = orDefault.y;
            int i6 = bkb.c;
            rect.top = i5 - i6;
            rect.right = i3 + i4;
            rect.bottom = i5 + i6;
        }
    }

    @Override // com.oplus.aiunit.vision.fx8.c
    public final void c(ArrayList<fx8.a> arrayList) {
        synchronized (this) {
            this.i = arrayList;
        }
        o5o o5o = this.g;
        if (o5o != null) {
            o5o.cancel(false);
        }
        o5o o5o2 = this.h;
        if (o5o2 != null) {
            o5o2.cancel(false);
        }
        this.h = this.f.h(new ecb() { // from class: com.oplus.aiunit.vision.rne
            @Override // com.oplus.aiunit.vision.ecb
            public final Object e(fcb fcb) {
                tne tne = tne.this;
                tne.getClass();
                if (fcb.isCancelled()) {
                    return null;
                }
                synchronized (tne) {
                    tne.d();
                    ArrayList<fx8.a> arrayList2 = tne.i;
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        if (fcb.isCancelled()) {
                            return null;
                        }
                        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(tne.k);
                        copyOnWriteArrayList.addAll(tne.j);
                        for (int i = 0; i < copyOnWriteArrayList.size(); i++) {
                            tne.a aVar = (tne.a) copyOnWriteArrayList.get(i);
                            if (aVar != null) {
                                aVar.b = 1;
                            }
                        }
                        CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
                        CopyOnWriteArrayList copyOnWriteArrayList3 = new CopyOnWriteArrayList(tne.l);
                        for (int i2 = 0; i2 < tne.i.size(); i2++) {
                            if (fcb.isCancelled()) {
                                return null;
                            }
                            ArrayList<fue> arrayList3 = tne.i.get(i2).c;
                            fx8.e eVar = tne.i.get(i2).b;
                            tne.a g = tne.g(fcb, eVar, arrayList3, copyOnWriteArrayList, false);
                            if (g != null) {
                                g.b = 0;
                                copyOnWriteArrayList.remove(g);
                                copyOnWriteArrayList2.add(g);
                            } else {
                                tne.a g2 = tne.g(fcb, eVar, arrayList3, copyOnWriteArrayList3, true);
                                if (g2 != null) {
                                    g2.b = 0;
                                    copyOnWriteArrayList3.remove(g2);
                                    copyOnWriteArrayList2.add(g2);
                                } else if (fcb.isCancelled()) {
                                    return null;
                                } else {
                                    tne.a aVar2 = new tne.a(eVar, arrayList3);
                                    aVar2.b = 0;
                                    copyOnWriteArrayList2.add(aVar2);
                                }
                            }
                        }
                        tne.j.clear();
                        tne.j.addAll(copyOnWriteArrayList2);
                        tne.k.clear();
                        tne.k.addAll(copyOnWriteArrayList);
                        tne.l.clear();
                        tne.l.addAll(copyOnWriteArrayList3);
                        tne.e();
                        return null;
                    }
                    tne.f(tne.j);
                    tne.f(tne.k);
                    tne.e();
                    return null;
                }
            }
        });
    }

    public final void d() {
        int i = 0;
        int i2 = 0;
        while (true) {
            CopyOnWriteArrayList<a> copyOnWriteArrayList = this.k;
            if (i2 < copyOnWriteArrayList.size()) {
                copyOnWriteArrayList.get(i2).a(true);
                i2++;
            }
        }
        while (true) {
            CopyOnWriteArrayList<a> copyOnWriteArrayList2 = this.j;
            if (i < copyOnWriteArrayList2.size()) {
                copyOnWriteArrayList2.get(i).a(true);
                i++;
            } else {
                return;
            }
        }
    }

    public final void e() {
        o5o o5o = this.g;
        if (o5o != null) {
            o5o.cancel(false);
        }
        this.g = this.f.h(new ecb() { // from class: com.oplus.aiunit.vision.sne
            @Override // com.oplus.aiunit.vision.ecb
            public final Object e(fcb fcb) {
                tne tne = tne.this;
                tne.getClass();
                if (fcb.isCancelled()) {
                    return null;
                }
                synchronized (tne) {
                    if (tne.j.size() != tne.i.size()) {
                        return null;
                    }
                    int size = tne.m.size();
                    int i = 0;
                    while (i != size) {
                        if (fcb.isCancelled()) {
                            return null;
                        }
                        tne.a aVar = tne.m.get(i);
                        if (tne.j.contains(aVar)) {
                            i++;
                        } else {
                            tne.m.remove(aVar);
                            dda.b bVar = aVar.f;
                            if (bVar != null) {
                                bVar.setVisible(false);
                            }
                            size--;
                        }
                    }
                    if (tne.m.size() != tne.j.size()) {
                        for (int i2 = 0; i2 < tne.j.size(); i2++) {
                            if (fcb.isCancelled()) {
                                return null;
                            }
                            tne.a aVar2 = tne.j.get(i2);
                            if (!tne.m.contains(aVar2) && aVar2.f10434a) {
                                tne.m.add(aVar2);
                                dda.b bVar2 = aVar2.f;
                                if (bVar2 != null) {
                                    bVar2.setVisible(true);
                                    bVar2.c();
                                }
                            }
                        }
                    }
                    int size2 = tne.m.size();
                    while (true) {
                        int i3 = size2 - 1;
                        if (size2 <= 0) {
                            break;
                        }
                        dda.b bVar3 = tne.m.get(i3).f;
                        if (bVar3 != null && bVar3.isVisible()) {
                            bVar3.c();
                        }
                        size2 = i3;
                    }
                    if (!fcb.isCancelled()) {
                        tne.f(tne.k);
                    }
                    return null;
                }
            }
        });
    }

    public final void f(CopyOnWriteArrayList copyOnWriteArrayList) {
        Bitmap icon;
        if (copyOnWriteArrayList != null) {
            while (copyOnWriteArrayList.size() > 0) {
                a aVar = (a) copyOnWriteArrayList.remove(0);
                aVar.a(true);
                if (this.l.size() < 10) {
                    aVar.b = 2;
                    this.l.add(aVar);
                } else {
                    aVar.a(true);
                    c cVar = aVar.d;
                    if (cVar != null) {
                        cVar.j();
                        aVar.d = null;
                    }
                    try {
                        dda.b bVar = aVar.f;
                        if (!(bVar == null || (icon = bVar.getIcon()) == null)) {
                            tne.this.n.getClass();
                            w42.g(icon);
                        }
                    } catch (Exception e) {
                        kg8.o("OverlayAdapter", "recycle", e);
                    }
                }
            }
        }
    }
}
