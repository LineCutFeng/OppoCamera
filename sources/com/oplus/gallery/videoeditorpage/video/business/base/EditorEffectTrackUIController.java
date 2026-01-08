package com.oplus.gallery.videoeditorpage.video.business.base;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.al2;
import com.oplus.aiunit.vision.an3;
import com.oplus.aiunit.vision.bmn;
import com.oplus.aiunit.vision.by6;
import com.oplus.aiunit.vision.ee6;
import com.oplus.aiunit.vision.fy6;
import com.oplus.aiunit.vision.gq;
import com.oplus.aiunit.vision.igm;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nc3;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.sg6;
import com.oplus.aiunit.vision.u61;
import com.oplus.aiunit.vision.vp1;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.abilities.editengine.interfaces.ScrollMode;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip;
import com.oplus.gallery.videoeditorpage.video.business.track.config.EditorTrackScene;
import com.oplus.gallery.videoeditorpage.video.business.track.view.ClipSelectType;
import com.oplus.gallery.videoeditorpage.video.business.track.view.ClipViewWrapper;
import com.oplus.gallery.videoeditorpage.video.business.track.view.TrackLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditorEffectTrackUIController.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/base/EditorEffectTrackUIController;", "Lcom/oplus/gallery/videoeditorpage/video/business/base/EditorTrackBaseUIController;", "", com.baidu.mapauto.auth.net.a.b, "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nEditorEffectTrackUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorEffectTrackUIController.kt\ncom/oplus/gallery/videoeditorpage/video/business/base/EditorEffectTrackUIController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,650:1\n1#2:651\n215#3,2:652\n46#4,3:654\n46#4,3:657\n46#4,3:660\n46#4,3:663\n46#4,3:666\n46#4,3:669\n46#4,3:674\n46#4,3:677\n1855#5,2:672\n*S KotlinDebug\n*F\n+ 1 EditorEffectTrackUIController.kt\ncom/oplus/gallery/videoeditorpage/video/business/base/EditorEffectTrackUIController\n*L\n155#1:652,2\n219#1:654,3\n271#1:657,3\n285#1:660,3\n299#1:663,3\n328#1:666,3\n332#1:669,3\n388#1:674,3\n531#1:677,3\n365#1:672,2\n*E\n"})
/* loaded from: classes11.dex */
public class EditorEffectTrackUIController extends EditorTrackBaseUIController<Object> {
    public final a A;
    public final boolean B;
    public IBaseClip C;
    public COUITextView D;
    public COUITextView E;
    public COUITextView F;
    public COUITextView G;
    public boolean H;
    public boolean O;
    public boolean P = true;
    public final HashMap<View, Function0<Unit>> Q = new HashMap<>();
    public int R = -2;
    public ArrayList S = new ArrayList();
    public final c<?> z;

    /* compiled from: EditorEffectTrackUIController.kt */
    /* loaded from: classes11.dex */
    public interface a {
        void G();

        void I();

        void b();

        void h();

        void u();
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditorEffectTrackUIController(Context context, ViewGroup viewGroup, c<?> cVar, a aVar, igm igm, boolean z) {
        super(context, viewGroup, cVar, igm);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewGroup, "rootView");
        Intrinsics.checkNotNullParameter(cVar, "state");
        this.z = cVar;
        this.A = aVar;
        this.B = z;
    }

