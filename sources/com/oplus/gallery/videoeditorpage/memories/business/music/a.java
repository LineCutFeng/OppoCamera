package com.oplus.gallery.videoeditorpage.memories.business.music;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.meicam.sdk.NvsStreamingContext;
import com.meicam.themehelper.NvsThemeHelper;
import com.oplus.aiunit.vision.ae6;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.er4;
import com.oplus.aiunit.vision.frc;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.kpa;
import com.oplus.aiunit.vision.mu8;
import com.oplus.aiunit.vision.muc;
import com.oplus.aiunit.vision.mwe;
import com.oplus.aiunit.vision.nt;
import com.oplus.aiunit.vision.o58;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.qd6;
import com.oplus.aiunit.vision.qnk;
import com.oplus.aiunit.vision.sm6;
import com.oplus.aiunit.vision.sye;
import com.oplus.aiunit.vision.te6;
import com.oplus.aiunit.vision.vid;
import com.oplus.aiunit.vision.vm6;
import com.oplus.aiunit.vision.ydo;
import com.oplus.aiunit.vision.yfj;
import com.oplus.aiunit.vision.z7j;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.gallery.standard_lib.ui.panel.PanelFragment;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import com.oplus.gallery.videoeditorpage.R$menu;
import com.oplus.gallery.videoeditorpage.memories.app.ControlBarView;
import com.oplus.gallery.videoeditorpage.resource.room.bean.MusicItem;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: EditorMusicState.java */
/* loaded from: classes11.dex */
public final class a extends ae6 implements te6.c {
    public final String n;
    public int o;
    public final HashMap<Integer, MusicItem> p = new HashMap<>();

    /* compiled from: EditorMusicState.java */
    /* renamed from: com.oplus.gallery.videoeditorpage.memories.business.music.a$a  reason: collision with other inner class name */
    /* loaded from: classes11.dex */
    public class RunnableC1027a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ vm6 f15659a;
        public final /* synthetic */ MusicItem b;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public RunnableC1027a(vm6 vm6, MusicItem musicItem) {
            this.f15659a = vm6;
            this.b = musicItem;
        }

