package com.oplus.gallery.videoeditorpage.memories.resource.manager;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.preference.PreferenceManager;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.aqk;
import com.oplus.aiunit.vision.cfi;
import com.oplus.aiunit.vision.da1;
import com.oplus.aiunit.vision.ddo;
import com.oplus.aiunit.vision.dt5;
import com.oplus.aiunit.vision.f87;
import com.oplus.aiunit.vision.fa1;
import com.oplus.aiunit.vision.fvl;
import com.oplus.aiunit.vision.ghd;
import com.oplus.aiunit.vision.h0m;
import com.oplus.aiunit.vision.h35;
import com.oplus.aiunit.vision.i0m;
import com.oplus.aiunit.vision.j0m;
import com.oplus.aiunit.vision.k0m;
import com.oplus.aiunit.vision.k85;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mq1;
import com.oplus.aiunit.vision.nq1;
import com.oplus.aiunit.vision.pae;
import com.oplus.aiunit.vision.pv7;
import com.oplus.aiunit.vision.qae;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.uhe;
import com.oplus.aiunit.vision.v09;
import com.oplus.aiunit.vision.vid;
import com.oplus.aiunit.vision.wwb;
import com.oplus.aiunit.vision.wzl;
import com.oplus.aiunit.vision.x41;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.framework.abilities.download.IDownloadAbility;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.videoeditorpage.resource.room.bean.MusicItem;
import com.oplus.gallery.videoeditorpage.resource.room.bean.ThemeItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: ThemeSourceManager.java */
/* loaded from: classes11.dex */
public final class b extends wwb<ThemeItem, List<fvl.a>> {
    public static volatile b j;

    /* compiled from: ThemeSourceManager.java */
    /* loaded from: classes11.dex */
    public class a implements h35<List<ThemeItem>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ qae f15679a;

        public a(qae qae) {
            this.f15679a = qae;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.h35
        public final void onResult(List<ThemeItem> list) {
            this.f15679a.j(34, list);
        }
    }

    /* compiled from: ThemeSourceManager.java */
    /* renamed from: com.oplus.gallery.videoeditorpage.memories.resource.manager.b$b  reason: collision with other inner class name */
    /* loaded from: classes11.dex */
    public class C1030b extends fa1<List<ThemeItem>> {
        public C1030b() {
        }

        @Override // com.oplus.aiunit.vision.fa1
        public final List a() {
            return ((k0m) b.this.c).m();
        }
    }

    /* compiled from: ThemeSourceManager.java */
    /* loaded from: classes11.dex */
    public class c implements x41<uhe<fvl>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ qae f15680a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ pae c;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public c(qae qae, boolean z, pae pae) {
            this.f15680a = qae;
            this.b = z;
            this.c = pae;
        }