    public static void x0(COUITextView cOUITextView, boolean z) {
        if (cOUITextView == null) {
            kg8.K("EditorEffectTrackUIController", "getOrLog: [updateSubMenuStatus] view is null.", null);
            cOUITextView = null;
        }
        if (cOUITextView != null) {
            cOUITextView.setEnabled(z);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.aiunit.vision.ebe
    public void A(int i, ScrollMode scrollMode, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(scrollMode, RequestParamConstant.RSP_KEY_MODE);
        super.A(i, scrollMode, z);
        if (scrollMode == ScrollMode.SCALE || scrollMode == ScrollMode.SMOOTH) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean p0 = p0();
        c<?> cVar = this.z;
        if (p0 && z2) {
            igm igm = this.w;
            if (igm == null) {
                kg8.K("EditorEffectTrackUIController", "getOrLog: [onScrolling] timelineViewModel is null.", null);
                igm = null;
            }
            if (igm != null) {
                igm.I(cVar.f.B(), ClipSelectType.WEAK, true);
            }
            v0(cVar.f.B());
        } else if (z2) {
            q0(cVar.f.B(), true, false);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.aiunit.vision.e6a
    public void B(ClipViewWrapper clipViewWrapper, long j, long j2, boolean z) {
        Intrinsics.checkNotNullParameter(clipViewWrapper, "clipViewWrapper");
        Intrinsics.checkNotNullParameter(clipViewWrapper, "clipViewWrapper");
        n0();
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController, com.oplus.aiunit.vision.h9a
    public int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        return R$layout.videoeditor_effect_track_submenu_layout;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public void O() {
        super.O();
        c<?> cVar = this.z;
        this.S = fy6.a(cVar.f.C(), cVar.a0());
        this.D = (COUITextView) this.j.findViewById(R$id.sub_menu_copy_tv);
        this.F = (COUITextView) this.j.findViewById(R$id.sub_menu_edit_tv);
        this.E = (COUITextView) this.j.findViewById(R$id.sub_menu_delete_tv);
        this.G = (COUITextView) this.j.findViewById(R$id.sub_menu_add_tv);
        ee6 ee6 = this.e;
        boolean b = fy6.b(ee6.f.B(), this.S);
        this.y = b;
        if (!b && p0()) {
            this.H = true;
        }
        v0(ee6.f.B());
        for (Pair pair : CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(this.F, new d(this)), TuplesKt.to(this.D, new e(this)), TuplesKt.to(this.E, new f(this)), TuplesKt.to(this.G, new g(this))})) {
            COUITextView cOUITextView = (COUITextView) pair.component1();
            Function0 function0 = (Function0) pair.component2();
            if (cOUITextView != null) {
                cOUITextView.setOnClickListener(new an3(function0, 1));
            }
        }
        w0();
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public void P() {
        super.P();
        this.Q.clear();
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public int Q() {
        return R$id.sub_menu_container;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final boolean Z() {
        if (this.H || this.B) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController, com.oplus.aiunit.vision.h9a
    public void b0(BaseActivity baseActivity, int i, pd6 pd6) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        w0();
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void f0(boolean z) {
        super.f0(z);
        this.O = false;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void h0(boolean z) {
        HashMap<View, Function0<Unit>> hashMap;
        super.h0(z);
        HashMap<View, Function0<Unit>> hashMap2 = this.Q;
        igm igm = null;
        if (!hashMap2.isEmpty()) {
            hashMap = hashMap2;
        } else {
            hashMap = null;
        }
        if (hashMap != null) {
            for (Map.Entry<View, Function0<Unit>> entry : hashMap.entrySet()) {
                entry.getValue().invoke();
            }
            Unit unit = Unit.INSTANCE;
        }
        hashMap2.clear();
        this.O = true;
        long B = this.z.f.B();
        vp1.d("updateTimelinePosition: currentPosition ", B, "EditorEffectTrackUIController", 3);
        igm igm2 = this.w;
        if (igm2 == null) {
            kg8.K("EditorEffectTrackUIController", "getOrLog: [updateTimelinePosition] timelineViewModel is null.", null);
        } else {
            igm = igm2;
        }
        if (igm != null) {
            igm.u(B);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.aiunit.vision.e6a
    public final void k(long j) {
        if (this.z.a0().isEmpty()) {
            this.R = -2;
            kg8.b("EditorEffectTrackUIController", 3, "[hideAllMenu]");
            COUITextView cOUITextView = this.F;
            if (cOUITextView != null) {
                cOUITextView.setVisibility(8);
            }
            COUITextView cOUITextView2 = this.D;
            if (cOUITextView2 != null) {
                cOUITextView2.setVisibility(8);
            }
            COUITextView cOUITextView3 = this.E;
            if (cOUITextView3 != null) {
                cOUITextView3.setVisibility(8);
            }
            COUITextView cOUITextView4 = this.G;
            if (cOUITextView4 != null) {
                cOUITextView4.setVisibility(8);
            }
        }
        q0(j, false, false);
        this.P = false;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.aiunit.vision.e6a
    public void l(ClipViewWrapper clipViewWrapper, ClipSelectType clipSelectType) {
        boolean z;
        Boolean bool;
        Intrinsics.checkNotNullParameter(clipSelectType, "selectType");
        super.l(clipViewWrapper, clipSelectType);
        igm igm = null;
        if (clipViewWrapper == null) {
            kg8.l("EditorEffectTrackUIController", 3, "[onClipSelect] clipViewWrapper is null", null);
            return;
        }
        boolean z2 = clipViewWrapper.C;
        a aVar = this.A;
        ee6 ee6 = this.e;
        boolean z3 = true;
        if (z2) {
            if (!ee6.f.J()) {
                COUITextView cOUITextView = this.G;
                if (cOUITextView == null || !cOUITextView.isEnabled()) {
                    z3 = false;
                }
                if (z3) {
                    kg8.b("EditorEffectTrackUIController", 3, "[onClipSelect], onAddClick");
                    if (aVar != null) {
                        aVar.b();
                        return;
                    }
                    return;
                }
            }
            StringBuilder sb = new StringBuilder("[onClipSelect], cant click add track, addTv isEnabled = ");
            COUITextView cOUITextView2 = this.G;
            if (cOUITextView2 != null) {
                bool = Boolean.valueOf(cOUITextView2.isEnabled());
            } else {
                bool = null;
            }
            sb.append(bool);
            kg8.l("EditorEffectTrackUIController", 3, sb.toString(), null);
            return;
        }
        nc3 relativeData = clipViewWrapper.getRelativeData();
        if (clipSelectType == ClipSelectType.STRONG) {
            z = true;
        } else {
            z = false;
        }
        if (relativeData == null) {
            kg8.l("EditorEffectTrackUIController", 3, "[onClipSelect] clip is null", null);
        } else if (!z || !relativeData.f() || !p0()) {
            long B = ee6.f.B();
            long j = relativeData.e;
            if (j > B) {
                B = ((long) 10000) + j;
            } else if (relativeData.b() + j <= B) {
                B = relativeData.c() - ((long) 10000);
            }
            ee6.c.b(B, false);
            if (relativeData.f()) {
                igm igm2 = this.w;
                if (igm2 == null) {
                    kg8.K("EditorEffectTrackUIController", "getOrLog: [onClipSelect] timelineViewModel is null.", null);
                } else {
                    igm = igm2;
                }
                if (igm != null) {
                    igm.D(0, relativeData.e, ClipSelectType.WEAK);
                }
            }
            q0(B, false, false);
            if (!relativeData.f()) {
                EditorTrackScene editorTrackScene = EditorTrackScene.FILTER;
                EditorTrackScene editorTrackScene2 = this.s;
                if (!(editorTrackScene2 == editorTrackScene || editorTrackScene2 == EditorTrackScene.ADJUST)) {
                    z3 = false;
                }
                if (z3 && aVar != null) {
                    aVar.u();
                }
            }
        } else if (aVar != null) {
            aVar.I();
        }
    }

    public final void n0() {
        kg8.b("EditorEffectTrackUIController", 3, "checkCopyBtnEnable");
        c<?> cVar = this.z;
        if (cVar.f.t() == null) {
            kg8.b("EditorEffectTrackUIController", 3, "[checkCopyBtnEnable] engine null");
        } else if (this.C == null) {
            kg8.b("EditorEffectTrackUIController", 3, "[checkCopyBtnEnable] mSelectedFx is null");
        } else {
            by6 F0 = cVar.F0(((EditorEffectTrackUIController) cVar.f3646a).C, cVar.a0());
            if (F0 == null) {
                kg8.l("EditorEffectTrackUIController", 3, "[checkCopyBtnEnable] copyEffectStartEndTime is null", null);
                x0(this.D, false);
                return;
            }
            long j = F0.f2583a;
            long j2 = F0.b;
            if (cVar.f.t() == null) {
                kg8.l("EditorEffectTrackUIController", 3, "checkCopyBtnEnable,engine null", null);
                return;
            }
            StringBuilder a2 = gq.a("doCheckCopyBtnEnable,data start:", j, ",end:");
            a2.append(j2);
            kg8.b("EditorEffectTrackUIController", 3, a2.toString());
            if (j2 - j < 100000) {
                x0(this.D, false);
            } else {
                x0(this.D, true);
            }
        }
    }

    public void o0() {
        kg8.b("EditorEffectTrackUIController", 3, "[hideMenuAnim]");
        t0(this.F, true);
        t0(this.D, true);
        t0(this.E, true);
        if (!this.z.a0().isEmpty()) {
            t0(this.G, false);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.aiunit.vision.ebe
    public final void onBegin() {
        super.onBegin();
        c<?> cVar = this.z;
        this.S = fy6.a(cVar.f.C(), cVar.a0());
    }

    public final boolean p0() {
        EditorTrackScene editorTrackScene = EditorTrackScene.MUSIC;
        EditorTrackScene editorTrackScene2 = this.s;
        if (editorTrackScene2 == editorTrackScene || editorTrackScene2 == EditorTrackScene.CAPTION) {
            return true;
        }
        return false;
    }

    public final void q0(long j, boolean z, boolean z2) {
        c<?> cVar = this.z;
        if (!z) {
            this.S = fy6.a(cVar.f.C(), cVar.a0());
        }
        v0(cVar.f.B());
        igm igm = this.w;
        if (igm == null) {
            kg8.K("EditorEffectTrackUIController", "getOrLog: [processSelectState] timelineViewModel is null.", null);
            igm = null;
        }
        if (igm != null) {
            int r = igm.r(j);
            igm.I(j, ClipSelectType.WEAK, true);
            if (r <= -1) {
                u0(r, z);
            } else if (!this.P || !p0()) {
                r0(r, j, z);
            } else if (Intrinsics.areEqual(this.e.k, "CLIP_STRONG_STATE_FLAG")) {
                r0(r, j, z);
            } else {
                u0(r, z);
            }
        }
    }

    public final void r0(int i, long j, boolean z) {
        boolean z2;
        igm igm;
        if (i != this.R || !z) {
            ee6 ee6 = this.e;
            Intrinsics.checkNotNull(ee6, "null cannot be cast to non-null type com.oplus.gallery.videoeditorpage.video.business.base.EditorEffectTrackState<*>");
            List<IBaseClip> a0 = ((c) ee6).a0();
            if (a0.isEmpty()) {
                kg8.l("EditorEffectTrackUIController", 3, "[selectFx] videoFxs is empty", null);
                return;
            }
            StringBuilder sb = new StringBuilder("[selectFx] selected clip old index = ");
            u61.b(sb, this.R, ", new index = ", i, ", isScrolling = ");
            al2.b(sb, z, "EditorEffectTrackUIController", 3);
            if (i < 0 || i >= a0.size()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                if (ee6 instanceof c) {
                    this.C = a0.get(i);
                }
                n0();
            }
            this.R = i;
            if (!z && (igm = this.w) != null) {
                igm.D(1, j, ClipSelectType.STRONG);
            }
            s0();
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.aiunit.vision.e6a
    public final void s() {
        igm igm = this.w;
        if (igm != null) {
            igm.s = null;
        }
    }

    public void s0() {
        kg8.b("EditorEffectTrackUIController", 3, "[showMenuAnim]");
        t0(this.F, false);
        t0(this.D, false);
        t0(this.E, false);
        t0(this.G, true);
    }

    public final void t0(COUITextView cOUITextView, boolean z) {
        sg6 sg6 = new sg6(cOUITextView, z);
        if (!this.O) {
            this.Q.put(cOUITextView, sg6);
        } else {
            sg6.invoke();
        }
    }

    public final void u0(int i, boolean z) {
        igm igm;
        if (i != this.R || !z) {
            StringBuilder sb = new StringBuilder("[unSelectFx] unSelectFx clip old index = ");
            u61.b(sb, this.R, ", new index = ", i, ", isScrolling = ");
            al2.b(sb, z, "EditorEffectTrackUIController", 3);
            this.R = -1;
            this.C = null;
            if (p0() && (igm = this.w) != null) {
                igm.f(1, -1);
            }
            o0();
        }
    }

    public final void v0(long j) {
        boolean z;
        boolean z2;
        boolean z3;
        igm igm = this.w;
        Boolean bool = null;
        if (igm == null) {
            kg8.K("EditorEffectTrackUIController", "getOrLog: [updateBtnState] timelineViewModel null is null.", null);
            igm = null;
        }
        if (igm != null) {
            int r = igm.r(j);
            c<?> cVar = this.z;
            by6 F0 = cVar.F0(((EditorEffectTrackUIController) cVar.f3646a).C, cVar.a0());
            boolean b = fy6.b(j, this.S);
            this.y = b;
            Boolean valueOf = Boolean.valueOf(b);
            valueOf.booleanValue();
            if (!Boolean.valueOf(p0()).booleanValue()) {
                valueOf = null;
            }
            boolean z4 = true;
            if (valueOf != null) {
                z = valueOf.booleanValue();
            } else {
                z = true;
            }
            Boolean valueOf2 = Boolean.valueOf(z);
            TrackLayout trackLayout = igm.b;
            if (trackLayout != null) {
                trackLayout.g(valueOf2);
            }
            COUITextView cOUITextView = this.G;
            if (cOUITextView != null) {
                if (r <= -1) {
                    Boolean valueOf3 = Boolean.valueOf(this.y);
                    valueOf3.booleanValue();
                    if (Boolean.valueOf(p0()).booleanValue()) {
                        bool = valueOf3;
                    }
                    if (bool != null) {
                        z3 = bool.booleanValue();
                    } else {
                        z3 = true;
                    }
                    if (z3) {
                        z2 = true;
                        cOUITextView.setEnabled(z2);
                    }
                }
                z2 = false;
                cOUITextView.setEnabled(z2);
            }
            COUITextView cOUITextView2 = this.D;
            if (cOUITextView2 != null) {
                if (F0 == null || !F0.a()) {
                    z4 = false;
                }
                cOUITextView2.setEnabled(z4);
            }
        }
    }

    public final void w0() {
        if (this.F == null || this.E == null) {
            kg8.l("EditorEffectTrackUIController", 3, "[updateSecondMenuMargin] editTv = " + this.F + " delTv = " + this.E, null);
            return;
        }
        int S = S();
        COUITextView cOUITextView = this.F;
        if (cOUITextView != null) {
            bmn.a(S, cOUITextView);
        }
        COUITextView cOUITextView2 = this.D;
        if (cOUITextView2 != null) {
            bmn.a(S, cOUITextView2);
        }
        COUITextView cOUITextView3 = this.E;
        if (cOUITextView3 != null) {
            bmn.a(S, cOUITextView3);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.aiunit.vision.rae
    public boolean x() {
        long B = this.z.f.B();
        if (p0()) {
            igm igm = this.w;
            if (igm == null) {
                kg8.K("EditorEffectTrackUIController", "getOrLog: [onBlankAreaClick] timelineViewModel is null.", null);
                igm = null;
            }
            if (igm != null) {
                igm.I(B, ClipSelectType.WEAK, true);
            }
            u0(-1, false);
        } else {
            q0(B, false, false);
        }
        return true;
    }
}
