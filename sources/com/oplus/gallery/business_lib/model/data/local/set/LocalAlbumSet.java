package com.oplus.gallery.business_lib.model.data.local.set;

import android.content.Context;
import android.net.Uri;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.bm9;
import com.oplus.aiunit.vision.ci8;
import com.oplus.aiunit.vision.dg2;
import com.oplus.aiunit.vision.ew4;
import com.oplus.aiunit.vision.fa5;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.jt8;
import com.oplus.aiunit.vision.kda;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.qd8;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.r0m;
import com.oplus.aiunit.vision.rub;
import com.oplus.aiunit.vision.t1l;
import com.oplus.aiunit.vision.u93;
import com.oplus.aiunit.vision.uhc;
import com.oplus.aiunit.vision.vd8;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.wq4;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.yj3;
import com.oplus.aiunit.vision.z1n;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.model.data.base.utils.MediaSetUtils;
import com.oplus.gallery.business_lib.model.data.local.set.r;
import com.oplus.gallery.business_lib.model.data.local.utils.DBCoverUtils;
import com.oplus.gallery.foundation.database.album.entry.CoverItem;
import com.oplus.gallery.framework.datatmp.R$string;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes8.dex */
public final class LocalAlbumSet extends uhc implements vd8<List<wmc>> {
    public static final Uri[] w = {jt8.b, Uri.parse("content://com.oplus.gallery.database.provider.gallery/other_album_set"), j45.f5743a, j45.c, j45.b, wq4.a(), fa5.a()};
    public static final b x = new b(3);
    public static final DateComparator y = new DateComparator();
    public final String r;
    public final boolean s;
    public Deferred<List<wmc>> u;
    public volatile List<wmc> t = new ArrayList();
    public b v = x;

    /* loaded from: classes8.dex */
    public static class DateComparator implements Comparator<dg2.a>, Serializable {
        public int compare(dg2.a aVar, dg2.a aVar2) {
            long j = aVar.f;
            if (j < 0 && aVar2.f < 0) {
                return 0;
            }
            long j2 = aVar2.f;
            if (j2 < 0) {
                return -1;
            }
            if (j < 0) {
                return 1;
            }
            return Long.compare(j2, j);
        }
    }

    /* loaded from: classes8.dex */
    public class a implements r0m.b<List<wmc>> {
        public a() {
        }

