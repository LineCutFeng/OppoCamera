package com.oplus.gallery.videoeditorpage.video.business.music;

import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.Group;
import androidx.viewbinding.ViewBindings;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.ak2;
import com.oplus.aiunit.vision.bmn;
import com.oplus.aiunit.vision.cfi;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.d6a;
import com.oplus.aiunit.vision.fb1;
import com.oplus.aiunit.vision.gbf;
import com.oplus.aiunit.vision.igm;
import com.oplus.aiunit.vision.k93;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.mpc;
import com.oplus.aiunit.vision.mwl;
import com.oplus.aiunit.vision.nc3;
import com.oplus.aiunit.vision.nd8;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.ref;
import com.oplus.aiunit.vision.t3a;
import com.oplus.aiunit.vision.u3a;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.abilities.editengine.interfaces.ScrollMode;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import com.oplus.gallery.videoeditorpage.databinding.VideoeditorSongSubmenuLayoutBinding;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorEffectTrackUIController;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import com.oplus.gallery.videoeditorpage.widget.CenteredHorizontalScrollView;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.LongRange;

/* compiled from: EditorSongUIController.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/music/EditorSongUIController;", "Lcom/oplus/gallery/videoeditorpage/video/business/base/EditorEffectTrackUIController;", com.baidu.mapauto.auth.net.a.b, "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nEditorSongUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorSongUIController.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/EditorSongUIController\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,497:1\n288#2,2:498\n46#3,3:500\n*S KotlinDebug\n*F\n+ 1 EditorSongUIController.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/EditorSongUIController\n*L\n448#1:498,2\n451#1:500,3\n*E\n"})
/* loaded from: classes11.dex */
public final class EditorSongUIController extends EditorEffectTrackUIController {
    public final a T;
    public a U;
    public VideoeditorSongSubmenuLayoutBinding V;

    /* compiled from: EditorSongUIController.kt */
    /* loaded from: classes11.dex */
    public interface a {
        void e(t3a t3a);

        void o();

        void r(d6a d6a);

        void x(t3a t3a);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditorSongUIController(Context context, EditorControlView editorControlView, a aVar, EditorEffectTrackUIController.a aVar2, igm igm) {
        super(context, editorControlView, aVar, aVar2, igm, true);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editorControlView, "rootView");
        Intrinsics.checkNotNullParameter(aVar, "state");
        this.T = aVar;
    }