        @Override // java.lang.Runnable
        public final void run() {
            vm6 vm6 = this.f15659a;
            MusicItem musicItem = this.b;
            vm6.F(musicItem);
            String u = com.oplus.gallery.videoeditorpage.memories.resource.manager.a.u(musicItem);
            a aVar = a.this;
            ((mu8) aVar.c).f7335a.c.b(u);
            if (nt.c()) {
                ((mu8) aVar.c).u2();
            }
        }
    }

    /* compiled from: EditorMusicState.java */
    /* loaded from: classes11.dex */
    public class b implements PanelDialog.c {
        public b() {
        }
    }

    /* compiled from: EditorMusicState.java */
    /* loaded from: classes11.dex */
    public class c extends yfj {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.pae
        public final void j(int i, @Nullable List list) {
            a aVar = a.this;
            te6 te6 = aVar.d;
            if (te6 instanceof vm6) {
                ((vm6) te6).D(list);
            }
            com.oplus.gallery.videoeditorpage.memories.resource.manager.a.t().z();
            aVar.H();
        }
    }

    public a(Context context, ControlBarView controlBarView) {
        super("MemoriesMusic", context, controlBarView, 2);
        this.o = 0;
        com.oplus.gallery.videoeditorpage.memories.resource.manager.a.t().p(false);
        kpa kpa = this.c;
        if (kpa != null) {
            String X = ((mu8) kpa).X();
            this.n = X;
            kg8.d("EditorMusicState", "EditorMusicState mPrevMusic = " + X);
            ((mu8) this.c).u2();
            this.o = ((mu8) this.c).n0();
        }
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final int A() {
        return R$string.authorizing_request_network_title;
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final void B() {
        kg8.d("EditorMusicState", "retryDownload");
        com.oplus.gallery.videoeditorpage.memories.resource.manager.a.t().z();
    }

    public final void G() {
        Context context = this.f1891a;
        FragmentActivity fragmentActivity = (FragmentActivity) context;
        if (!fragmentActivity.isDestroyed() && !fragmentActivity.isFinishing()) {
            MusicTrimFragment musicTrimFragment = new MusicTrimFragment();
            musicTrimFragment.A = new qnk(this);
            String string = context.getResources().getString(com.oplus.gallery.videoeditorpage.R$string.videoeditor_music_picker_title);
            int i = R$menu.videoeditor_menu_panel_cancel;
            PanelFragment panelFragment = new PanelFragment();
            panelFragment.setContentFragment(musicTrimFragment);
            panelFragment.setToolbarEnable(true);
            panelFragment.setTitle(string);
            panelFragment.setPreventDismissEnable(false);
            panelFragment.setDefaultMenuEnable(false);
            panelFragment.setMenuLayoutId(i);
            panelFragment.setDragViewVisibility(4);
            panelFragment.setBackgroundColor(null);
            panelFragment.setNavColor(null);
            panelFragment.setMenuLeftBtnListener(new MenuItem.OnMenuItemClickListener() { // from class: com.oplus.aiunit.vision.km6
                @Override // android.view.MenuItem.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    PanelFragment.this.dismiss();
                    return true;
                }
            });
            boolean booleanValue = Boolean.TRUE.booleanValue();
            Integer valueOf = Integer.valueOf(PanelFragment.getPanelFinalNavColor(fragmentActivity, false));
            b bVar = new b();
            PanelDialog panelDialog = new PanelDialog();
            panelDialog.setPeekHeight(0);
            panelDialog.setFirstShowCollapsed(false);
            panelDialog.S1(panelFragment);
            panelDialog.setSkipCollapsed(booleanValue);
            panelDialog.f = null;
            panelDialog.setIsShowInMaxHeight(false);
            if (valueOf != null) {
                panelDialog.setFinalNavColorAfterDismiss(valueOf.intValue());
            }
            panelDialog.setExecuteNavColorAnimAfterDismiss(true);
            panelDialog.m = bVar;
            panelDialog.T1(fragmentActivity.getSupportFragmentManager());
        }
    }

    public final void H() {
        for (Map.Entry<Integer, MusicItem> entry : this.p.entrySet()) {
            a(null, entry.getKey().intValue(), com.oplus.gallery.videoeditorpage.memories.resource.manager.a.t().v(entry.getValue().getMusicId()));
        }
    }

    @Override // com.oplus.aiunit.vision.te6.c
    public final void a(View view, int i, Object obj) {
        kg8.e("EditorMusicState", "onIconClick pos = " + i + ", item = " + obj, null);
        if (this.c != null && (obj instanceof MusicItem)) {
            MusicItem musicItem = (MusicItem) obj;
            vm6 vm6 = (vm6) this.d;
            vm6.b0 = i;
            boolean z = false;
            if (TextUtils.equals("local", musicItem.getSourcePath())) {
                vm6.F(musicItem);
                FragmentActivity fragmentActivity = (FragmentActivity) this.f1891a;
                if (fragmentActivity != null && !bq4.b("is_region_cn")) {
                    String[] strArr = z7j.f12874a;
                    if (fragmentActivity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0) {
                        z = true;
                    }
                    if (!z) {
                        fragmentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 100);
                        this.o = i;
                    }
                }
                G();
                this.o = i;
            } else if (i == this.o) {
            } else {
                if (musicItem.isNeedDownloadFile()) {
                    boolean z2 = !vid.d();
                    if (ae6.d()) {
                        mwe.d(this.f1891a, new qd6(this), null);
                        this.p.put(Integer.valueOf(i), musicItem);
                    } else if (z2) {
                        E();
                        this.p.put(Integer.valueOf(i), musicItem);
                    } else if (!NetworkMonitor.d) {
                        kim.g(com.oplus.gallery.videoeditorpage.R$string.videoeditor_editor_no_network);
                        if (view != null) {
                            view.post(new sye(vm6, 9));
                        }
                    } else if (NetworkMonitor.d() || !NetworkMonitor.b() || vid.c()) {
                        com.oplus.gallery.videoeditorpage.memories.resource.manager.a.t().s(musicItem, 4, false);
                    } else {
                        F();
                        this.p.put(Integer.valueOf(i), musicItem);
                    }
                } else {
                    kg8.e("EditorMusicState", "onIconClick", null);
                    com.oplus.gallery.videoeditorpage.memories.resource.manager.a.t().b(musicItem.getMusicId(), 1);
                    if (TextUtils.equals("None", musicItem.getSourcePath())) {
                        vm6.F(musicItem);
                        ((mu8) this.c).q3();
                        ((mu8) this.c).u2();
                        this.o = i;
                        return;
                    }
                    NvsStreamingContext c2 = ((mu8) this.c).f7335a.c();
                    if (c2 == null) {
                        kg8.G(3, "MeicamVideoEngine", "stop: NvsStreaming context isn't initialized or has been recycled");
                    } else {
                        c2.stop(2);
                    }
                    if (this.f1891a instanceof Activity) {
                        kg8.e("EditorMusicState", "onIconClick pos = " + i + ", item = " + obj, null);
                        ((Activity) this.f1891a).runOnUiThread(new RunnableC1027a(vm6, musicItem));
                    } else {
                        kg8.K("EditorMusicState", "onIconClick change music failed, pos = " + i + ", item = " + obj, null);
                    }
                    this.o = i;
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final void b() {
        super.b();
        kg8.e("EditorMusicState", TrackHelper.KEY_CANCEL, null);
        kpa kpa = this.c;
        if (kpa != null) {
            mu8 mu8 = (mu8) kpa;
            String X = mu8.X();
            StringBuilder sb = new StringBuilder("cancel mPrevMusic = ");
            String str = this.n;
            kg8.e("EditorMusicState", o58.a(sb, str, ", curMusic = ", X), null);
            boolean L1 = mu8.L1();
            boolean isEmpty = TextUtils.isEmpty(str);
            frc frc = mu8.f7335a;
            if (!isEmpty) {
                if (!TextUtils.equals(str, X)) {
                    if (TextUtils.equals("None", str)) {
                        mu8.q3();
                    } else {
                        frc.c.b(str);
                    }
                    mu8.reset();
                } else if (L1 && !mu8.L1()) {
                    mu8.F2();
                }
            } else if (!TextUtils.isEmpty(X)) {
                pqc pqc = frc.c;
                int e = pqc.e(pqc.h);
                boolean isEmpty2 = TextUtils.isEmpty(pqc.h);
                NvsThemeHelper nvsThemeHelper = pqc.c;
                if (isEmpty2) {
                    nvsThemeHelper.changeMusic(nvsThemeHelper.getCurrentThemeName(), 0, -1, -1);
                } else {
                    nvsThemeHelper.changeMusic(pqc.h, e, -1, -1);
                }
                StringBuilder a2 = be8.a("removeThemeMusic type = ", e, ",  force = false,  mCurMusicId = ");
                a2.append(pqc.h);
                a2.append(",  getCurrentThemeName = ");
                a2.append(nvsThemeHelper.getCurrentThemeName());
                kg8.e("MeicamThemeHelper", a2.toString(), null);
                pqc.h = null;
                mu8.u2();
            }
        }
        if (j()) {
            kim.g(com.oplus.gallery.videoeditorpage.R$string.videoeditor_source_cancel_download);
        }
        com.oplus.gallery.videoeditorpage.memories.resource.manager.a t = com.oplus.gallery.videoeditorpage.memories.resource.manager.a.t();
        t.a();
        t.c();
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final te6 g() {
        vm6 vm6 = new vm6(this.f1891a, this.b, this);
        vm6.h = this;
        return vm6;
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final void h() {
        kpa kpa = this.c;
        if (kpa != null) {
            String X = ((mu8) kpa).X();
            StringBuilder sb = new StringBuilder("done mPrevMusic = ");
            String str = this.n;
            ydo.a(sb, str, ", curMusic = ", X, ", mMusic = ");
            sb.append(muc.p.k);
            kg8.e("EditorMusicState", sb.toString(), null);
            if (!TextUtils.equals(str, X)) {
                muc.p.k = X;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final int i() {
        return com.oplus.gallery.videoeditorpage.R$string.videoeditor_editor_music_download_fail;
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final boolean j() {
        int i;
        ArrayList g = com.oplus.gallery.videoeditorpage.memories.resource.manager.a.t().g();
        if (g == null) {
            i = 0;
        } else {
            i = g.size();
        }
        if (i > 0) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final int m() {
        return com.oplus.gallery.videoeditorpage.R$string.videoeditor_editor_music_download_network_disconnect;
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final void n() {
        if (!NetworkMonitor.d) {
            vm6 vm6 = (vm6) this.d;
            ControlBarView controlBarView = this.b;
            kim.g(com.oplus.gallery.videoeditorpage.R$string.videoeditor_editor_no_network);
            if (controlBarView != null) {
                controlBarView.post(new sye(vm6, 9));
                return;
            }
            return;
        }
        com.oplus.gallery.videoeditorpage.memories.resource.manager.a.t().y(new c(), true, false);
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final void o() {
        com.oplus.gallery.videoeditorpage.memories.resource.manager.a.t().z();
        H();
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
        vm6 vm6 = (vm6) this.d;
        if (vm6 != null && !this.i) {
            com.oplus.gallery.videoeditorpage.memories.resource.manager.a.t().y(new sm6(vm6), true, false);
        }
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final void t() {
        te6 te6 = this.d;
        ((vm6) te6).E();
        this.p.clear();
        com.oplus.gallery.videoeditorpage.memories.resource.manager.a.t().c();
        te6.m();
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final void u() {
        te6 te6 = this.d;
        ((vm6) te6).E();
        this.p.clear();
        com.oplus.gallery.videoeditorpage.memories.resource.manager.a.t().c();
        te6.m();
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final void v() {
        com.oplus.gallery.videoeditorpage.memories.resource.manager.a t = com.oplus.gallery.videoeditorpage.memories.resource.manager.a.t();
        t.a();
        t.c();
        ((vm6) this.d).E();
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final void w(int i, String[] strArr, int[] iArr) {
        super.w(i, strArr, iArr);
        if (i == 100) {
            G();
        }
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final int x() {
        return com.oplus.gallery.videoeditorpage.R$string.videoeditor_video_editor_network_change_tip;
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final int y() {
        return com.oplus.gallery.videoeditorpage.R$string.videoeditor_video_editor_confirm_download_music;
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final int z() {
        return R$string.authorizing_request_network_music;
    }
}