        @Override // com.oplus.aiunit.vision.x41
        public final void onFailed(int i, String str) {
            kg8.n("Memories.ThemeSourceManager", "onFailed, code = " + i + " , msg = " + str);
            this.f15680a.e(i);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.x41
        public final void onSuccess(uhe<fvl> uhe) {
            ThemeItem themeItem;
            int i;
            uhe<fvl> uhe2 = uhe;
            Throwable th = null;
            kg8.e("Memories.ThemeSourceManager", "onSuccess, requestNetworkResource ", null);
            qae qae = this.f15680a;
            if (uhe2 == null || uhe2.b() == null) {
                kg8.o("Memories.ThemeSourceManager", "onSuccess, OplusResponseData is null", null);
                qae.e(257);
                return;
            }
            List<fvl.a> a2 = uhe2.b().a();
            if (a2 == null) {
                kg8.o("Memories.ThemeSourceManager", "onSuccess, templateList is null", null);
                qae.e(257);
                return;
            }
            a2.forEach(new h0m());
            kg8.e("Memories.ThemeSourceManager", "onSuccess, templateList.size=" + a2.size(), null);
            b bVar = b.this;
            int e = bVar.c.e();
            if (e == 0) {
                kg8.e("Memories.ThemeSourceManager", "onSuccess, checkBuiltin maybe not yet called", null);
            }
            int size = a2.size() + e;
            nq1 nq1 = bVar.c;
            int f = nq1.f();
            kg8.e("Memories.ThemeSourceManager", cfi.a("onSuccess, newSize = ", size, " , oldSize = ", f), null);
            ArrayList arrayList = new ArrayList();
            for (fvl.a aVar : a2) {
                kg8.e("Memories.ThemeSourceManager", "templateBean = " + aVar, th);
                e++;
                ThemeItem themeItem2 = new ThemeItem();
                ThemeItem n = ((k0m) nq1).n(aVar.f());
                if (n != null) {
                    kg8.e("Memories.ThemeSourceManager", "oldEntity = " + n, th);
                    int downloadState = n.getDownloadState();
                    if (TextUtils.equals(aVar.h(), n.getUpdateTime())) {
                        if (e == n.getPosition()) {
                            th = null;
                        } else {
                            themeItem2.setThumbnailPath(n.getThumbnailPath());
                            themeItem2.setDownloadState(n.getDownloadState());
                            themeItem2.setSourcePath(n.getSourcePath());
                        }
                    } else if (n.isDefaultIcon()) {
                        themeItem2.setThumbnailPath(n.getThumbnailPath());
                        themeItem2.setSourcePath(n.getSourcePath());
                        themeItem2.setDownloadState(downloadState);
                    } else {
                        if (!TextUtils.equals(n.getThumbnailUrl(), aVar.d()) || n.isNeedDownloadIcon()) {
                            i = 0;
                        } else {
                            themeItem2.setThumbnailPath(n.getThumbnailPath());
                            i = 1;
                        }
                        if (TextUtils.equals(n.getZipUrl(), aVar.i()) && !n.isNeedDownloadFile()) {
                            themeItem2.setSourcePath(n.getSourcePath());
                            i |= 2;
                        }
                        themeItem2.setDownloadState(i);
                    }
                } else {
                    themeItem2.setDownloadState(0);
                }
                themeItem2.setPosition(e);
                themeItem2.setThemeId(aVar.f());
                themeItem2.setZhName(aVar.g());
                themeItem2.setChName(aVar.b());
                themeItem2.setEnName(aVar.c());
                themeItem2.setIsMemoryTheme(TextUtils.equals(aVar.a(), "memory"));
                themeItem2.setSongId(aVar.e());
                themeItem2.setThumbnailUrl(aVar.d());
                themeItem2.setZipUrl(aVar.i());
                themeItem2.setUpdateTime(aVar.h());
                themeItem2.setIsBuiltin(false);
                kg8.e("Memories.ThemeSourceManager", "currentEntity = " + themeItem2, null);
                arrayList.add(themeItem2);
                th = null;
            }
            kg8.e("Memories.ThemeSourceManager", "onSuccess, templateEntityList = " + arrayList, null);
            int size2 = arrayList.size();
            String str = bVar.f11881a;
            pae pae = this.c;
            boolean z = this.b;
            if (size2 == 0) {
                kg8.e("Memories.ThemeSourceManager", "onSuccess, There is no need to update.", null);
                if (f > size) {
                    bVar.z(size, null);
                } else {
                    kg8.e("Memories.ThemeSourceManager", "onSuccess, And size is no change.", null);
                }
                Context context = zt4.f13129a;
                long currentTimeMillis = System.currentTimeMillis();
                SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(context).edit();
                edit.putLong(str, currentTimeMillis);
                edit.commit();
                qae.j(33, ((k0m) nq1).m());
                if (z) {
                    bVar.q(pae);
                    return;
                }
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                int position = ((ThemeItem) it.next()).getPosition();
                if (position <= f) {
                    try {
                        themeItem = ((wzl) ((aqk) ((k0m) nq1).f7713a)).h(position);
                    } catch (Exception e2) {
                        mq1.b("getEntityByPosition e:", e2, "ThemeTableHelper", null);
                        themeItem = null;
                    }
                    if (themeItem != null && themeItem.getDownloadState() > 0) {
                        arrayList2.add(themeItem);
                    }
                }
            }
            kg8.e("Memories.ThemeSourceManager", "onSuccess, coveredEntityList = " + arrayList2, null);
            if (nq1.j(arrayList) == null) {
                kg8.o("Memories.ThemeSourceManager", "onSuccess, requestNetworkResource database update failed!", null);
                qae.e(259);
                return;
            }
            bVar.z(size, arrayList2);
            Context context2 = zt4.f13129a;
            long currentTimeMillis2 = System.currentTimeMillis();
            SharedPreferences.Editor edit2 = PreferenceManager.getDefaultSharedPreferences(context2).edit();
            edit2.putLong(str, currentTimeMillis2);
            edit2.commit();
            qae.j(33, ((k0m) nq1).m());
            if (z) {
                bVar.q(pae);
            }
        }
    }

    public b() {
        super("key_template_last_request_time", new k0m(), "com.oplus.gallery.videoeditorpage.themeDownloadState");
    }

    public static b v() {
        if (j == null) {
            synchronized (b.class) {
                if (j == null) {
                    j = new b();
                }
            }
        }
        return j;
    }

