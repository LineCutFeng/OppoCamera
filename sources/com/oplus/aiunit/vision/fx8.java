package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.r7c;
import com.oplus.gallery.framework.abilities.map.IMapAbility;
import com.oplus.gallery.framework.abilities.map.LatLng;
import java.lang.ref.WeakReference;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GeocodeClustering.java */
/* loaded from: classes9.dex */
public final class fx8 implements IMapAbility.h {

    /* renamed from: a  reason: collision with root package name */
    public final g7c f4323a;
    public final dda b;
    public d f;
    public qwb g;
    public c k;
    public pv2 l;
    public h7a m;
    public pba n;
    public IMapAbility.l o;
    public volatile qwb q;
    public final Point c = new Point(Integer.MAX_VALUE, Integer.MAX_VALUE);
    public final ArrayList<e> d = new ArrayList<>();
    public long e = -1;
    public final Rect h = new Rect();
    public final Rect i = new Rect();
    public final b j = new b();
    public volatile boolean p = false;
    public volatile boolean r = false;

    /* compiled from: GeocodeClustering.java */
    /* loaded from: classes9.dex */
    public static class a {
        public e b;

        /* renamed from: a  reason: collision with root package name */
        public final Rect f4324a = new Rect();
        public final ArrayList<fue> c = new ArrayList<>();
    }

