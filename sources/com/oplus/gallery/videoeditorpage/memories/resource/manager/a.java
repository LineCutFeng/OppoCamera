package com.oplus.gallery.videoeditorpage.memories.resource.manager;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.preference.PreferenceManager;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.aiunit.vision.aed;
import com.oplus.aiunit.vision.aqk;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.d3c;
import com.oplus.aiunit.vision.da1;
import com.oplus.aiunit.vision.dt5;
import com.oplus.aiunit.vision.f87;
import com.oplus.aiunit.vision.fa1;
import com.oplus.aiunit.vision.ghd;
import com.oplus.aiunit.vision.gxi;
import com.oplus.aiunit.vision.h35;
import com.oplus.aiunit.vision.hed;
import com.oplus.aiunit.vision.ied;
import com.oplus.aiunit.vision.jed;
import com.oplus.aiunit.vision.ked;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.led;
import com.oplus.aiunit.vision.mq1;
import com.oplus.aiunit.vision.nq1;
import com.oplus.aiunit.vision.nx9;
import com.oplus.aiunit.vision.pae;
import com.oplus.aiunit.vision.pv7;
import com.oplus.aiunit.vision.qae;
import com.oplus.aiunit.vision.t09;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.uhe;
import com.oplus.aiunit.vision.vid;
import com.oplus.aiunit.vision.wwb;
import com.oplus.aiunit.vision.x41;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.framework.abilities.download.IDownloadAbility;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.resource.room.VideoEditorSourceDatabase;
import com.oplus.gallery.videoeditorpage.resource.room.bean.MusicItem;
import com.oplus.tbl.exoplayer2.extractor.ts.TsExtractor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: MusicSourceManager.java */
/* loaded from: classes11.dex */
public final class a extends wwb<MusicItem, List<hed.a>> {
    public static volatile a j;

    /* compiled from: MusicSourceManager.java */
    /* renamed from: com.oplus.gallery.videoeditorpage.memories.resource.manager.a$a  reason: collision with other inner class name */
    /* loaded from: classes11.dex */
    public class C1029a implements h35<List<MusicItem>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ qae f15674a;

        public C1029a(qae qae) {
            this.f15674a = qae;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.h35
        public final void onResult(List<MusicItem> list) {
            this.f15674a.j(2, list);
        }
    }

    /* compiled from: MusicSourceManager.java */
    /* loaded from: classes11.dex */
    public class b extends fa1<List<MusicItem>> {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.fa1
        public final List a() {
            return a.this.w();
        }
    }

    /* compiled from: MusicSourceManager.java */
    /* loaded from: classes11.dex */
    public class c implements x41<uhe<hed>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ qae f15675a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ pae c;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public c(qae qae, boolean z, pae pae) {
            this.f15675a = qae;
            this.b = z;
            this.c = pae;
        }