    public final String A(pae pae, boolean z, boolean z2) {
        boolean z3;
        kg8.e("Memories.ThemeSourceManager", "requestNetworkResource", null);
        qae qae = new qae(pae);
        if ((this.i & 2) == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            qae.e(268);
            return null;
        } else if (!vid.d()) {
            qae.e(273);
            return null;
        } else if (z2 || !j()) {
            IDownloadAbility iDownloadAbility = (IDownloadAbility) ((GalleryApplication) zt4.f13129a).a(IDownloadAbility.class);
            if (iDownloadAbility == null) {
                qae.e(-1);
                return null;
            }
            Context context = zt4.f13129a;
            String Y = iDownloadAbility.Y(context, new c(qae, z, pae), new v09(context, new ghd()));
            iDownloadAbility.close();
            return Y;
        } else {
            kg8.e("Memories.ThemeSourceManager", "requestNetworkResource, at intervals", null);
            C1030b bVar = new C1030b();
            bVar.f4050a = new a(qae);
            fa1.b.execute(new da1(bVar));
            return null;
        }
    }

    public final void B() {
        kg8.e("Memories.ThemeSourceManager", "retryDownload", null);
        kg8.e("Memories.ThemeSourceManager", "retryDownloadFromMusic", null);
        ArrayList g = a.t().g();
        if (g != null) {
            Iterator it = new ArrayList(g).iterator();
            while (it.hasNext()) {
                int intValue = ((Integer) it.next()).intValue();
                ThemeItem w = w(intValue);
                if (!(w == null || a.t().f == intValue)) {
                    C(w);
                }
            }
        }
        ArrayList g2 = g();
        if (g2 != null) {
            Iterator it2 = new ArrayList(g2).iterator();
            while (it2.hasNext()) {
                int intValue2 = ((Integer) it2.next()).intValue();
                ThemeItem n = ((k0m) this.c).n(intValue2);
                if (!(n == null || this.f == intValue2)) {
                    C(n);
                }
            }
        }
    }

    public final void C(ThemeItem themeItem) {
        if (themeItem.isMemoryTheme()) {
            s(8, themeItem);
        } else {
            t(8, themeItem);
        }
    }

    public final boolean p(boolean z) {
        boolean z2;
        List list;
        StringBuilder a2 = ddo.a("[checkBuiltinItem]  ", z, "; size : ");
        nq1 nq1 = this.c;
        a2.append(nq1.e());
        kg8.e("Memories.ThemeSourceManager", a2.toString(), null);
        if ((this.i & 1) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            kg8.e("Memories.ThemeSourceManager", "[checkBuiltinItem] permitUpdateFromBuiltin  true", null);
            return true;
        } else if (!z && nq1.e() > 0) {
            return true;
        } else {
            Context context = zt4.f13129a;
            if (context == null) {
                kg8.o("Memories.ThemeSourceManager", "context is null", null);
                list = null;
            } else {
                list = wwb.k(context, "videoeditor_theme_config.json", new TypeToken<List<ThemeItem>>() { // from class: com.oplus.gallery.videoeditorpage.memories.resource.manager.ThemeSourceManager$7
                }.getType());
            }
            if (list == null) {
                kg8.e("Memories.ThemeSourceManager", "[checkBuiltinItem] items is null", null);
                return false;
            } else if (list.size() > 0) {
                nq1.a();
                List j2 = nq1.j(list);
                SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(zt4.f13129a).edit();
                edit.putLong(this.f11881a, 0);
                edit.commit();
                if (j2 != null) {
                    return true;
                }
                kg8.o("Memories.ThemeSourceManager", "checkBuiltinItem insertAll failed!", null);
                return false;
            } else {
                kg8.o("Memories.ThemeSourceManager", "checkBuiltinItem parseConfig failed!", null);
                return false;
            }
        }
    }

    public final void q(pae pae) {
        kg8.e("Memories.ThemeSourceManager", "checkIcon begin", null);
        qae qae = new qae(pae);
        List<ThemeItem> i = ((k0m) this.c).i();
        if (i == null) {
            kg8.o("Memories.ThemeSourceManager", "getNoIconEntityList failed!", null);
            qae.e(261);
        } else if (i.size() == 0) {
            kg8.e("Memories.ThemeSourceManager", "there is no entity without icon!", null);
        } else {
            kg8.e("Memories.ThemeSourceManager", "noIconEntityList = " + i, null);
            for (ThemeItem themeItem : i) {
                r(themeItem, 1, new d(themeItem.getThemeId(), qae));
            }
        }
    }