        public static void b(long j, long j2, long j3, long j4, long j5) {
            boolean z;
            if (bi8.f2380a) {
                z = ((Boolean) ci8.x.getValue()).booleanValue();
            } else {
                z = false;
            }
            if (z) {
                Locale locale = Locale.ENGLISH;
                Long valueOf = Long.valueOf(j);
                Long valueOf2 = Long.valueOf(j2);
                Long valueOf3 = Long.valueOf(j3);
                Long valueOf4 = Long.valueOf(j4);
                kg8 kg8 = kg8.f6299a;
                kg8.K("LocalAlbumSet", String.format(locale, "LocalAlbumSet-AlbumsLoader: loadEntriesTime=%d, sortHideTime=%d, getNormalTime=%d, sortNormalTime=%d, getHideTime=%d, allTime=%d", valueOf, valueOf2, 0L, valueOf3, valueOf4, yj3.a(j5)), null);
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.r0m.b
        public final List<wmc> a(r0m.c cVar) {
            long j;
            long j2;
            long j3;
            Exception e;
            long j4;
            long j5;
            long j6;
            long j7;
            long j8;
            long j9;
            long j10;
            long j11;
            long j12;
            long j13;
            long j14;
            long currentTimeMillis;
            long j15;
            long currentTimeMillis2;
            long currentTimeMillis3;
            kg8.e("LocalAlbumSet", "AlbumsLoader.run", null);
            long currentTimeMillis4 = System.currentTimeMillis();
            long currentTimeMillis5 = System.currentTimeMillis();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            try {
                qi8.d("LocalAlbumSet:AlbumsLoader");
            } catch (Exception e2) {
                e = e2;
                j2 = 0;
            } catch (Throwable th) {
                th = th;
                j2 = 0;
            }
            if (cVar.isCancelled()) {
                j3 = 0;
                j2 = 0;
            } else {
                LocalAlbumSet localAlbumSet = LocalAlbumSet.this;
                int i = localAlbumSet.v.f13585a;
                dg2.a[][] r = dg2.r(i, localAlbumSet.c);
                j2 = System.currentTimeMillis() - currentTimeMillis5;
                try {
                    currentTimeMillis = System.currentTimeMillis();
                } catch (Exception e3) {
                    e = e3;
                    j3 = 0;
                    j = 0;
                    try {
                        kg8.o("LocalAlbumSet", "run error:", e);
                        j7 = j3;
                        j8 = j2;
                        j9 = j;
                        j10 = 0;
                        b(j8, j7, j9, j10, currentTimeMillis4);
                        qi8.g();
                        LocalAlbumSet.this.t = arrayList;
                        LocalAlbumSet.this.f13572a = MediaObject.k();
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        j4 = j3;
                        j5 = j2;
                        j6 = j;
                        b(j5, j4, j6, 0, currentTimeMillis4);
                        qi8.g();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    j5 = j2;
                    j4 = 0;
                    j6 = 0;
                    b(j5, j4, j6, 0, currentTimeMillis4);
                    qi8.g();
                    throw th;
                }
                if (cVar.isCancelled()) {
                    j3 = 0;
                } else {
                    dg2.a[] aVarArr = r[0];
                    dg2.a[] aVarArr2 = r[1];
                    if (cVar.isCancelled()) {
                        j3 = 0;
                    } else {
                        Arrays.sort(aVarArr2, LocalAlbumSet.y);
                        j3 = System.currentTimeMillis() - currentTimeMillis;
                        try {
                            currentTimeMillis2 = System.currentTimeMillis();
                        } catch (Exception e4) {
                            e = e4;
                            j = 0;
                            kg8.o("LocalAlbumSet", "run error:", e);
                            j7 = j3;
                            j8 = j2;
                            j9 = j;
                            j10 = 0;
                            b(j8, j7, j9, j10, currentTimeMillis4);
                            qi8.g();
                            LocalAlbumSet.this.t = arrayList;
                            LocalAlbumSet.this.f13572a = MediaObject.k();
                            return null;
                        } catch (Throwable th4) {
                            th = th4;
                            j15 = 0;
                        }
                        if (!cVar.isCancelled()) {
                            if (LocalAlbumSet.i0(LocalAlbumSet.this, cVar, aVarArr, arrayList)) {
                                j = System.currentTimeMillis() - currentTimeMillis2;
                                try {
                                    currentTimeMillis3 = System.currentTimeMillis();
                                } catch (Exception e5) {
                                    e = e5;
                                    kg8.o("LocalAlbumSet", "run error:", e);
                                    j7 = j3;
                                    j8 = j2;
                                    j9 = j;
                                    j10 = 0;
                                    b(j8, j7, j9, j10, currentTimeMillis4);
                                    qi8.g();
                                    LocalAlbumSet.this.t = arrayList;
                                    LocalAlbumSet.this.f13572a = MediaObject.k();
                                    return null;
                                } catch (Throwable th5) {
                                    th = th5;
                                    j15 = j;
                                    j4 = j3;
                                    j5 = j2;
                                    j6 = j15;
                                    b(j5, j4, j6, 0, currentTimeMillis4);
                                    qi8.g();
                                    throw th;
                                }
                                if (!cVar.isCancelled() && LocalAlbumSet.i0(LocalAlbumSet.this, cVar, aVarArr2, arrayList2)) {
                                    LocalAlbumSet.j0(LocalAlbumSet.this, i, arrayList, arrayList2);
                                    j10 = System.currentTimeMillis() - currentTimeMillis3;
                                    j7 = j3;
                                    j8 = j2;
                                    j9 = j;
                                    b(j8, j7, j9, j10, currentTimeMillis4);
                                    qi8.g();
                                    LocalAlbumSet.this.t = arrayList;
                                    LocalAlbumSet.this.f13572a = MediaObject.k();
                                    return null;
                                }
                                j14 = j;
                                j12 = j3;
                                j13 = j2;
                                j11 = j14;
                                b(j13, j12, j11, 0, currentTimeMillis4);
                                qi8.g();
                                return null;
                            }
                        }
                    }
                }
                j12 = j3;
                j13 = j2;
                j11 = 0;
                b(j13, j12, j11, 0, currentTimeMillis4);
                qi8.g();
                return null;
            }
            j14 = 0;
            j12 = j3;
            j13 = j2;
            j11 = j14;
            b(j13, j12, j11, 0, currentTimeMillis4);
            qi8.g();
            return null;
        }
    }

    /* loaded from: classes8.dex */
    public static class b implements kda {

        /* renamed from: a  reason: collision with root package name */
        public int f13585a;

        public b() {
        }

        @Override // com.oplus.aiunit.vision.kda
        public final int d() {
            return this.f13585a;
        }

        @Override // com.oplus.aiunit.vision.kda
        public final String e() {
            return MediaSetUtils.a(this.f13585a, null);
        }

        @Override // com.oplus.aiunit.vision.kda
        public final kda f(kda kda) {
            b bVar = new b();
            bVar.f13585a = this.f13585a;
            return bVar;
        }

        @Override // com.oplus.aiunit.vision.kda
        public final String getOrder() {
            return null;
        }

        @Override // com.oplus.aiunit.vision.kda
        public final String[] getProjection() {
            return new String[0];
        }

        public b(int i) {
            this.f13585a = i;
        }

        @Override // com.oplus.aiunit.vision.kda
        public final void b(String str) {
        }
    }

    public LocalAlbumSet(Context context, fue fue, boolean z) {
        super(MediaObject.k());
        this.c = context;
        this.o = new u93(this, w, true);
        this.r = context.getResources().getString(R$string.common_set_label_local_albums);
        fue.j(this);
        this.b = fue;
        this.s = z;
    }

    public static boolean i0(LocalAlbumSet localAlbumSet, r0m.c cVar, dg2.a[] aVarArr, ArrayList arrayList) {
        Object obj;
        fue fue;
        fue fue2;
        fue fue3;
        fue fue4;
        fue fue5;
        fue fue6;
        localAlbumSet.getClass();
        for (dg2.a aVar : aVarArr) {
            if (cVar.isCancelled()) {
                return false;
            }
            int i = aVar.e;
            int i2 = localAlbumSet.v.f13585a;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            boolean z = localAlbumSet.s;
                            if (i != 8) {
                                if (i != 128) {
                                    if (i != 512) {
                                        throw new IllegalArgumentException(bic.a("getLocalAlbum exception, type:", i));
                                    } else if ((i2 & 2) == 2) {
                                        if (z) {
                                            fue6 = t1l.I1;
                                        } else {
                                            fue6 = t1l.G1;
                                        }
                                        obj = k0(z1n.a(i2, fue6));
                                    } else {
                                        if (z) {
                                            fue5 = t1l.J1;
                                        } else {
                                            fue5 = t1l.H1;
                                        }
                                        obj = k0(z1n.a(i2, fue5));
                                    }
                                }
                            } else if ((i2 & 3) == 3) {
                                if (z) {
                                    fue4 = t1l.A1;
                                } else {
                                    fue4 = t1l.T0;
                                }
                                obj = k0(z1n.a(i2, fue4));
                            } else if ((i2 & 1) == 1) {
                                if (z) {
                                    fue3 = t1l.B1;
                                } else {
                                    fue3 = t1l.U0;
                                }
                                obj = k0(z1n.a(i2, fue3));
                            } else if ((i2 & 6) != 0) {
                                if (z) {
                                    fue2 = t1l.C1;
                                } else {
                                    fue2 = t1l.V0;
                                }
                                obj = k0(z1n.a(i2, fue2));
                            } else if (i2 == 256) {
                                obj = k0(z1n.a(i2, t1l.W0));
                            } else if (i2 == 1024) {
                                obj = k0(z1n.a(i2, t1l.X0));
                            } else {
                                bm9.a("getLocalAlbum type error:", i, "LocalAlbumSet", null);
                                if (z) {
                                    fue = t1l.A1;
                                } else {
                                    fue = t1l.T0;
                                }
                                obj = k0(z1n.a(i2, fue));
                            }
                        }
                    }
                    obj = localAlbumSet.l0(i2, aVar);
                }
                obj = localAlbumSet.l0((i2 & 2048) | 2, aVar);
            } else {
                obj = localAlbumSet.l0(1 | (i2 & 2048), aVar);
            }
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return true;
    }