    /* compiled from: GeocodeClustering.java */
    /* loaded from: classes9.dex */
    public class b implements qs4 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.qs4
        public final void onContentDirty(@Nullable Uri uri) {
            d dVar = fx8.this.f;
            if (dVar != null) {
                synchronized (dVar) {
                    dVar.c = true;
                    dVar.notifyAll();
                }
            }
        }
    }

    /* compiled from: GeocodeClustering.java */
    /* loaded from: classes9.dex */
    public interface c {
        Rect a();

        void b(int i, int i2, Rect rect, HashMap<Map.Entry<Double, Double>, Point> hashMap);

        void c(ArrayList<a> arrayList);
    }

    /* compiled from: GeocodeClustering.java */
    /* loaded from: classes9.dex */
    public static class d extends Thread {

        /* renamed from: a  reason: collision with root package name */
        public final WeakReference<fx8> f4326a;
        public volatile boolean b = true;
        public volatile boolean c = true;
        public volatile boolean d = false;
        public boolean e = false;

        public d(fx8 fx8) {
            this.f4326a = new WeakReference<>(fx8);
        }

        /* JADX WARNING: Removed duplicated region for block: B:57:0x00e0 A[Catch: all -> 0x0139, TryCatch #1 {, blocks: (B:28:0x0072, B:30:0x0081, B:33:0x0086, B:40:0x0094, B:42:0x00a2, B:43:0x00ae, B:45:0x00b7, B:47:0x00bd, B:48:0x00c3, B:50:0x00c7, B:51:0x00ce, B:53:0x00d6, B:57:0x00e0, B:58:0x00ea, B:60:0x0100, B:62:0x0106, B:63:0x0132), top: B:79:0x0072 }] */
        /* JADX WARNING: Removed duplicated region for block: B:58:0x00ea A[Catch: all -> 0x0139, TryCatch #1 {, blocks: (B:28:0x0072, B:30:0x0081, B:33:0x0086, B:40:0x0094, B:42:0x00a2, B:43:0x00ae, B:45:0x00b7, B:47:0x00bd, B:48:0x00c3, B:50:0x00c7, B:51:0x00ce, B:53:0x00d6, B:57:0x00e0, B:58:0x00ea, B:60:0x0100, B:62:0x0106, B:63:0x0132), top: B:79:0x0072 }] */
        /* JADX WARNING: Removed duplicated region for block: B:62:0x0106 A[Catch: all -> 0x0139, LOOP:1: B:60:0x0100->B:62:0x0106, LOOP_END, TryCatch #1 {, blocks: (B:28:0x0072, B:30:0x0081, B:33:0x0086, B:40:0x0094, B:42:0x00a2, B:43:0x00ae, B:45:0x00b7, B:47:0x00bd, B:48:0x00c3, B:50:0x00c7, B:51:0x00ce, B:53:0x00d6, B:57:0x00e0, B:58:0x00ea, B:60:0x0100, B:62:0x0106, B:63:0x0132), top: B:79:0x0072 }] */
        @Override // java.lang.Thread, java.lang.Runnable
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void run() {
            /*
            // Method dump skipped, instructions count: 347
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fx8.d.run():void");
        }
    }

    /* compiled from: GeocodeClustering.java */
    /* loaded from: classes9.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        public final r7c f4327a;
        public final int b;
        public final int c;

        public e(r7c r7c, LatLng latLng) {
            this.f4327a = r7c;
            if (latLng != null) {
                this.b = (int) (latLng.getLatitude() * 1000000.0d);
                this.c = (int) (latLng.getLongitude() * 1000000.0d);
                return;
            }
            kg8.K("GeocodeClustering", "SmallItem, latLng is null.", null);
        }

        public final String toString() {
            return "[" + this.f4327a + "]";
        }
    }

    public fx8(Context context, g7c g7c, v8c v8c) {
        this.f4323a = g7c;
        g7c.E0(-1, -1, -1);
        new Handler(context.getMainLooper());
        e6c e6c = v8c.b;
        this.b = e6c;
        e6c.l(this);
    }

    @Override // com.oplus.gallery.framework.abilities.map.IMapAbility.h
    public final void N() {
        dda dda;
        kg8.b("GeocodeClustering", 3, "onMapReady this: " + this);
        if (this.f != null && (dda = this.b) != null && !dda.a()) {
            kg8.b("GeocodeClustering", 3, "onMapReady, forceLoad");
            d dVar = this.f;
            synchronized (dVar) {
                dVar.d = true;
                synchronized (dVar) {
                    dVar.c = true;
                    dVar.notifyAll();
                }
            }
        }
    }

    public final boolean a(int i, int i2, Rect rect, HashMap hashMap) {
        int i3;
        double d2 = ((double) i2) / 1000000.0d;
        double d3 = ((double) i) / 1000000.0d;
        AbstractMap.SimpleEntry simpleEntry = new AbstractMap.SimpleEntry(Double.valueOf(d2), Double.valueOf(d3));
        Point point = this.c;
        Point point2 = (Point) hashMap.getOrDefault(simpleEntry, point);
        if (point2 == point) {
            point2 = this.b.d(new LatLng(d2, d3));
            hashMap.put(new AbstractMap.SimpleEntry(Double.valueOf(d2), Double.valueOf(d3)), point2);
        }
        int i4 = point2.x;
        if (i4 < rect.left || i4 > rect.right || (i3 = point2.y) < rect.top || i3 > rect.bottom) {
            return false;
        }
        return true;
    }

    public final void b(boolean z) {
        boolean z2 = this.r;
        StringBuilder b2 = nx9.b("setSingleMode singleMode:", z, ", currentMode: ", z2, ", hintImage: ");
        b2.append(this.g);
        kg8.b("GeocodeClustering", 3, b2.toString());
        this.r = z;
        if (z2 != z) {
            d dVar = this.f;
            if (dVar != null) {
                synchronized (dVar) {
                    dVar.d = true;
                    synchronized (dVar) {
                        dVar.c = true;
                        dVar.notifyAll();
                    }
                }
            }
            IMapAbility.l lVar = this.o;
            if (lVar != null) {
                lVar.a(z);
            }
        }
    }

    public final void c() {
        long j;
        Rect rect;
        ArrayList<a> arrayList = new ArrayList<>();
        HashMap<Map.Entry<Double, Double>, Point> hashMap = new HashMap<>();
        qwb qwb = this.g;
        e eVar = null;
        if (qwb != null) {
            double[] dArr = new double[2];
            qwb.B(dArr);
            LatLng c2 = this.b.c(dArr);
            r7c a2 = r7c.a.a(this.g);
            e eVar2 = new e(a2, c2);
            c cVar = this.k;
            if (cVar != null) {
                rect = cVar.a();
            } else {
                rect = null;
            }
            if (rect == null) {
                kg8.G(3, "GeocodeClustering", "split: MapView is not ready this: " + this);
                a aVar = new a();
                aVar.b = eVar2;
                aVar.c.add(a2.f);
                arrayList.add(aVar);
                c cVar2 = this.k;
                if (cVar2 != null) {
                    cVar2.c(arrayList);
                    return;
                }
                return;
            }
            this.h.set(rect);
            e(rect);
            this.g = null;
            eVar = eVar2;
        }
        int size = this.d.size();
        for (int i = 0; i < size; i++) {
            if (this.b.a()) {
                hashMap.clear();
                kg8.b("GeocodeClustering", 3, "map status is changing, don't split and return");
                return;
            }
            eVar = this.d.get(i);
            if (a(eVar.c, eVar.b, this.i, hashMap)) {
                if (this.q != null) {
                    j = (long) this.q.z();
                } else {
                    j = -1;
                }
                int size2 = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size2) {
                        a aVar2 = new a();
                        c cVar3 = this.k;
                        if (cVar3 != null) {
                            cVar3.b(eVar.c, eVar.b, aVar2.f4324a, hashMap);
                        }
                        aVar2.b = eVar;
                        aVar2.c.add(eVar.f4327a.f);
                        arrayList.add(aVar2);
                    } else if (this.b.a()) {
                        kg8.b("GeocodeClustering", 3, "map status is changing, don't add2Entries and return");
                        break;
                    } else {
                        a aVar3 = arrayList.get(i2);
                        if (a(eVar.c, eVar.b, aVar3.f4324a, hashMap)) {
                            if (this.f4323a.r0()) {
                                f(aVar3, eVar);
                            } else if (((long) eVar.f4327a.f9309a) == j) {
                                f(aVar3, eVar);
                            }
                            aVar3.c.add(eVar.f4327a.f);
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        kg8.b("GeocodeClustering", 3, "split sourceSize: " + this.d.size() + ", entrySize: " + arrayList.size());
        if (!(arrayList.size() != 0 || eVar == null || eVar.f4327a == null)) {
            a aVar4 = new a();
            aVar4.b = eVar;
            aVar4.c.add(eVar.f4327a.f);
            arrayList.add(aVar4);
        }
        c cVar4 = this.k;
        if (cVar4 != null) {
            cVar4.c(arrayList);
        }
    }

    public final void d() {
        this.f4323a.Y(this.j);
        if (this.f == null) {
            this.f = new d(this);
        }
        if (!this.f.isAlive()) {
            this.f.start();
            return;
        }
        kg8.G(3, "GeocodeClustering", "this" + this + "startWork reloadTask is already alive, no start");
    }

    public final void e(Rect rect) {
        if (rect == null) {
            kg8.G(3, "GeocodeClustering", "updateCacheRegion, unexpected return due to a null visibleRect");
            return;
        }
        if (this.l == null) {
            this.l = new pv2(this.m, this.n);
        }
        pv2 pv2 = this.l;
        pv2.getClass();
        Intrinsics.checkNotNullParameter(rect, "visibleRect");
        sn1 sn1 = pv2.e;
        if (sn1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("strategy");
            sn1 = null;
        }
        sn1.getClass();
        Intrinsics.checkNotNullParameter(rect, "visibleRect");
        int width = rect.left - (rect.width() * sn1.b());
        int i = rect.top;
        sn1.d();
        int height = i - (rect.height() * 1);
        int width2 = (rect.width() * sn1.c()) + rect.right;
        int i2 = rect.bottom;
        sn1.a();
        Rect rect2 = new Rect(width, height, width2, (rect.height() * 1) + i2);
        Rect rect3 = this.i;
        rect3.set(rect2);
        kg8.b("GeocodeClustering", 3, "updateCacheRegion, cachedRect: " + rect3);
    }

    public final void f(a aVar, e eVar) {
        long j;
        boolean z;
        r7c r7c;
        if (this.g != null) {
            long j2 = -1;
            if (this.q != null) {
                j = (long) this.q.z();
            } else {
                j = -1;
            }
            e eVar2 = aVar.b;
            if (!(eVar2 == null || (r7c = eVar2.f4327a) == null)) {
                j2 = (long) r7c.f9309a;
            }
            if (j2 == j) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                kg8.G(3, "GeocodeClustering", "updateCover entryConver is Hint, image : " + eVar + ", not update entry: " + aVar);
                return;
            }
            aVar.b = eVar;
            return;
        }
        aVar.b = eVar;
    }

    @Override // com.oplus.gallery.framework.abilities.map.IMapAbility.h
    public final void b1() {
    }
}