    public final String r(ThemeItem themeItem, int i, dt5 dt5) {
        String str;
        String str2;
        int themeId = themeItem.getThemeId();
        int g = this.c.g(themeItem.getThemeId());
        if (g < 0) {
            dt5.onError(263);
            return null;
        } else if (!themeItem.isNeedDownload(g, i)) {
            if (i == 1) {
                str2 = themeItem.getThumbnailPath();
            } else {
                str2 = themeItem.getSourcePath();
            }
            dt5.a(36, str2);
            return null;
        } else {
            if (i == 1) {
                str = themeItem.getThumbnailUrl();
            } else if (i == 2) {
                str = themeItem.getZipUrl();
            } else {
                kg8.o("Memories.ThemeSourceManager", "Error downloadFile type = " + i, null);
                dt5.onError(262);
                return null;
            }
            String c2 = f87.c(str);
            if (i == 2) {
                c2 = c2.concat("_tmp");
            }
            return wwb.d(str, new tt7(wwb.e("template"), c2).f(), new i0m(this, dt5, i, themeId), true);
        }
    }

    public final String s(int i, ThemeItem themeItem) {
        if (themeItem == null) {
            m(4, 267, -1, false);
            return null;
        }
        b(themeItem.getThemeId(), i);
        MusicItem v = a.t().v(themeItem.getSongId());
        if (v != null) {
            return a.t().s(v, i, true);
        }
        m(4, 269, themeItem.getThemeId(), false);
        return null;
    }

    public final String t(int i, ThemeItem themeItem) {
        int themeId = themeItem.getThemeId();
        b(themeId, i);
        if (i == 8 || !i(themeId)) {
            this.g = false;
            n(themeId, 0);
            return r(themeItem, 2, new j0m(this, themeId));
        }
        m(1, 35, themeId, false);
        return null;
    }

    public final void u(int i) {
        int i2;
        ThemeItem w = w(i);
        if (w == null) {
            m(4, 267, -1, false);
            return;
        }
        int themeId = w.getThemeId();
        synchronized (this) {
            Integer num = (Integer) this.e.get(Integer.valueOf(themeId));
            if (num == null) {
                i2 = 1;
            } else {
                i2 = num.intValue();
            }
        }
        t(i2, w);
    }

    public final ThemeItem w(int i) {
        k0m k0m = (k0m) this.c;
        k0m.getClass();
        try {
            return ((wzl) ((aqk) k0m.f7713a)).u(i);
        } catch (Exception e) {
            k85.b("getItemBySongId e:", e, "ThemeTableHelper");
            return null;
        }
    }

    public final List<ThemeItem> x() {
        k0m k0m = (k0m) this.c;
        k0m.getClass();
        try {
            return ((wzl) ((aqk) k0m.f7713a)).w();
        } catch (Exception e) {
            mq1.b("queryEnableMemoriesTheme e:", e, "ThemeTableHelper", null);
            return null;
        }
    }

    public final List<ThemeItem> y() {
        k0m k0m = (k0m) this.c;
        k0m.getClass();
        try {
            return ((wzl) ((aqk) k0m.f7713a)).p();
        } catch (Exception e) {
            mq1.b("queryIconExistedMemoriesTheme e:", e, "ThemeTableHelper", null);
            return null;
        }
    }

    public final void z(int i, ArrayList arrayList) {
        nq1 nq1 = this.c;
        k0m k0m = (k0m) nq1;
        List<ThemeItem> h = k0m.h(i);
        ArrayList arrayList2 = new ArrayList();
        if (h != null) {
            for (ThemeItem themeItem : h) {
                pv7.p(themeItem.getThumbnailPath());
                pv7.p(themeItem.getSourcePath());
                arrayList2.add(themeItem);
            }
            nq1.c(i);
        }
        if (!(arrayList == null || arrayList.size() == 0)) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ThemeItem themeItem2 = (ThemeItem) it.next();
                ThemeItem n = k0m.n(themeItem2.getThemeId());
                kg8.e("Memories.ThemeSourceManager", "nowEntity = " + n, null);
                if (n == null) {
                    pv7.p(themeItem2.getThumbnailPath());
                    pv7.p(themeItem2.getSourcePath());
                    arrayList2.add(themeItem2);
                }
            }
        }
    }

    /* compiled from: ThemeSourceManager.java */
    /* loaded from: classes11.dex */
    public class d implements dt5 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f15681a;
        public final /* synthetic */ qae b;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public d(int i, qae qae) {
            this.f15681a = i;
            this.b = qae;
        }

        @Override // com.oplus.aiunit.vision.dt5
        public final void a(int i, String str) {
            this.b.o(((k0m) b.this.c).n(this.f15681a));
        }

        @Override // com.oplus.aiunit.vision.dt5
        public final void onError(int i) {
            kg8.n("Memories.ThemeSourceManager", "downloadFile Icon errCode = " + i);
            this.b.b(i, ((k0m) b.this.c).n(this.f15681a));
        }

        @Override // com.oplus.aiunit.vision.dt5
        public final void onProgress(int i) {
        }
    }
}