    public static void j0(LocalAlbumSet localAlbumSet, int i, ArrayList arrayList, ArrayList arrayList2) {
        localAlbumSet.getClass();
        if (!arrayList2.isEmpty()) {
            ArrayList arrayList3 = new ArrayList(arrayList2.size());
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(((wmc) it.next()).b.toString());
            }
            fue a2 = z1n.a(i, t1l.i);
            a2.getClass();
            StringBuilder sb = new StringBuilder("{");
            if (arrayList3.isEmpty()) {
                sb.append("}");
            } else {
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    sb.append(((String) it2.next()) + ",");
                }
                sb.replace(sb.length() - 1, sb.length(), "}");
            }
            wmc h = j45.h(a2.e(sb.toString()));
            if (h == null) {
                kg8.K("LocalAlbumSet", "addOtherAlbumSet mediaSet is null", null);
                return;
            }
            h.a0();
            arrayList.add(h);
        }
    }

    public static wmc k0(fue fue) {
        wmc h = j45.h(fue);
        h.a0();
        return h;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String E() {
        return this.r;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final wmc N(int i) {
        List<wmc> list = this.t;
        if (i >= list.size()) {
            return null;
        }
        return list.get(i);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final List<wmc> O(int i, int i2) {
        int i3;
        List<wmc> list = this.t;
        int size = list.size();
        if (i >= 0 && i2 >= 1 && (i3 = i + i2) <= size) {
            return new ArrayList(list.subList(i, i3));
        }
        kg8.I("LocalAlbumSet", "getSubMediaSet exception, start:" + i + "count:" + i2);
        return null;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final int P() {
        return this.t.size();
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "LocalAlbumSet";
    }

    @Override // com.oplus.aiunit.vision.uhc, com.oplus.aiunit.vision.wmc
    public final synchronized long a0() {
        boolean S = S();
        kg8.e("LocalAlbumSet", "reload isDirty: " + S, null);
        if (S) {
            Deferred<List<wmc>> deferred = this.u;
            if (deferred != null) {
                deferred.cancel((CancellationException) null);
            }
            this.p = true;
            this.u = ew4.a(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new a(), this);
        }
        return this.f13572a;
    }

    @Override // com.oplus.aiunit.vision.vd8
    public final synchronized void c(qd8<List<wmc>> qd8) {
        if (this.u != qd8.b()) {
            kg8.n("LocalAlbumSet", "onFutureDone ! mLoadTask=" + this.u + " future.getJob()=" + qd8.b());
            return;
        }
        BuildersKt.launch(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new rub(this, 0));
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final void d0(kda kda) {
        this.v = (b) kda;
    }

    public final r l0(int i, dg2.a aVar) {
        fue fue;
        String filePath;
        qlc c;
        fue fue2;
        fue fue3;
        fue fue4;
        int i2 = i & 3;
        boolean z = this.s;
        boolean z2 = true;
        if (i2 == 1) {
            if (z) {
                fue4 = t1l.m1;
            } else {
                fue4 = t1l.j0;
            }
            fue = z1n.a(i, fue4);
        } else if (i2 == 2) {
            if (z) {
                fue3 = t1l.n1;
            } else {
                fue3 = t1l.k0;
            }
            fue = z1n.a(i, fue3);
        } else if ((i & 256) != 0) {
            fue = z1n.a(i, t1l.l0);
        } else if ((i & 1024) != 0) {
            fue = z1n.a(i, t1l.n0);
        } else {
            if (z) {
                fue2 = t1l.l1;
            } else {
                fue2 = t1l.i0;
            }
            fue = z1n.a(i, fue2);
        }
        r rVar = (r) j45.h(fue.c(aVar.f3254a));
        if (rVar == null) {
            kg8.o("LocalAlbumSet", "createLocalAlbum is null !", null);
            return null;
        }
        rVar.m = aVar.b;
        ArrayList arrayList = new ArrayList(aVar.d);
        r.a aVar2 = rVar.C;
        Pair<Integer, CoverItem> b2 = DBCoverUtils.b(rVar.i0());
        if (aVar2 instanceof r.a) {
            aVar2.b = i;
            aVar2.l(arrayList);
            aVar2.e = aVar.c;
            aVar2.k(rVar.i0());
            aVar2.f = b2.getFirst().intValue();
            if (z || !this.q) {
                z2 = false;
            }
            aVar2.c = rVar.u(z2);
            aVar2.h = b2.getSecond();
        }
        rVar.a0();
        rVar.E0(aVar.h, -1, -1);
        CoverItem second = b2.getSecond();
        qlc qlc = aVar.i;
        Intrinsics.checkNotNullParameter(qlc, "srcMediaItem");
        if (!(second == null || (StringsKt__StringsJVMKt.equals$default(second.getFilePath(), qlc.w(), false, 2, null)) || (filePath = second.getFilePath()) == null || (c = DBCoverUtils.c(filePath)) == null)) {
            qlc = c;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(qlc);
        rVar.C0(arrayList2);
        return rVar;
    }
}