        @Override // com.oplus.aiunit.vision.x41
        public final void onFailed(int i, String str) {
            kg8.n("Memories.MusicSourceManager", "[onFailed] code = " + i + " , msg = " + str);
            this.f15675a.e(i);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.x41
        public final void onSuccess(uhe<hed> uhe) {
            int i;
            MusicItem musicItem;
            int i2;
            uhe<hed> uhe2 = uhe;
            Throwable th = null;
            qae qae = this.f15675a;
            if (uhe2 == null || uhe2.b() == null) {
                kg8.o("Memories.MusicSourceManager", "[onSuccess] responseBean is null", null);
                qae.e(TsExtractor.TS_STREAM_TYPE_AC3);
                return;
            }
            List<hed.a> a2 = uhe2.b().a();
            StringBuilder sb = new StringBuilder("[onSuccess] songListBeanList.size = ");
            if (a2 == null) {
                i = 0;
            } else {
                i = a2.size();
            }
            d3c.a(sb, i, "Memories.MusicSourceManager", null);
            if (a2 == null) {
                qae.e(TsExtractor.TS_STREAM_TYPE_AC3);
                return;
            }
            a2.forEach(new ked());
            a aVar = a.this;
            int e = aVar.c.e();
            if (e == 0) {
                kg8.e("Memories.MusicSourceManager", "[onSuccess] checkBuiltin maybe not yet called", null);
            }
            int size = a2.size() + e;
            nq1 nq1 = aVar.c;
            int f = nq1.f();
            StringBuilder a3 = bl2.a("[onSuccess] getAllBuiltinSize = ", e, ";newSize = ", size, " , (oldSize) = ");
            a3.append(f);
            kg8.e("Memories.MusicSourceManager", a3.toString(), null);
            ArrayList arrayList = new ArrayList();
            for (hed.a aVar2 : a2) {
                e++;
                MusicItem musicItem2 = new MusicItem();
                MusicItem m = ((led) nq1).m(aVar2.e());
                if (m != null) {
                    kg8.e("Memories.MusicSourceManager", "localizeData oldMusicEntity=" + m, th);
                    int downloadState = m.getDownloadState();
                    if (TextUtils.equals(aVar2.f(), m.getUpdateTime())) {
                        if (e == m.getPosition()) {
                            th = null;
                        } else {
                            musicItem2.setThumbnailPath(m.getThumbnailPath());
                            musicItem2.setSourcePath(m.getSourcePath());
                            musicItem2.setDownloadState(downloadState);
                        }
                    } else if (m.isDefaultIcon()) {
                        musicItem2.setThumbnailPath(m.getThumbnailPath());
                        musicItem2.setSourcePath(m.getSourcePath());
                        musicItem2.setDownloadState(downloadState);
                    } else {
                        if (!TextUtils.equals(m.getThumbnailUrl(), aVar2.c()) || m.isNeedDownloadIcon()) {
                            i2 = 0;
                        } else {
                            musicItem2.setThumbnailPath(m.getThumbnailPath());
                            i2 = 1;
                        }
                        if (TextUtils.equals(m.getFileUrl(), aVar2.d()) && !m.isNeedDownloadFile()) {
                            musicItem2.setSourcePath(m.getSourcePath());
                            i2 |= 2;
                        }
                        musicItem2.setDownloadState(i2);
                    }
                } else {
                    musicItem2.setDownloadState(0);
                }
                musicItem2.setPosition(e);
                musicItem2.setMusicId(aVar2.e());
                musicItem2.setZhName(aVar2.g());
                musicItem2.setChName(aVar2.a());
                musicItem2.setEnName(aVar2.b());
                musicItem2.setThumbnailUrl(aVar2.c());
                musicItem2.setFileUrl(aVar2.d());
                musicItem2.setUpdateTime(aVar2.f());
                musicItem2.setIsBuiltin(false);
                kg8.e("Memories.MusicSourceManager", "localizeData musicEntity=" + musicItem2, null);
                arrayList.add(musicItem2);
                th = null;
            }
            int size2 = arrayList.size();
            String str = aVar.f11881a;
            pae pae = this.c;
            boolean z = this.b;
            if (size2 == 0) {
                kg8.e("Memories.MusicSourceManager", "[onSuccess] There is no need to update.", null);
                if (f > size) {
                    aVar.x(size, null);
                } else {
                    kg8.e("Memories.MusicSourceManager", "[onSuccess] And size is no change.", null);
                }
                Context context = zt4.f13129a;
                long currentTimeMillis = System.currentTimeMillis();
                SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(context).edit();
                edit.putLong(str, currentTimeMillis);
                edit.commit();
                qae.j(1, aVar.w());
                if (z) {
                    aVar.q(pae);
                    return;
                }
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                int position = ((MusicItem) it.next()).getPosition();
                if (position <= f) {
                    try {
                        musicItem = ((aed) ((aqk) ((led) nq1).f7713a)).h(position);
                    } catch (Exception e2) {
                        mq1.b("getEntityByPosition e:", e2, "MusicTableHelper", null);
                        musicItem = null;
                    }
                    if (musicItem != null && musicItem.getDownloadState() > 0) {
                        arrayList2.add(musicItem);
                    }
                }
            }
            kg8.e("Memories.MusicSourceManager", "[onSuccess] coveredEntityList = " + arrayList2, null);
            if (nq1.j(arrayList) == null) {
                kg8.o("Memories.MusicSourceManager", "[onSuccess] requestNetworkResource database insert failed!", null);
                qae.e(AIProtocol.PROTOCOL_VERSION_AIGC_LOCAL);
                return;
            }
            aVar.x(size, arrayList2);
            Context context2 = zt4.f13129a;
            long currentTimeMillis2 = System.currentTimeMillis();
            SharedPreferences.Editor edit2 = PreferenceManager.getDefaultSharedPreferences(context2).edit();
            edit2.putLong(str, currentTimeMillis2);
            edit2.commit();
            qae.j(1, aVar.w());
            if (z) {
                aVar.q(pae);
            }
        }
    }

    /* compiled from: MusicSourceManager.java */
    /* loaded from: classes11.dex */
    public class e implements dt5 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f15677a;
        public final /* synthetic */ boolean b;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public e(int i, boolean z) {
            this.f15677a = i;
            this.b = z;
        }

