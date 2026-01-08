package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.oplus.aiunit.vision.r0m;
import com.oplus.aiunit.vision.ssc;
import com.oplus.aiunit.vision.utc;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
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

/* compiled from: MemoriesAlbumSet.java */
/* loaded from: classes8.dex */
public final class etc extends uhc implements vd8<List<wmc>> {
    public static final Uri[] t = {jt8.b, kt8.a(), mt8.a(), Uri.parse("content://com.oplus.gallery.database.provider.gallery/memories_setmap_view")};
    public volatile ArrayList<wmc> r = new ArrayList<>();
    public Deferred<List<wmc>> s;

    /* compiled from: MemoriesAlbumSet.java */
    /* loaded from: classes8.dex */
    public class a implements r0m.b<List<wmc>> {
        public a() {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.r0m.b
        public final List<wmc> a(r0m.c cVar) {
            try {
                if (cVar.isCancelled()) {
                    kg8.c("MemoriesAlbumSet", 3, new atc());
                    return null;
                }
                kg8.c("MemoriesAlbumSet", 3, new btc());
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList<utc.b> i = utc.i(zt4.f13129a);
                if (cVar.isCancelled()) {
                    kg8.c("MemoriesAlbumSet", 3, new ctc(0));
                    return null;
                }
                ArrayList<wmc> arrayList = new ArrayList<>();
                Iterator<utc.b> it = i.iterator();
                while (it.hasNext()) {
                    utc.b next = it.next();
                    shc i0 = etc.this.i0(t1l.N0.c(next.f10973a), next);
                    if (i0 != null && next.e > 0) {
                        i0.a0();
                        arrayList.add(i0);
                    }
                }
                etc.this.r = arrayList;
                etc.this.f13572a = MediaObject.k();
                kg8.c("MemoriesAlbumSet", 3, new dtc(this, i, currentTimeMillis));
                return null;
            } catch (Exception e) {
                kg8.m("MemoriesAlbumSet", 3, e, new wjb(1));
                return null;
            }
        }
    }

    public etc(Context context, fue fue) {
        super(MediaObject.k());
        this.c = context;
        fue.j(this);
        this.b = fue;
        this.o = new u93(this, t, true);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String E() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final wmc N(int i) {
        ArrayList<wmc> arrayList = this.r;
        if (arrayList == null || i >= arrayList.size()) {
            kg8.H("MemoriesAlbumSet", 3, new Function0(arrayList, i) { // from class: com.oplus.aiunit.vision.xsc

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ List f12250a;
                public final /* synthetic */ int b;

                {
                    this.f12250a = r1;
                    this.b = r2;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return "getSubMediaSet exception, mediaSets:" + this.f12250a + "index:" + this.b;
                }
            });
            return null;
        }
        try {
            return arrayList.get(i);
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final List<wmc> O(int i, int i2) {
        int i3;
        ArrayList<wmc> arrayList = this.r;
        if (arrayList == null) {
            kg8.H("MemoriesAlbumSet", 3, new vsc(0));
            return null;
        }
        int size = arrayList.size();
        if (i >= 0 && i2 >= 1 && (i3 = i + i2) <= size) {
            return new ArrayList(arrayList.subList(i, i3));
        }
        kg8.H("MemoriesAlbumSet", 3, new Function0(i, i2) { // from class: com.oplus.aiunit.vision.wsc

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ int f11837a;
            public final /* synthetic */ int b;

            {
                this.f11837a = r1;
                this.b = r2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return "getSubMediaSet exception, start:" + this.f11837a + "count:" + this.b;
            }
        });
        return null;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final int P() {
        ArrayList<wmc> arrayList = this.r;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "MemoriesAlbumSet";
    }

    @Override // com.oplus.aiunit.vision.vd8
    public final synchronized void c(qd8<List<wmc>> qd8) {
        if (this.s != qd8.b()) {
            kg8.m("MemoriesAlbumSet", 3, null, new Function0(qd8) { // from class: com.oplus.aiunit.vision.ysc
                public final /* synthetic */ qd8 b;

                {
                    this.b = r2;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return "onFutureDone ! mLoadTask=" + etc.this.s + " future.getJob()=" + this.b.b();
                }
            });
        } else {
            BuildersKt.launch(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new Function2() { // from class: com.oplus.aiunit.vision.zsc
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    etc etc = etc.this;
                    CoroutineScope coroutineScope = (CoroutineScope) obj;
                    Continuation continuation = (Continuation) obj2;
                    etc.p = false;
                    etc.W(null);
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

    public final shc i0(fue fue, utc.b bVar) {
        shc shc = (shc) j45.g(fue);
        if (shc == null) {
            kg8.K("MemoriesAlbumSet", "getMemoriesAlbum, mediaSet is null, path is " + fue, null);
            return null;
        }
        shc.d0(new ssc.a(bVar.f10973a, bVar.c, -1, bVar.b, bVar.d, shc.u(this.q), this.q));
        return shc;
    }
}
