package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Handler;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.r0m;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.framework.datatmp.R$string;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;

/* compiled from: MapAlbum.java */
/* loaded from: classes8.dex */
public final class r6c extends shc implements vd8<ArrayList<qlc>> {
    public String D;
    public final Handler y;
    public final String z = "date_modified DESC, local_media._id DESC";
    public final ArrayList<qwb> A = new ArrayList<>();
    public volatile Deferred<ArrayList<qlc>> B = null;
    public ArrayList<qlc> C = null;
    public int E = 0;
    public int F = 0;

    /* compiled from: MapAlbum.java */
    /* loaded from: classes8.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            kg8.d("MapAlbum", "onFutureDone, notifyContentChanged");
            r6c.this.W(null);
        }
    }

    /* compiled from: MapAlbum.java */
    /* loaded from: classes8.dex */
    public class b implements r0m.b<ArrayList<qlc>> {

        /* renamed from: a  reason: collision with root package name */
        public final ArrayList<qlc> f9300a;

        public b(ArrayList<qlc> arrayList) {
            this.f9300a = arrayList;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.r0m.b
        public final ArrayList<qlc> a(r0m.c cVar) {
            ArrayList<qlc> arrayList;
            synchronized (r6c.this) {
                arrayList = (ArrayList) r6c.this.A.clone();
            }
            Iterator<qlc> it = this.f9300a.iterator();
            while (it.hasNext()) {
                arrayList.remove(it.next());
            }
            return arrayList;
        }
    }

    public r6c(Context context, fue fue) {
        super(context);
        this.D = null;
        this.y = new Handler(context.getMainLooper());
        this.o = new u93(this, jt8.b);
        this.D = context.getResources().getString(R$string.common_map_album_title);
        fue.j(this);
        this.b = fue;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String E() {
        return this.D;
    }

    public final int G0(StringBuffer stringBuffer) {
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = qwb.h0();
        aVar.g = "_id IN " + ((Object) stringBuffer) + " AND (media_type = 1 OR media_type = 3)";
        aVar.k = this.z;
        aVar.m = new wlc();
        return ((List) qci.a(aVar)).size();
    }

    public final void H0(int i, int i2) {
        ArrayList<qwb> arrayList;
        synchronized (this) {
            arrayList = this.A;
        }
        int min = Math.min(arrayList.size(), i2 + i) - i;
        int min2 = Math.min(32, min) + i;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("(");
        for (int i3 = i; i3 < min2; i3++) {
            stringBuffer.append(arrayList.get(i3).z());
            stringBuffer.append(",");
        }
        if (stringBuffer.lastIndexOf(",") != -1) {
            stringBuffer.deleteCharAt(stringBuffer.lastIndexOf(","));
            stringBuffer.append(")");
            int G0 = G0(stringBuffer);
            if (!(G0 == min || G0 == 0)) {
                H0(i + G0, min - G0);
            }
        }
    }

    public final void I0(List<qlc> list) {
        this.i.clear();
        this.A.clear();
        AtomicInteger atomicInteger = new AtomicInteger();
        AtomicInteger atomicInteger2 = new AtomicInteger();
        if (list != null) {
            list.forEach(new Consumer(atomicInteger, atomicInteger2) { // from class: com.oplus.aiunit.vision.q6c
                public final /* synthetic */ AtomicInteger b;
                public final /* synthetic */ AtomicInteger c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    qlc qlc = (qlc) obj;
                    r6c r6c = r6c.this;
                    r6c.getClass();
                    if (qlc instanceof qwb) {
                        r6c.A.add((qwb) qlc);
                        r6c.i.add(qlc.b);
                        if (qlc.G() == 1) {
                            this.b.incrementAndGet();
                        } else if (qlc.G() == 3) {
                            this.c.incrementAndGet();
                        }
                    }
                }
            });
        }
        this.E = atomicInteger.get();
        this.F = atomicInteger2.get();
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final List<qlc> M(int i, int i2) {
        ArrayList<qwb> arrayList;
        boolean z;
        ArrayList arrayList2 = new ArrayList();
        synchronized (this) {
            arrayList = this.A;
        }
        int size = arrayList.size();
        if (i >= size) {
            ra3.b(arrayList2, bl2.a("getSubMediaItem, start=", i, "; end=", size, "; items.size="), "MapAlbum", null);
            return arrayList2;
        }
        kg8.e("MapAlbum", cfi.a("getSubMediaItem, start=", i, "; count=", i2), null);
        H0(i, i2);
        ArrayList arrayList3 = new ArrayList();
        int i3 = 0;
        while (i < size && i3 <= i2) {
            qwb qwb = arrayList.get(i);
            if (qwb.D() >= 4) {
                z = new tt7(qwb.w()).e();
            } else {
                z = true;
            }
            if (z) {
                arrayList2.add(qwb);
                i3++;
            } else {
                arrayList3.add(qwb);
            }
            i++;
        }
        kg8.e("MapAlbum", "getSubMediaItem, del.size() : " + arrayList3.size(), null);
        if (!arrayList3.isEmpty()) {
            this.B = ew4.a(y41.f12395a, tfj.b(Dispatchers.INSTANCE), CoroutineStart.DEFAULT, new b(arrayList3), this);
        }
        return arrayList2;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "MapAlbum";
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final synchronized long a0() {
        synchronized (this) {
            ArrayList<qlc> arrayList = this.C;
            if (arrayList != null) {
                I0(arrayList);
                this.C = null;
                this.f13572a = MediaObject.k();
            }
        }
        return this.f13572a;
        if (S()) {
            this.f13572a = MediaObject.k();
        }
        return this.f13572a;
    }

    @Override // com.oplus.aiunit.vision.vd8
    public final void c(qd8<ArrayList<qlc>> qd8) {
        kg8.d("MapAlbum", "onFutureDone, mLoadTask=" + this.B + "; future.getJob()=" + qd8.b());
        if (this.B == qd8.b()) {
            synchronized (this) {
                ArrayList<qlc> arrayList = qd8.get();
                this.C = arrayList;
                if (arrayList == null) {
                    this.C = new ArrayList<>();
                }
                kg8.d("MapAlbum", "onFutureDone, mLoadBuffer.size=" + this.C.size());
            }
            this.y.post(new a());
        }
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final void e0(String str) {
        this.D = str;
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final long h() {
        return 1029;
    }

    @Override // com.oplus.aiunit.vision.shc
    public final int n0(boolean z) {
        int size;
        synchronized (this) {
            E0(-1, this.E, this.F);
            size = this.A.size();
        }
        return size;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final List<fue> o() {
        return new ArrayList(this.i);
    }
}