    private final void w0() {
        COUITextView cOUITextView;
        COUITextView cOUITextView2;
        COUITextView cOUITextView3;
        COUITextView cOUITextView4;
        COUITextView cOUITextView5;
        COUITextView cOUITextView6;
        COUITextView cOUITextView7;
        int S = S();
        VideoeditorSongSubmenuLayoutBinding videoeditorSongSubmenuLayoutBinding = this.V;
        if (!(videoeditorSongSubmenuLayoutBinding == null || (cOUITextView7 = videoeditorSongSubmenuLayoutBinding.d) == null)) {
            bmn.a(S, cOUITextView7);
        }
        VideoeditorSongSubmenuLayoutBinding videoeditorSongSubmenuLayoutBinding2 = this.V;
        if (!(videoeditorSongSubmenuLayoutBinding2 == null || (cOUITextView6 = videoeditorSongSubmenuLayoutBinding2.g) == null)) {
            bmn.a(S, cOUITextView6);
        }
        VideoeditorSongSubmenuLayoutBinding videoeditorSongSubmenuLayoutBinding3 = this.V;
        if (!(videoeditorSongSubmenuLayoutBinding3 == null || (cOUITextView5 = videoeditorSongSubmenuLayoutBinding3.f) == null)) {
            bmn.a(S, cOUITextView5);
        }
        VideoeditorSongSubmenuLayoutBinding videoeditorSongSubmenuLayoutBinding4 = this.V;
        if (!(videoeditorSongSubmenuLayoutBinding4 == null || (cOUITextView4 = videoeditorSongSubmenuLayoutBinding4.e) == null)) {
            bmn.a(S, cOUITextView4);
        }
        VideoeditorSongSubmenuLayoutBinding videoeditorSongSubmenuLayoutBinding5 = this.V;
        if (!(videoeditorSongSubmenuLayoutBinding5 == null || (cOUITextView3 = videoeditorSongSubmenuLayoutBinding5.c) == null)) {
            bmn.a(S, cOUITextView3);
        }
        VideoeditorSongSubmenuLayoutBinding videoeditorSongSubmenuLayoutBinding6 = this.V;
        if (!(videoeditorSongSubmenuLayoutBinding6 == null || (cOUITextView2 = videoeditorSongSubmenuLayoutBinding6.h) == null)) {
            bmn.a(S, cOUITextView2);
        }
        VideoeditorSongSubmenuLayoutBinding videoeditorSongSubmenuLayoutBinding7 = this.V;
        if (videoeditorSongSubmenuLayoutBinding7 != null && (cOUITextView = videoeditorSongSubmenuLayoutBinding7.i) != null) {
            bmn.a(S, cOUITextView);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorEffectTrackUIController, com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.aiunit.vision.ebe
    public final void A(int i, ScrollMode scrollMode, boolean z) {
        Intrinsics.checkNotNullParameter(scrollMode, RequestParamConstant.RSP_KEY_MODE);
        super.A(i, scrollMode, z);
        y0();
        B0();
    }

    public final void A0() {
        boolean z;
        if (this.l.getAlpha() == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.l.setAlpha(1.0f);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:101:0x020a  */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x021b  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00e3  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00ec  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x018b  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x01be  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x01d7  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x01e5  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x01fb  */
    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorEffectTrackUIController, com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.aiunit.vision.e6a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void B(com.oplus.gallery.videoeditorpage.video.business.track.view.ClipViewWrapper r29, long r30, long r32, boolean r34) {
        /*
        // Method dump skipped, instructions count: 582
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.music.EditorSongUIController.B(com.oplus.gallery.videoeditorpage.video.business.track.view.ClipViewWrapper, long, long, boolean):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0044, code lost:
        if (r0 != true) goto L_0x0047;
     */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x003b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void B0() {
        /*
            r6 = this;
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip r0 = r6.C
            r1 = 1
            if (r0 == 0) goto L_0x0006
            goto L_0x0048
        L_0x0006:
            com.oplus.gallery.videoeditorpage.video.business.music.a r0 = r6.T
            com.oplus.aiunit.vision.ipa r2 = r0.G0()
            r3 = 0
            if (r2 == 0) goto L_0x0047
            com.oplus.aiunit.vision.brc r2 = (com.oplus.aiunit.vision.brc) r2
            int r4 = r2.g
            if (r4 != r1) goto L_0x0017
            r5 = r1
            goto L_0x0018
        L_0x0017:
            r5 = r3
        L_0x0018:
            if (r5 == 0) goto L_0x0036
            kotlin.Lazy r0 = r0.z
            java.lang.Object r0 = r0.getValue()
            androidx.collection.ArrayMap r0 = (androidx.collection.ArrayMap) r0
            java.lang.String r2 = r2.k
            java.lang.Object r0 = r0.get(r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L_0x0031
            boolean r0 = r0.booleanValue()
            goto L_0x0032
        L_0x0031:
            r0 = r3
        L_0x0032:
            if (r0 == 0) goto L_0x0036
            r0 = r1
            goto L_0x0037
        L_0x0036:
            r0 = r3
        L_0x0037:
            if (r4 != 0) goto L_0x003b
            r2 = r1
            goto L_0x003c
        L_0x003b:
            r2 = r3
        L_0x003c:
            if (r0 != 0) goto L_0x0043
            if (r2 == 0) goto L_0x0041
            goto L_0x0043
        L_0x0041:
            r0 = r3
            goto L_0x0044
        L_0x0043:
            r0 = r1
        L_0x0044:
            if (r0 != r1) goto L_0x0047
            goto L_0x0048
        L_0x0047:
            r1 = r3
        L_0x0048:
            java.lang.String r0 = "[updateVolumeBtnStatus],enabled= "
            java.lang.String r2 = "EditorSongUIController"
            r3 = 3
            com.oplus.aiunit.vision.u4c.a(r0, r1, r2, r3)
            com.oplus.gallery.videoeditorpage.databinding.VideoeditorSongSubmenuLayoutBinding r6 = r6.V
            if (r6 == 0) goto L_0x0057
            com.coui.appcompat.textview.COUITextView r6 = r6.f
            goto L_0x0058
        L_0x0057:
            r6 = 0
        L_0x0058:
            if (r6 != 0) goto L_0x005b
            goto L_0x005e
        L_0x005b:
            r6.setEnabled(r1)
        L_0x005e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.music.EditorSongUIController.B0():void");
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorEffectTrackUIController, com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController, com.oplus.aiunit.vision.h9a
    public final int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (kw6.t(bVar)) {
            return R$layout.videoeditor_song_submenu_layout_landscape;
        }
        return R$layout.videoeditor_song_submenu_layout;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorEffectTrackUIController, com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void O() {
        super.O();
        View findViewById = this.i.findViewById(R$id.song_menu_root);
        int i = R$id.clip_select_grounp;
        Group group = (Group) ViewBindings.findChildViewById(findViewById, i);
        if (group != null) {
            i = R$id.song_menu_beat;
            COUITextView cOUITextView = (COUITextView) ViewBindings.findChildViewById(findViewById, i);
            if (cOUITextView != null) {
                i = R$id.song_menu_cut;
                COUITextView cOUITextView2 = (COUITextView) ViewBindings.findChildViewById(findViewById, i);
                if (cOUITextView2 != null) {
                    i = R$id.song_menu_fade;
                    COUITextView cOUITextView3 = (COUITextView) ViewBindings.findChildViewById(findViewById, i);
                    if (cOUITextView3 != null) {
                        CenteredHorizontalScrollView centeredHorizontalScrollView = (CenteredHorizontalScrollView) findViewById;
                        int i2 = R$id.song_menu_volume;
                        COUITextView cOUITextView4 = (COUITextView) ViewBindings.findChildViewById(findViewById, i2);
                        if (cOUITextView4 != null) {
                            i2 = R$id.sub_menu_add_tv;
                            COUITextView cOUITextView5 = (COUITextView) ViewBindings.findChildViewById(findViewById, i2);
                            if (cOUITextView5 != null) {
                                i2 = R$id.sub_menu_copy_tv;
                                COUITextView cOUITextView6 = (COUITextView) ViewBindings.findChildViewById(findViewById, i2);
                                if (cOUITextView6 != null) {
                                    i2 = R$id.sub_menu_delete_tv;
                                    COUITextView cOUITextView7 = (COUITextView) ViewBindings.findChildViewById(findViewById, i2);
                                    if (cOUITextView7 != null) {
                                        this.V = new VideoeditorSongSubmenuLayoutBinding(centeredHorizontalScrollView, group, cOUITextView, cOUITextView2, cOUITextView3, cOUITextView4, cOUITextView5, cOUITextView6, cOUITextView7);
                                        if (centeredHorizontalScrollView != null) {
                                            centeredHorizontalScrollView.getViewTreeObserver().addOnGlobalLayoutListener(new k93(centeredHorizontalScrollView));
                                        }
                                        VideoeditorSongSubmenuLayoutBinding videoeditorSongSubmenuLayoutBinding = this.V;
                                        if (videoeditorSongSubmenuLayoutBinding != null) {
                                            videoeditorSongSubmenuLayoutBinding.f.setOnClickListener(new ak2(this, 3));
                                            videoeditorSongSubmenuLayoutBinding.e.setOnClickListener(new mwl(this, 3));
                                            videoeditorSongSubmenuLayoutBinding.d.setOnClickListener(new gbf(this, 3));
                                            videoeditorSongSubmenuLayoutBinding.c.setOnClickListener(new ref(this, 3));
                                        }
                                        A0();
                                        w0();
                                        return;
                                    }
                                }
                            }
                        }
                        i = i2;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(findViewById.getResources().getResourceName(i)));
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorEffectTrackUIController, com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final int Q() {
        return R$id.sub_menu_container;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorEffectTrackUIController, com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i, pd6 pd6) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        super.b0(baseActivity, i, pd6);
        w0();
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void g0(ITimeline iTimeline) {
        Intrinsics.checkNotNullParameter(iTimeline, "timeline");
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.aiunit.vision.ebe
    public final void h(ScrollMode scrollMode) {
        Intrinsics.checkNotNullParameter(scrollMode, RequestParamConstant.RSP_KEY_MODE);
        Intrinsics.checkNotNullParameter(scrollMode, RequestParamConstant.RSP_KEY_MODE);
        kg8.b("EditorSongUIController", 3, "[onScrollEnd]," + scrollMode);
        y0();
        B0();
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorEffectTrackUIController
    public final void o0() {
        kg8.b("EditorSongUIController", 3, "[hideMenuAnim]");
        VideoeditorSongSubmenuLayoutBinding videoeditorSongSubmenuLayoutBinding = this.V;
        if (videoeditorSongSubmenuLayoutBinding != null) {
            int i = 8;
            videoeditorSongSubmenuLayoutBinding.b.setVisibility(8);
            videoeditorSongSubmenuLayoutBinding.f.setText(R$string.videoeditor_str_resource_volume);
            if (!this.T.a0().isEmpty()) {
                i = 0;
            }
            videoeditorSongSubmenuLayoutBinding.g.setVisibility(i);
        }
        B0();
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorEffectTrackUIController
    public final void s0() {
        kg8.b("EditorSongUIController", 3, "[showMenuAnim]");
        y0();
        B0();
        VideoeditorSongSubmenuLayoutBinding videoeditorSongSubmenuLayoutBinding = this.V;
        if (videoeditorSongSubmenuLayoutBinding != null) {
            videoeditorSongSubmenuLayoutBinding.b.setVisibility(0);
            videoeditorSongSubmenuLayoutBinding.g.setVisibility(8);
            videoeditorSongSubmenuLayoutBinding.f.setText(R$string.videoeditor_volume);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.aiunit.vision.e6a
    public final nc3 v(int i, int i2, int i3, int i4, long j, nc3 nc3) {
        d6a d6a;
        boolean z;
        t3a t3a;
        MeicamTimeline meicamTimeline;
        u3a audioTrack;
        kg8.b("EditorSongUIController", 3, "onClipIndexChanged");
        if (nc3 == null || !((z = (d6a = nc3.i) instanceof t3a))) {
            return null;
        }
        if (z) {
            t3a = (t3a) d6a;
        } else {
            t3a = null;
        }
        if (t3a == null) {
            return null;
        }
        long R0 = t3a.R0();
        long g0 = t3a.g0();
        ch6 ch6 = this.T.f;
        if (ch6 != null) {
            meicamTimeline = ch6.t();
        } else {
            meicamTimeline = null;
        }
        if (meicamTimeline == null || (audioTrack = meicamTimeline.getAudioTrack(i - 1)) == null) {
            return null;
        }
        if (!audioTrack.r3(i3, true)) {
            kg8.l("EditorSongUIController", 3, cfi.a("onClipIndexChanged: remove old clip failed!   TrackIndex:", i, "  clipIndex: ", i3), null);
        }
        int i5 = i2 - i;
        for (int i6 = 0; i6 < i5; i6++) {
            if (meicamTimeline.getAudioTrack((i + i6) - 1) == null) {
                meicamTimeline.appendAudioTrack();
            }
        }
        int i7 = i2 - 1;
        u3a audioTrack2 = meicamTimeline.getAudioTrack(i7);
        if (audioTrack2 == null) {
            audioTrack2 = meicamTimeline.appendAudioTrack();
        }
        fb1 fb1 = new fb1(t3a.s(), t3a.E());
        fb1.f4061a = t3a.getFilePath();
        fb1.b = t3a.I0();
        fb1.c = t3a.getMusicId();
        fb1.g = t3a.c();
        fb1.d = j;
        mpc L1 = audioTrack2.L1(fb1);
        if (L1 == null) {
            return null;
        }
        L1.u(R0);
        L1.i(g0);
        L1.k = i7;
        L1.k(t3a.m());
        L1.a1(t3a.V().a(), t3a.V().b());
        L1.j = t3a.n();
        L1.c1(t3a);
        L1.l(t3a.t(), t3a.l0());
        L1.d1(t3a);
        L1.b1(t3a);
        L1.o = t3a.a0();
        L1.p = t3a.o();
        if (Intrinsics.areEqual(t3a, this.C)) {
            this.C = L1;
        }
        if (t3a.N("category_id") == null) {
            nc3.h = 3;
        }
        nc3.f7530a = i2;
        nc3.k(L1);
        nc3.b = L1.J0();
        y0();
        n0();
        meicamTimeline.removeEmptyAudioTrack();
        return nc3;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorEffectTrackUIController, com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.aiunit.vision.rae
    public final boolean x() {
        B0();
        super.x();
        return true;
    }

    public final void y0() {
        COUITextView cOUITextView;
        a aVar = this.T;
        if (aVar.f.t() == null) {
            kg8.b("EditorSongUIController", 3, "[checkCutBtnEnable],currentTimeline is null");
            return;
        }
        t3a z0 = z0();
        if (z0 == null) {
            kg8.b("EditorSongUIController", 3, "[checkCutBtnEnable],audioClip is null");
            return;
        }
        kg8.b("EditorSongUIController", 3, "[checkCutBtnEnable],audioClip= " + z0 + " , outPoint= $" + z0.getOutPoint() + ' ');
        long B = aVar.f.B();
        LongRange longRange = new LongRange(z0.getInPoint() + 100000, z0.getOutPoint() - 100000);
        boolean contains = longRange.contains(B);
        kg8.b("EditorSongUIController", 3, "[checkCutBtnEnable],range= " + longRange + ", current= " + B + ",enabled= " + contains);
        VideoeditorSongSubmenuLayoutBinding videoeditorSongSubmenuLayoutBinding = this.V;
        if (videoeditorSongSubmenuLayoutBinding != null) {
            cOUITextView = videoeditorSongSubmenuLayoutBinding.d;
        } else {
            cOUITextView = null;
        }
        if (cOUITextView != null) {
            cOUITextView.setEnabled(contains);
        }
    }

    public final t3a z0() {
        t3a t3a;
        u3a audioTrack;
        List<t3a> s;
        Object obj;
        boolean z;
        kg8.b("EditorSongUIController", 3, "[getSelectedIAudioClip]");
        IBaseClip iBaseClip = this.C;
        if (iBaseClip == null) {
            return null;
        }
        MeicamTimeline t = this.T.f.t();
        if (t == null || (audioTrack = t.getAudioTrack(iBaseClip.getTrackIndex())) == null || (s = audioTrack.s()) == null) {
            t3a = null;
        } else {
            Iterator<T> it = s.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((t3a) obj).getInPoint() == iBaseClip.getInPoint()) {
                    z = true;
                    continue;
                } else {
                    z = false;
                    continue;
                }
                if (z) {
                    break;
                }
            }
            t3a = (t3a) obj;
        }
        String str = "[getSelectedIAudioClip] selectAudioClip=" + t3a;
        if (t3a == null) {
            nd8.a("getOrLog: ", str, " is null.", "EditorSongUIController", null);
        }
        return t3a;
    }
}
