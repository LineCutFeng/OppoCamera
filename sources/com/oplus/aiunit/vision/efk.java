package com.oplus.aiunit.vision;

import android.net.Uri;
import android.os.Handler;
import com.oplus.aiunit.vision.r0m;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.model.data.base.utils.MediaSetUtils;
import com.oplus.gallery.framework.datatmp.R$string;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;

/* compiled from: SharedAlbumSet.java */
/* loaded from: classes8.dex */
public final class efk extends uhc implements vd8<List<kbk>> {
    public static final int A = pr4.w();
    public String t;
    public Deferred<List<kbk>> v;
    public List<kbk> w;
    public final a s = new a();
    public int x = -1;
    public Locale y = null;
    public boolean z = true;
    public final Handler r = new Handler(zt4.f13129a.getMainLooper());
    public List<kbk> u = new ArrayList();

    /* compiled from: SharedAlbumSet.java */
    /* loaded from: classes8.dex */
    public class b implements r0m.b<List<kbk>> {
        public b() {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.r0m.b
        public final List<kbk> a(r0m.c cVar) {
            kg8.e("SharedAlbumSet", "run", null);
            if (!e01.l().b()) {
                return null;
            }
            int intValue = e01.l().d().intValue();
            efk efk = efk.this;
            efk.x = intValue;
            d3c.a(new StringBuilder("run, newUpdateCount:"), efk.x, "SharedAlbumSet", null);
            if (!efk.z) {
                efk.z = e01.c().k();
            }
            return e01.l().e();
        }
    }

    public efk(fue fue) {
        super(MediaObject.k());
        fue.j(this);
        this.b = fue;
        this.o = new u93(this, Uri.parse("content://com.oplus.gallery.database.provider.gallery/shared_album"));
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final kda B() {
        return this.s;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String E() {
        if (this.y != Locale.getDefault()) {
            this.y = Locale.getDefault();
            this.t = zt4.f13129a.getResources().getString(R$string.model_cloud_share_album_set);
        }
        return this.t;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final int J() {
        return A;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final wmc N(int i) {
        hx2.b("getSubMediaSet index: ", i, "SharedAlbumSet");
        List<kbk> list = this.u;
        if (list == null || i >= list.size()) {
            return null;
        }
        return this.u.get(i);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final List<wmc> O(int i, int i2) {
        int i3;
        List<kbk> list = this.u;
        if (list == null) {
            kg8.I("SharedAlbumSet", "getSubMediaSet mAlbums is null");
            return new ArrayList();
        }
        int size = list.size();
        if (i >= 0 && i2 >= 1 && (i3 = i + i2) <= size) {
            return new ArrayList(this.u.subList(i, i3));
        }
        kg8.I("SharedAlbumSet", "getSubMediaSet exception, start:" + i + "count:" + i2);
        return null;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final int P() {
        List<kbk> list = this.u;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "SharedAlbumSet";
    }

    @Override // com.oplus.aiunit.vision.uhc, com.oplus.aiunit.vision.wmc
    public final synchronized long a0() {
        if (S()) {
            Deferred<List<kbk>> deferred = this.v;
            if (deferred != null) {
                deferred.cancel((CancellationException) null);
            }
            this.p = true;
            this.v = ew4.a(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new b(), this);
        }
        List<kbk> list = this.w;
        if (list != null) {
            this.u = list;
            this.w = null;
            for (kbk kbk : list) {
                kbk.a0();
            }
            this.f13572a = MediaObject.k();
        }
        return this.f13572a;
    }

    @Override // com.oplus.aiunit.vision.vd8
    public final synchronized void c(qd8<List<kbk>> qd8) {
        if (this.v == qd8.b()) {
            List<kbk> list = qd8.get();
            this.w = list;
            if (list == null) {
                this.w = new ArrayList();
            }
            this.r.post(new df8(this, 2));
        }
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final List<qlc> s() {
        if (this.u == null) {
            kg8.K("SharedAlbumSet", "getCoverItems mAlbums is null", null);
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (kbk kbk : this.u) {
            List<qlc> s = kbk.s();
            if (!this.z || s == null || s.isEmpty()) {
                arrayList.add(qlc.U);
            } else {
                arrayList.add(s.get(0));
            }
            if (arrayList.size() == 4) {
                break;
            }
        }
        return arrayList;
    }

    /* compiled from: SharedAlbumSet.java */
    /* loaded from: classes8.dex */
    public class a implements kda, kyc {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.kyc
        public final List<Integer> c() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(efk.A));
            return arrayList;
        }

        @Override // com.oplus.aiunit.vision.kda
        public final int d() {
            int i = efk.A;
            return z1n.d(0, efk.this.b);
        }

        @Override // com.oplus.aiunit.vision.kda
        public final String e() {
            return MediaSetUtils.a(d(), null);
        }

        @Override // com.oplus.aiunit.vision.kda
        public final kda f(kda kda) {
            return new a();
        }

        @Override // com.oplus.aiunit.vision.kda
        public final String getOrder() {
            return null;
        }

        @Override // com.oplus.aiunit.vision.kda
        public final String[] getProjection() {
            return new String[0];
        }

        @Override // com.oplus.aiunit.vision.kda
        public final void b(String str) {
        }
    }
}
