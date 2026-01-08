package com.oplus.aiunit.vision;

import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.ngb;
import com.oplus.aiunit.vision.r0m;
import com.oplus.aiunit.vision.wel;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;

/* compiled from: LabelAlbumSet.java */
/* loaded from: classes8.dex */
public final class ehb extends uhc implements vd8<List<wmc>> {
    public static final Uri[] u = {jt8.b, qt8.a(), Uri.parse("content://com.oplus.gallery.database.provider.gallery/scan_study"), j45.f5743a, j45.c};
    public volatile ArrayList<wmc> r = new ArrayList<>();
    public Locale s = xxb.a(zt4.f13129a);
    public Deferred<List<wmc>> t;

    /* compiled from: LabelAlbumSet.java */
    /* loaded from: classes8.dex */
    public class a implements r0m.b<List<wmc>> {
        public a() {
        }

        @Nullable
        public static ArrayList b(r0m.c cVar) {
            Cursor query;
            boolean z;
            ArrayList arrayList = new ArrayList();
            try {
                query = zt4.f13129a.getContentResolver().query(Uri.parse("content://com.oplus.gallery.searchpage.provider.searchsuggestionprovider/suggestions" + amj.x), null, "keyword", new String[]{"recommend/label?force=true"}, null);
            } catch (Exception e) {
                kg8.m("LabelAlbumSet", 3, null, new dhb(e, 0));
            }
            if (cVar.isCancelled()) {
                kg8.c("LabelAlbumSet", 3, new chb());
                if (query != null) {
                    query.close();
                }
                return null;
            }
            if (query != null && query.getCount() > 0) {
                int columnIndex = query.getColumnIndex(amj.J);
                int columnIndex2 = query.getColumnIndex(amj.K);
                int columnIndex3 = query.getColumnIndex(amj.L);
                int columnIndex4 = query.getColumnIndex(amj.P);
                int columnIndex5 = query.getColumnIndex(amj.g0);
                while (query.moveToNext()) {
                    String string = query.getString(columnIndex3);
                    long j = query.getLong(columnIndex4);
                    long j2 = query.getLong(columnIndex5);
                    int i = query.getInt(columnIndex);
                    int i2 = query.getInt(columnIndex2);
                    b bVar = new b();
                    bVar.f3688a = string;
                    bVar.b = j;
                    bVar.c = j2;
                    bVar.d = i;
                    bVar.e = i2;
                    arrayList.add(bVar);
                    if (bi8.E()) {
                        z = true;
                        kg8.c("LabelAlbumSet", 3, new tvb(bVar, 1));
                    } else {
                        z = true;
                    }
                }
            }
            if (query != null) {
                query.close();
            }
            return arrayList;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.r0m.b
        public final List<wmc> a(r0m.c cVar) {
            boolean z;
            boolean z2;
            ArrayList arrayList;
            long j;
            boolean z3;
            boolean z4;
            try {
                boolean z5 = false;
                if (cVar.isCancelled()) {
                    kg8.c("LabelAlbumSet", 3, new vgb(0));
                    return null;
                }
                kg8.c("LabelAlbumSet", 3, new wgb(0));
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList b = b(cVar);
                if (b == null) {
                    kg8.c("LabelAlbumSet", 3, new xgb(0));
                    return null;
                }
                ArrayList<wmc> arrayList2 = new ArrayList<>();
                Locale a2 = xxb.a(zt4.f13129a);
                ehb ehb = ehb.this;
                if (ehb.s != a2) {
                    ehb.s = a2;
                    z = true;
                } else {
                    z = false;
                }
                b.sort(new ygb());
                wel.f11668a.getClass();
                wel.a c = wel.c();
                int i = 0;
                int i2 = 0;
                while (i < b.size()) {
                    b bVar = (b) b.get(i);
                    fue c2 = t1l.i1.c(bVar.d);
                    ehb ehb2 = ehb.this;
                    ehb2.getClass();
                    shc shc = (shc) j45.g(c2);
                    if (shc != null) {
                        shc.l();
                        j = currentTimeMillis;
                        arrayList = b;
                        shc.d0(new ngb.a(bVar.d, bVar.e, bVar.c, bVar.f3688a, shc.u(ehb2.q)));
                    } else {
                        arrayList = b;
                        j = currentTimeMillis;
                    }
                    if (shc == null) {
                        z3 = false;
                        kg8.c("LabelAlbumSet", 3, new zgb(0));
                    } else {
                        z3 = false;
                        if (z) {
                            shc.n();
                        }
                        shc.a0();
                        int i3 = c.f11669a;
                        if (i3 <= 0 || c.b <= 0) {
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                        if (z4 && i3 < bVar.e) {
                            i2 = i + 1;
                        }
                        arrayList2.add(shc);
                    }
                    i++;
                    z5 = z3;
                    currentTimeMillis = j;
                    b = arrayList;
                }
                if (c.f11669a <= 0 || c.b <= 0) {
                    z2 = z5;
                } else {
                    z2 = true;
                }
                if (z2) {
                    fue c3 = t1l.j1.c(Integer.MAX_VALUE);
                    ehb.this.getClass();
                    qel qel = (qel) j45.g(c3);
                    if (qel != null) {
                        qel.y = c.b;
                        qel.E0(c.f11669a, -1, -1);
                        qel.D0(qel.H());
                    }
                    if (qel != null) {
                        arrayList2.add(i2, qel);
                    }
                }
                ehb.this.r = arrayList2;
                ehb.this.f13572a = MediaObject.k();
                kg8.c("LabelAlbumSet", 3, new ahb(this, b, c, currentTimeMillis));
                return null;
            } catch (Exception e) {
                kg8.m("LabelAlbumSet", 3, e, new bhb());
                return null;
            }
        }
    }

    /* compiled from: LabelAlbumSet.java */
    /* loaded from: classes8.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public String f3688a;
        public long b;
        public long c;
        public int d;
        public int e;

        public final String toString() {
            StringBuilder sb = new StringBuilder("ItemInfo{mName='");
            sb.append(this.f3688a);
            sb.append("', mItemId=");
            sb.append(this.b);
            sb.append(", mGalleryId=");
            sb.append(this.c);
            sb.append(", mSceneId=");
            sb.append(this.d);
            sb.append(", mCount=");
            return kj1.a(sb, this.e, '}');
        }
    }

    public ehb(fue fue) {
        super(MediaObject.k());
        fue.j(this);
        this.b = fue;
        this.o = new u93(this, u, true);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String E() {
        return "Label";
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final wmc N(int i) {
        ArrayList<wmc> arrayList = this.r;
        if (arrayList == null) {
            kg8.c("LabelAlbumSet", 3, new Function0(i) { // from class: com.oplus.aiunit.vision.qgb

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ int f8982a;

                {
                    this.f8982a = r1;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return "getSubMediaSet,album is null,index=" + this.f8982a;
                }
            });
            return null;
        } else if (i >= arrayList.size()) {
            kg8.c("LabelAlbumSet", 3, new rgb(i, arrayList));
            return null;
        } else {
            try {
                return arrayList.get(i);
            } catch (Exception e) {
                kg8.c("LabelAlbumSet", 3, new sgb(e, 0));
                return null;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final List<wmc> O(int i, int i2) {
        int i3;
        ArrayList<wmc> arrayList = this.r;
        if (arrayList == null) {
            kg8.c("LabelAlbumSet", 3, new ogb());
            return null;
        }
        int size = arrayList.size();
        if (i >= 0 && i2 >= 1 && (i3 = i + i2) <= size) {
            return new ArrayList(arrayList.subList(i, i3));
        }
        kg8.H("LabelAlbumSet", 3, new Function0(i, i2) { // from class: com.oplus.aiunit.vision.pgb

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ int f8495a;
            public final /* synthetic */ int b;

            {
                this.f8495a = r1;
                this.b = r2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return "getSubMediaSet exception, start:" + this.f8495a + ",count:" + this.b;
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
        return "LabelAlbumSet";
    }

    @Override // com.oplus.aiunit.vision.vd8
    public final synchronized void c(qd8<List<wmc>> qd8) {
        if (this.t != qd8.b()) {
            kg8.m("LabelAlbumSet", 3, null, new Function0(qd8) { // from class: com.oplus.aiunit.vision.tgb
                public final /* synthetic */ qd8 b;

                {
                    this.b = r2;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return "onFutureDone ! mLoadTask=" + ehb.this.t + " future.getJob()=" + this.b.b();
                }
            });
        } else {
            BuildersKt.launch(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new Function2() { // from class: com.oplus.aiunit.vision.ugb
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ehb ehb = ehb.this;
                    CoroutineScope coroutineScope = (CoroutineScope) obj;
                    Continuation continuation = (Continuation) obj2;
                    ehb.p = false;
                    ehb.W(null);
                    return null;
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.uhc
    public final void h0() {
        Deferred<List<wmc>> deferred = this.t;
        if (deferred != null) {
            deferred.cancel((CancellationException) null);
        }
        this.p = true;
        this.t = ew4.a(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new a(), this);
    }
}