        @Override // com.oplus.aiunit.vision.dt5
        public final void a(int i, String str) {
            if (i == 0) {
                i = 1;
            }
            a.this.m(2, i, this.f15677a, this.b);
        }

        @Override // com.oplus.aiunit.vision.dt5
        public final void onError(int i) {
            a.this.m(4, i, this.f15677a, false);
        }

        @Override // com.oplus.aiunit.vision.dt5
        public final void onProgress(int i) {
            a.this.n(this.f15677a, i);
        }
    }

    /* compiled from: MusicSourceManager.java */
    /* loaded from: classes11.dex */
    public class f implements dt5 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ dt5 f15678a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public f(dt5 dt5, int i, int i2) {
            this.f15678a = dt5;
            this.b = i;
            this.c = i2;
        }

        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:46:0x0052 */
        /* JADX DEBUG: Multi-variable search result rejected for r7v2, resolved type: com.oplus.aiunit.vision.tt7 */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r7v1, types: [int] */
        /* JADX WARN: Type inference failed for: r7v3, types: [com.oplus.aiunit.vision.tt7] */
        @Override // com.oplus.aiunit.vision.dt5
        public final void a(int i, String str) {
            boolean w = pv7.w(str);
            Object obj = null;
            dt5 dt5 = this.f15678a;
            if (!w) {
                kg8.o("Memories.MusicSourceManager", "downloadNormal destFilePath is invalid!", null);
                if (dt5 != null) {
                    dt5.onError(136);
                }
            }
            a aVar = a.this;
            int i2 = this.b;
            if (((led) aVar.c).m(i2) != null) {
                boolean z = false;
                tt7 tt7 = this.c;
                if (tt7 == 1) {
                    gxi a2 = gxi.a();
                    ied ied = new ied(i2, dt5, aVar, str);
                    VideoEditorSourceDatabase videoEditorSourceDatabase = a2.f4832a;
                    if (videoEditorSourceDatabase != null) {
                        obj = videoEditorSourceDatabase.runInTransaction(ied);
                    }
                    Boolean bool = (Boolean) obj;
                    if (bool != null) {
                        z = bool.booleanValue();
                    }
                    if (!z) {
                        return;
                    }
                } else if (tt7 == 2) {
                    try {
                        tt7 = new tt7(str);
                        String substring = str.substring(0, str.length() - 4);
                        try {
                            pv7.A(str, substring);
                            tt7.d();
                            gxi a3 = gxi.a();
                            jed jed = new jed(i2, dt5, aVar, substring);
                            VideoEditorSourceDatabase videoEditorSourceDatabase2 = a3.f4832a;
                            if (videoEditorSourceDatabase2 != null) {
                                obj = videoEditorSourceDatabase2.runInTransaction(jed);
                            }
                            Boolean bool2 = (Boolean) obj;
                            if (bool2 != null) {
                                z = bool2.booleanValue();
                            }
                        } catch (Exception e) {
                            if (dt5 != null) {
                                dt5.onError(AIProtocol.PROTOCOL_VERSION_GLOBAL_DEP);
                            }
                            kg8.o("Memories.MusicSourceManager", "updateDownloadZipState: downloadNormal finish, unZipFolder exception", e);
                            tt7.d();
                        }
                        if (!z) {
                            return;
                        }
                    } catch (Throwable th) {
                        tt7.d();
                        throw th;
                    }
                }
                if (dt5 != null) {
                    dt5.a(i, str);
                }
            } else if (dt5 != null) {
                dt5.onError(TsExtractor.TS_STREAM_TYPE_E_AC3);
            }
        }

        @Override // com.oplus.aiunit.vision.dt5
        public final void onError(int i) {
            kg8.n("Memories.MusicSourceManager", "downloadNormal File errCode = " + i);
            dt5 dt5 = this.f15678a;
            if (dt5 != null) {
                dt5.onError(i);
            }
        }

        @Override // com.oplus.aiunit.vision.dt5
        public final void onProgress(int i) {
            dt5 dt5 = this.f15678a;
            if (dt5 != null) {
                dt5.onProgress(i);
            }
        }
    }

    public a() {
        super("key_music_last_request_time", new led(), "com.oplus.gallery.videoeditorpage.musicDownloadState");
    }

    public static a t() {
        if (j == null) {
            synchronized (a.class) {
                if (j == null) {
                    j = new a();
                }
            }
        }
        return j;
    }

    public static String u(MusicItem musicItem) {
        if (musicItem == null) {
            kg8.n("Memories.MusicSourceManager", "getMemoriesMusicPath musicItem is null");
            return null;
        } else if (musicItem.isBuiltin()) {
            return musicItem.getSourcePath();
        } else {
            String sourcePath = musicItem.getSourcePath();
            if (TextUtils.isEmpty(sourcePath)) {
                return "";
            }
            tt7[] u = new tt7(sourcePath).u();
            if (u == null || u.length < 1) {
                kg8.I("Memories.MusicSourceManager", "getVideoMusicPath, music source file is broken");
                return "";
            }
            for (tt7 tt7 : u) {
                if (tt7.j().contains(".m4a")) {
                    return tt7.f();
                }
            }
            return "";
        }
    }

    public final boolean p(boolean z) {
        boolean z2;
        List list;
        kg8.e("Memories.MusicSourceManager", "checkBuiltinItem", null);
        if ((this.i & 1) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            return true;
        }
        nq1 nq1 = this.c;
        if (!z && nq1.e() > 0) {
            return true;
        }
        Context context = zt4.f13129a;
        if (context == null) {
            kg8.o("Memories.MusicSourceManager", "context is null", null);
            list = null;
        } else {
            list = wwb.k(context, "videoeditor_music_config.json", new TypeToken<List<MusicItem>>() { // from class: com.oplus.gallery.videoeditorpage.memories.resource.manager.MusicSourceManager$7
            }.getType());
        }
        if (list == null || list.size() <= 0) {
            kg8.o("Memories.MusicSourceManager", "checkBuiltinItem parseConfig failed!", null);
            return false;
        }
        nq1.a();
        List j2 = nq1.j(list);
        SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(zt4.f13129a).edit();
        edit.putLong(this.f11881a, 0);
        edit.commit();
        if (j2 != null) {
            return true;
        }
        kg8.o("Memories.MusicSourceManager", "checkBuiltinItem insertAll failed!", null);
        return false;
    }

    public final void q(pae pae) {
        kg8.d("Memories.MusicSourceManager", "checkIcon begin");
        qae qae = new qae(pae);
        List<MusicItem> i = this.c.i();
        if (i == null) {
            kg8.n("Memories.MusicSourceManager", "getNoIconEntityList failed!");
            qae.e(AIProtocol.PROTOCOL_VERSION_AIGC_EXP);
        } else if (i.size() == 0) {
            kg8.d("Memories.MusicSourceManager", "there is no entity without icon!");
        } else {
            kg8.d("Memories.MusicSourceManager", "noIconEntityList = " + i);
            for (MusicItem musicItem : i) {
                r(musicItem, 1, new d(musicItem.getMusicId(), qae), true);
            }
        }
    }

    public final String r(MusicItem musicItem, int i, dt5 dt5, boolean z) {
        String str;
        String str2;
        if (musicItem == null) {
            kg8.o("Memories.MusicSourceManager", "musicEntity is null!", null);
            dt5.onError(TsExtractor.TS_STREAM_TYPE_DTS);
            return null;
        }
        int musicId = musicItem.getMusicId();
        int g = this.c.g(musicItem.getMusicId());
        if (g < 0) {
            dt5.onError(TsExtractor.TS_STREAM_TYPE_E_AC3);
            return null;
        } else if (!musicItem.isNeedDownload(g, i)) {
            if (i == 1) {
                str2 = musicItem.getThumbnailPath();
            } else {
                str2 = musicItem.getSourcePath();
            }
            dt5.a(36, str2);
            return null;
        } else {
            if (i == 1) {
                str = musicItem.getThumbnailUrl();
            } else if (i == 2) {
                str = musicItem.getFileUrl();
            } else {
                kg8.o("Memories.MusicSourceManager", "Error downloadFile type = " + i, null);
                dt5.onError(TsExtractor.TS_STREAM_TYPE_SPLICE_INFO);
                return null;
            }
            String c2 = f87.c(str);
            if (i == 2) {
                c2 = c2.concat("_tmp");
            }
            return wwb.d(str, new tt7(wwb.e("music"), c2).f(), new f(dt5, musicId, i), z);
        }
    }

    public final String s(MusicItem musicItem, int i, boolean z) {
        if (musicItem == null) {
            m(4, TsExtractor.TS_STREAM_TYPE_DTS, -1, false);
            return null;
        }
        int musicId = musicItem.getMusicId();
        b(musicId, i);
        if (i == 8 || !i(musicId)) {
            this.g = false;
            n(musicId, 0);
            return r(musicItem, 2, new e(musicId, z), false);
        }
        m(1, 3, musicId, z);
        return null;
    }

    public final MusicItem v(int i) {
        return ((led) this.c).m(i);
    }

    public final List<MusicItem> w() {
        ArrayList arrayList;
        led led = (led) this.c;
        led.getClass();
        try {
            arrayList = ((aed) ((aqk) led.f7713a)).l();
        } catch (Exception e2) {
            mq1.b("queryIconExistedMusic e:", e2, "MusicTableHelper", null);
            arrayList = null;
        }
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        MusicItem musicItem = new MusicItem();
        String string = zt4.f13129a.getResources().getString(R$string.videoeditor_editor_text_music_none);
        musicItem.setEnName(string);
        musicItem.setChName(string);
        musicItem.setZhName(string);
        musicItem.setThumbnailPath("videoeditor_video_editor_music_none");
        musicItem.setIsBuiltin(true);
        musicItem.setDownloadState(3);
        musicItem.setSourcePath("None");
        arrayList.add(0, musicItem);
        int size = arrayList.size();
        MusicItem musicItem2 = new MusicItem();
        String string2 = zt4.f13129a.getResources().getString(R$string.videoeditor_editor_text_music_local);
        musicItem2.setEnName(string2);
        musicItem2.setChName(string2);
        musicItem2.setZhName(string2);
        musicItem2.setThumbnailPath("videoeditor_ic_music_local");
        musicItem2.setIsBuiltin(true);
        musicItem2.setDownloadState(3);
        musicItem2.setSourcePath("local");
        arrayList.add(size, musicItem2);
        return arrayList;
    }

    public final void x(int i, ArrayList arrayList) {
        nq1 nq1 = this.c;
        List<MusicItem> h = nq1.h(i);
        ArrayList arrayList2 = new ArrayList();
        if (h != null) {
            for (MusicItem musicItem : h) {
                pv7.p(musicItem.getSourcePath());
                pv7.p(musicItem.getThumbnailPath());
                arrayList2.add(musicItem);
            }
            nq1.c(i);
        }
        if (!(arrayList == null || arrayList.size() == 0)) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                MusicItem musicItem2 = (MusicItem) it.next();
                if (((led) nq1).m(musicItem2.getMusicId()) == null) {
                    pv7.p(musicItem2.getSourcePath());
                    pv7.p(musicItem2.getThumbnailPath());
                    arrayList2.add(musicItem2);
                }
            }
        }
    }

    public final String y(pae pae, boolean z, boolean z2) {
        boolean z3;
        qae qae = new qae(pae);
        StringBuilder b2 = nx9.b("[requestNetworkResource] needDownloadIcon=", z, ", forceRequest=", z2, ", isInRequestInterval=");
        b2.append(j());
        kg8.e("Memories.MusicSourceManager", b2.toString(), null);
        if ((this.i & 2) == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            qae.e(139);
            return null;
        } else if (!vid.d()) {
            qae.e(144);
            return null;
        } else if (z2 || !j()) {
            IDownloadAbility iDownloadAbility = (IDownloadAbility) ((GalleryApplication) zt4.f13129a).a(IDownloadAbility.class);
            if (iDownloadAbility == null) {
                qae.e(-1);
                return null;
            }
            Context context = zt4.f13129a;
            String Y = iDownloadAbility.Y(context, new c(qae, z, pae), new t09(context, new ghd()));
            iDownloadAbility.close();
            return Y;
        } else {
            kg8.e("Memories.MusicSourceManager", "[requestNetworkResource] at intervals", null);
            b bVar = new b();
            bVar.f4050a = new C1029a(qae);
            fa1.b.execute(new da1(bVar));
            if (z) {
                q(pae);
            }
            return null;
        }
    }

    public final void z() {
        ArrayList g = g();
        if (g != null) {
            Iterator it = new ArrayList(g).iterator();
            while (it.hasNext()) {
                MusicItem v = v(((Integer) it.next()).intValue());
                if (v != null) {
                    s(v, 8, false);
                }
            }
            kg8.e("Memories.MusicSourceManager", "retryDownload", null);
        }
    }

    /* compiled from: MusicSourceManager.java */
    /* loaded from: classes11.dex */
    public class d implements dt5 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f15676a;
        public final /* synthetic */ qae b;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public d(int i, qae qae) {
            this.f15676a = i;
            this.b = qae;
        }

        @Override // com.oplus.aiunit.vision.dt5
        public final void a(int i, String str) {
            this.b.o(((led) a.this.c).m(this.f15676a));
        }

        @Override // com.oplus.aiunit.vision.dt5
        public final void onError(int i) {
            kg8.n("Memories.MusicSourceManager", "downloadFile Icon errCode = " + i);
            this.b.b(i, ((led) a.this.c).m(this.f15676a));
        }

        @Override // com.oplus.aiunit.vision.dt5
        public final void onProgress(int i) {
        }
    }
}
