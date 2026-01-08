package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.meicam.sdk.NvsStreamingContext;
import com.oplus.aiunit.vision.te6;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import com.oplus.gallery.videoeditorpage.memories.app.ControlBarView;
import com.oplus.gallery.videoeditorpage.memories.resource.manager.b;
import com.oplus.gallery.videoeditorpage.resource.room.bean.ThemeItem;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* compiled from: EditorThemeState.java */
/* loaded from: classes11.dex */
public final class st6 extends ae6 implements te6.c {
    public final String n;
    public final String o;
    public ThemeItem p;
    public final HashMap<Integer, ThemeItem> q = new HashMap<>();

    /* compiled from: EditorThemeState.java */
    /* loaded from: classes11.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ThemeItem f10069a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(ThemeItem themeItem) {
            this.f10069a = themeItem;
        }

        @Override // java.lang.Runnable
        public final void run() {
            st6 st6 = st6.this;
            if (((mu8) st6.c).a(this.f10069a.convertToThemeInfo()) && nt.c()) {
                ((mu8) st6.c).u2();
            }
        }
    }

    public st6(Context context, ControlBarView controlBarView) {
        super("VideoEditor_MemoriesTheme", context, controlBarView, 2);
        this.n = "";
        this.o = "";
        kpa kpa = this.c;
        if (kpa != null) {
            String currentThemeName = ((mu8) kpa).f7335a.c.c.getCurrentThemeName();
            kg8.d("MeicamThemeHelper", "getCurrentTheme themeId = " + currentThemeName);
            this.n = currentThemeName;
            String X = ((mu8) this.c).X();
            this.o = X;
            kg8.e("EditorThemeState", k03.b("EditorThemeState mPrevTheme = ", currentThemeName, ", mPrevMusic = ", X), null);
            ((mu8) this.c).u2();
        }
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final int A() {
        return R$string.authorizing_request_network_title;
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final void B() {
        kg8.d("EditorThemeState", "retryDownload");
        b.v().B();
    }

    public final void G() {
        for (Map.Entry<Integer, ThemeItem> entry : this.q.entrySet()) {
            a(null, entry.getKey().intValue(), ((k0m) b.v().c).n(entry.getValue().getThemeId()));
        }
    }

    @Override // com.oplus.aiunit.vision.te6.c
    public final void a(View view, int i, Object obj) {
        kg8.e("EditorThemeState", "onIconClick pos = " + i + ", item = " + obj, null);
        if (obj instanceof ThemeItem) {
            ThemeItem themeItem = (ThemeItem) obj;
            zt6 zt6 = (zt6) this.d;
            zt6.c0 = i;
            if (this.c == null) {
                return;
            }
            if (themeItem.isNeedDownloadFile()) {
                boolean z = !vid.d();
                if (ae6.d()) {
                    mwe.d(this.f1891a, new qd6(this), null);
                    this.q.put(Integer.valueOf(i), themeItem);
                } else if (z) {
                    E();
                    this.q.put(Integer.valueOf(i), themeItem);
                } else if (!NetworkMonitor.d) {
                    kim.g(com.oplus.gallery.videoeditorpage.R$string.videoeditor_editor_no_network);
                    if (view != null) {
                        view.post(new tt6(zt6));
                    }
                } else if (NetworkMonitor.d() || !NetworkMonitor.b() || vid.c()) {
                    b.v().s(4, themeItem);
                } else {
                    F();
                    this.q.put(Integer.valueOf(i), themeItem);
                }
            } else if (!themeItem.equals(this.p)) {
                int indexOf = zt6.Z.indexOf(themeItem);
                if (indexOf >= 0 && indexOf < zt6.Z.size()) {
                    zt6.d0 = indexOf;
                }
                kg8.e("EditorThemeState", "onIconClick resourceId =  " + themeItem.getThemeId(), null);
                b.v().b(themeItem.getThemeId(), 1);
                StringBuilder sb = new StringBuilder("onIconClick click curTheme = ");
                String currentThemeName = ((mu8) this.c).f7335a.c.c.getCurrentThemeName();
                kg8.d("MeicamThemeHelper", "getCurrentTheme themeId = " + currentThemeName);
                sb.append(currentThemeName);
                sb.append(", mPrevTheme = ");
                zr2.e(sb, this.n, "EditorThemeState", null);
                NvsStreamingContext c = ((mu8) this.c).f7335a.c();
                if (c == null) {
                    kg8.G(3, "MeicamVideoEngine", "stop: NvsStreaming context isn't initialized or has been recycled");
                } else {
                    c.stop(2);
                }
                if (this.f1891a instanceof Activity) {
                    kg8.e("EditorThemeState", "onIconClick pos = " + i + ", item = " + obj, null);
                    this.p = themeItem;
                    ((Activity) this.f1891a).runOnUiThread(new a(themeItem));
                    return;
                }
                kg8.K("EditorThemeState", "onIconClick change theme failed, pos = " + i + ", item = " + obj, null);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final void b() {
        ThemeItem themeItem;
        super.b();
        kg8.e("EditorThemeState", TrackHelper.KEY_CANCEL, null);
        kpa kpa = this.c;
        if (kpa != null) {
            mu8 mu8 = (mu8) kpa;
            String currentThemeName = mu8.f7335a.c.c.getCurrentThemeName();
            kg8.d("MeicamThemeHelper", "getCurrentTheme themeId = " + currentThemeName);
            StringBuilder sb = new StringBuilder("cancel mPrevMusic = ");
            String str = this.o;
            sb.append(str);
            sb.append(", mPrevTheme = ");
            String str2 = this.n;
            kg8.e("EditorThemeState", o58.a(sb, str2, ", curTheme = ", currentThemeName), null);
            boolean L1 = mu8.L1();
            if (!TextUtils.isEmpty(str2)) {
                if (!TextUtils.equals(str2, currentThemeName)) {
                    k0m k0m = (k0m) b.v().c;
                    k0m.getClass();
                    try {
                        themeItem = ((wzl) ((aqk) k0m.f7713a)).t(str2);
                    } catch (Exception e) {
                        mq1.b("getThemeByPath e:", e, "ThemeTableHelper", null);
                        themeItem = null;
                    }
                    if (themeItem != null) {
                        mu8.a(themeItem.convertToThemeInfo());
                        if (!TextUtils.equals(str, str2)) {
                            mu8.f7335a.c.b(str);
                        }
                        mu8.u2();
                    }
                } else if (L1 && !mu8.L1()) {
                    mu8.F2();
                }
            } else if (!TextUtils.isEmpty(currentThemeName)) {
                kg8.K("EditorThemeState", k03.b("cancel error. mPrevTheme = ", str2, ", curTheme = ", currentThemeName), null);
            }
        }
        if (j()) {
            kim.g(com.oplus.gallery.videoeditorpage.R$string.videoeditor_source_cancel_download);
        }
        com.oplus.gallery.videoeditorpage.memories.resource.manager.a.t().a();
        b.v().a();
        com.oplus.gallery.videoeditorpage.memories.resource.manager.a.t().c();
        b.v().c();
        com.oplus.gallery.videoeditorpage.memories.resource.manager.a t = com.oplus.gallery.videoeditorpage.memories.resource.manager.a.t();
        synchronized (t) {
            t.e.clear();
        }
        b v = b.v();
        synchronized (v) {
            v.e.clear();
        }
        uzl uzl = uzl.k;
        synchronized (uzl.class) {
            if (uzl.k != null) {
                kg8.d("ThemeAutoDownloadHelper", "release");
                uzl.k.b();
                uzl.k = null;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final te6 g() {
        zt6 zt6 = new zt6(this.f1891a, this.b, this);
        zt6.h = this;
        return zt6;
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final void h() {
        kpa kpa = this.c;
        if (kpa != null) {
            mu8 mu8 = (mu8) kpa;
            String currentThemeName = mu8.f7335a.c.c.getCurrentThemeName();
            kg8.d("MeicamThemeHelper", "getCurrentTheme themeId = " + currentThemeName);
            StringBuilder sb = new StringBuilder("done mPrevTheme = ");
            String str = this.n;
            kg8.e("EditorThemeState", o58.a(sb, str, ", curTheme = ", currentThemeName), null);
            if (!TextUtils.equals(str, currentThemeName)) {
                xtc xtc = muc.p;
                xtc.j = currentThemeName;
                xtc.k = mu8.X();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final int i() {
        return com.oplus.gallery.videoeditorpage.R$string.videoeditor_editor_theme_download_fail;
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final boolean j() {
        int i;
        int i2;
        ArrayList g = b.v().g();
        if (g == null) {
            i = 0;
        } else {
            i = g.size();
        }
        ArrayList g2 = com.oplus.gallery.videoeditorpage.memories.resource.manager.a.t().g();
        if (g2 == null) {
            i2 = 0;
        } else {
            i2 = g2.size();
        }
        if (i2 + i > 0) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final int m() {
        return com.oplus.gallery.videoeditorpage.R$string.videoeditor_editor_theme_download_network_disconnect;
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final void n() {
        if (!NetworkMonitor.d) {
            zt6 zt6 = (zt6) this.d;
            ControlBarView controlBarView = this.b;
            kim.g(com.oplus.gallery.videoeditorpage.R$string.videoeditor_editor_no_network);
            if (controlBarView != null) {
                controlBarView.post(new tt6(zt6));
                return;
            }
            return;
        }
        com.oplus.gallery.videoeditorpage.memories.resource.manager.a.t().y(new vt6(new ut6(this)), true, false);
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final void o() {
        b.v().B();
        G();
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final void q() {
        boolean z;
        if (!k()) {
            kg8.d("EditorBaseState", "hideRequestUseNetworkDialog");
            er4 er4 = this.g;
            if (er4 == null || !er4.f()) {
                z = false;
            } else {
                this.g.a();
                z = true;
            }
            if (!z && !l()) {
                b();
            }
        }
        super.q();
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final void r() {
        super.r();
        zt6 zt6 = (zt6) this.d;
        if (zt6 != null && !this.i) {
            com.oplus.gallery.videoeditorpage.memories.resource.manager.a.t().y(new xt6(zt6), false, false);
        }
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final void t() {
        te6 te6 = this.d;
        ((zt6) te6).D();
        this.q.clear();
        com.oplus.gallery.videoeditorpage.memories.resource.manager.a.t().c();
        b.v().c();
        te6.m();
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final void u() {
        te6 te6 = this.d;
        ((zt6) te6).D();
        this.q.clear();
        com.oplus.gallery.videoeditorpage.memories.resource.manager.a.t().c();
        b.v().c();
        te6.m();
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final void v() {
        b v = b.v();
        v.a();
        v.c();
        ((zt6) this.d).D();
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final int x() {
        return com.oplus.gallery.videoeditorpage.R$string.videoeditor_video_editor_network_change_tip;
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final int y() {
        return com.oplus.gallery.videoeditorpage.R$string.videoeditor_video_editor_confirm_download_theme;
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final int z() {
        return R$string.authorizing_request_network_theme;
    }
}
