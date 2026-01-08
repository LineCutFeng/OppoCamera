package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.aiunit.vision.m99;
import com.oplus.aiunit.vision.r0m;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.framework.datatmp.R$string;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;

/* compiled from: PersonAlbumSet.java */
/* loaded from: classes8.dex */
public class hxe extends uhc implements vd8<List<wmc>> {
    public static final Uri[] t = {jt8.b, ot8.a(), j45.f5743a};
    public volatile ArrayList<wmc> r = new ArrayList<>();
    public Deferred<List<wmc>> s;

    /* compiled from: PersonAlbumSet.java */
    /* loaded from: classes8.dex */
    public class a implements r0m.b<List<wmc>> {
        public a() {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.r0m.b
        public final List<wmc> a(r0m.c cVar) {
            try {
                if (cVar.isCancelled()) {
                    kg8.c("PersonAlbumSet", 3, new exe(0));
                    return null;
                }
                kg8.c("PersonAlbumSet", 3, new fxe(0));
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList<m99.a> j0 = hxe.this.j0();
                if (cVar.isCancelled()) {
                    kg8.c("PersonAlbumSet", 3, new chb());
                    return null;
                }
                ArrayList<wmc> arrayList = new ArrayList<>();
                hxe.this.getClass();
                fue fue = v1l.d;
                Iterator<m99.a> it = j0.iterator();
                while (it.hasNext()) {
                    m99.a next = it.next();
                    uwe i0 = hxe.i0(hxe.this, next, fue);
                    if (i0 != null) {
                        i0.a0();
                        i0.e0(next.b);
                        i0.E0(next.c, next.d, next.e);
                        arrayList.add(i0);
                    }
                }
                hxe.this.r = arrayList;
                hxe.this.f13572a = MediaObject.k();
                kg8.c(hxe.this.Q(), 3, new gxe(this, j0, currentTimeMillis));
                return null;
            } catch (Exception e) {
                kg8.m("PersonAlbumSet", 3, e, new fw8(1));
                return null;
            }
        }
    }

    public hxe(fue fue) {
        super(MediaObject.k());
        Z(t);
        fue.j(this);
        this.b = fue;
    }

    public static uwe i0(hxe hxe, m99.a aVar, fue fue) {
        hxe.getClass();
        fue d = fue.d(aVar.f7090a);
        uwe uwe = (uwe) j45.g(d);
        if (uwe == null) {
            kg8.H(hxe.Q(), 3, new dxe(d, 0));
            return null;
        }
        uwe.e0(aVar.b);
        uwe.E0(aVar.c, aVar.d, aVar.e);
        uwe.D0(m65.y(false));
        return uwe;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public String E() {
        return zt4.f13129a.getResources().getString(R$string.model_face_album_set);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final wmc N(int i) {
        ArrayList<wmc> arrayList = this.r;
        if (i < 0 || arrayList == null || i >= arrayList.size()) {
            return null;
        }
        return arrayList.get(i);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final List<wmc> O(int i, int i2) {
        int i3;
        ArrayList<wmc> arrayList = this.r;
        if (arrayList == null) {
            kg8.H(Q(), 3, new bxe(0));
            return new ArrayList();
        }
        int size = arrayList.size();
        if (i >= 0 && i2 >= 1 && (i3 = i + i2) <= size) {
            return new ArrayList(arrayList.subList(i, i3));
        }
        kg8.H(Q(), 3, new Function0(i, i2) { // from class: com.oplus.aiunit.vision.cxe

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ int f3035a;
            public final /* synthetic */ int b;

            {
                this.f3035a = r1;
                this.b = r2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return "getSubMediaSet exception, start:" + this.f3035a + "count:" + this.b;
            }
        });
        return new ArrayList();
    }

    @Override // com.oplus.aiunit.vision.wmc
    public int P() {
        ArrayList<wmc> arrayList = this.r;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public String Q() {
        return "PersonAlbumSet";
    }

    @Override // com.oplus.aiunit.vision.vd8
    public final synchronized void c(qd8<List<wmc>> qd8) {
        if (this.s != qd8.b()) {
            kg8.m("PersonAlbumSet", 3, null, new Function0(qd8) { // from class: com.oplus.aiunit.vision.wwe
                public final /* synthetic */ qd8 b;

                {
                    this.b = r2;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return "onFutureDone ! mLoadTask=" + hxe.this.s + " future.getJob()=" + this.b.b();
                }
            });
        } else {
            BuildersKt.launch(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new Function2() { // from class: com.oplus.aiunit.vision.xwe
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    hxe hxe = hxe.this;
                    CoroutineScope coroutineScope = (CoroutineScope) obj;
                    Continuation continuation = (Continuation) obj2;
                    hxe.p = false;
                    hxe.W(null);
                    return null;
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.uhc
    public final void h0() {
        Deferred<List<wmc>> deferred = this.s;
        if (deferred != null) {
            deferred.cancel((CancellationException) null);
        }
        this.p = true;
        this.s = ew4.a(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new a(), this);
    }

    public ArrayList<m99.a> j0() {
        return m99.k("(num_big_faces > 0 OR has_big_face = 1) AND (group_visible = 1 OR (group_visible = 0 AND num_all_faces >= 8))", "group_name IS NOT NULL AND group_name != '' DESC, num_all_faces DESC, group_id ASC", null);
    }

    public final void k0(int i, int i2) {
        ArrayList<wmc> arrayList = this.r;
        if (arrayList == null) {
            kg8.c(Q(), 3, new Function0(i, i2) { // from class: com.oplus.aiunit.vision.ywe

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ int f12749a;
                public final /* synthetic */ int b;

                {
                    this.f12749a = r1;
                    this.b = r2;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return "prepareCoverItemsBatch albums is null:" + this.f12749a + ", count:" + this.b;
                }
            });
            return;
        }
        int size = arrayList.size();
        int i3 = i + i2;
        if (i < 0 || i2 < 1 || i3 > size) {
            kg8.H(Q(), 3, new Function0(i, i2, size) { // from class: com.oplus.aiunit.vision.zwe

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ int f13170a;
                public final /* synthetic */ int b;
                public final /* synthetic */ int c;

                {
                    this.f13170a = r1;
                    this.b = r2;
                    this.c = r3;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return "prepareCoverItemsBatch err, start:" + this.f13170a + ", count:" + this.b + ", size:" + this.c;
                }
            });
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        while (i < i3) {
            if (arrayList.get(i).e.isEmpty()) {
                arrayList2.add(arrayList.get(i));
            }
            i++;
        }
        if (!arrayList2.isEmpty()) {
            fue fue = v1l.d;
            String str = m99.f7089a;
            long currentTimeMillis = System.currentTimeMillis();
            m99.l(m99.j(arrayList2, (String[]) co7.y0.clone(), fue));
            xn.c(currentTimeMillis, new StringBuilder("loadCoverItemsFromDb: cost time"), "GroupHelper", null);
        }
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final List<qlc> s() {
        qlc qlc;
        if (this.r == null) {
            kg8.m(Q(), 3, null, new axe(0));
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            int size = this.r.size();
            if (size == 0) {
                return new ArrayList();
            }
            if (size > 4) {
                size = 4;
            }
            for (int i = 0; i < size; i++) {
                uwe uwe = (uwe) this.r.get(i);
                if (!(uwe == null || ((ArrayList) uwe.s()).isEmpty() || (qlc = (qlc) ((ArrayList) uwe.s()).get(0)) == null)) {
                    arrayList.add(qlc);
                }
            }
            return arrayList;
        }
    }
}
