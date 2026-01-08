package com.oplus.gallery.videoeditorpage.video.business.transition;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModelProvider;
import com.oplus.aiunit.vision.all;
import com.oplus.aiunit.vision.aw6;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.d6a;
import com.oplus.aiunit.vision.du6;
import com.oplus.aiunit.vision.if3;
import com.oplus.aiunit.vision.igm;
import com.oplus.aiunit.vision.ipa;
import com.oplus.aiunit.vision.jge;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nc3;
import com.oplus.aiunit.vision.qng;
import com.oplus.aiunit.vision.qoh;
import com.oplus.aiunit.vision.spa;
import com.oplus.aiunit.vision.vid;
import com.oplus.aiunit.vision.x2k;
import com.oplus.aiunit.vision.x8b;
import com.oplus.aiunit.vision.xmm;
import com.oplus.aiunit.vision.xv6;
import com.oplus.aiunit.vision.yjb;
import com.oplus.aiunit.vision.yv6;
import com.oplus.aiunit.vision.zv6;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.transition.BaseTransition;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.transition.MeicamVideoTransition;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import com.oplus.gallery.videoeditorpage.resource.room.entity.TransitionEntity;
import com.oplus.gallery.videoeditorpage.resource.util.ErrorCode;
import com.oplus.gallery.videoeditorpage.utlis.NetworkPermissionHelper;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.base.PageLevelEnum;
import com.oplus.gallery.videoeditorpage.video.business.output.OperationType;
import com.oplus.gallery.videoeditorpage.video.business.track.config.EditorTrackScene;
import com.oplus.gallery.videoeditorpage.video.business.track.view.ClipViewWrapper;
import com.oplus.gallery.videoeditorpage.video.business.transition.EditorTransitionUIController;
import com.oplus.gallery.videoeditorpage.video.business.transition.TransitionMenuDataAdapter;
import com.oplus.gallery.videoeditorpage.video.business.transition.a;
import com.oplus.gallery.videoeditorpage.video.business.transition.b;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import com.videoeditor.requestconverter.data.Constant;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorTransitionState.java */
/* loaded from: classes11.dex */
public final class b extends du6<EditorTransitionUIController> implements EditorTransitionUIController.b {
    public static final /* synthetic */ int A = 0;
    public int x;
    public boolean y;
    public final EditorTransitionVM w = (EditorTransitionVM) new ViewModelProvider(p0()).get(EditorTransitionVM.class);
    public boolean z = false;

    /* compiled from: EditorTransitionState.java */
    /* loaded from: classes11.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15844a;

        static {
            int[] iArr = new int[ErrorCode.values().length];
            f15844a = iArr;
            try {
                iArr[ErrorCode.NO_NETWORK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15844a[ErrorCode.NO_NETWORK_WHEN_DOWNLOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public b(Context context, EditorControlView editorControlView, int i, boolean z, WeakReference<igm> weakReference) {
        super("EditorTransitionState", context, editorControlView, weakReference);
        this.x = i;
        this.y = z;
        kg8.w("EditorTransitionState", 3, "[constructor] clipIndex = " + this.x + ", isTail = " + this.y + ", transitionIndex = " + b1());
    }

    public static void a1(b bVar, TransitionEntity transitionEntity) {
        EditorTransitionUIController editorTransitionUIController = (EditorTransitionUIController) bVar.f3646a;
        if (transitionEntity == null) {
            editorTransitionUIController.getClass();
            kg8.o("EditorTransitionUIController", "notifyItemChanged. entity is null.", null);
        } else if (editorTransitionUIController.E != null) {
            ArrayList arrayList = editorTransitionUIController.z;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                TransitionEntity transitionEntity2 = (TransitionEntity) arrayList.get(i);
                if (transitionEntity2.getId().equals(transitionEntity.getId())) {
                    transitionEntity2.mergeFrom(transitionEntity);
                    editorTransitionUIController.E.notifyItemChanged(i);
                    return;
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void N() {
        super.N();
        jge jge = this.g;
        if (jge != null) {
            jge.c(false);
        }
        this.c.b(this.f.B(), true);
        this.z = false;
        kg8.b("EditorTransitionState", 3, "clickCancel() ");
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void O() {
        super.O();
        ch6 ch6 = this.f;
        if (ch6.J()) {
            ch6.n0();
        }
        if (this.z) {
            r0(OperationType.TRANSITION_SETTING);
            ch6.O(true);
        }
        kg8.b("EditorTransitionState", 3, "clickDone() ");
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void P() {
        super.P();
        kg8.b("EditorTransitionState", 3, "show()");
        EditorTransitionVM editorTransitionVM = this.w;
        editorTransitionVM.getClass();
        ch6 ch6 = this.f;
        Intrinsics.checkNotNullParameter(ch6, "editorEngine");
        editorTransitionVM.d.init(ch6);
        editorTransitionVM.e.observe(p0(), new qng(this, 1));
        editorTransitionVM.f.observe(p0(), new qoh(this, 1));
        ch6.n0();
        this.z = false;
        if (vid.d()) {
            editorTransitionVM.B(true);
        } else {
            Lazy lazy = NetworkPermissionHelper.f15696a;
            NetworkPermissionHelper.b(this.b, R$string.authorizing_request_network_title, R$string.authorizing_request_network_transition, NetworkPermissionHelper.Scene.TRANSITION_LIST, new x2k(this, 1), new yjb(this, 1), new all(this, 2));
        }
        d1(this.x, this.y);
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final EditorBaseUIController Q() {
        igm igm;
        Context context = this.b;
        EditorControlView editorControlView = this.c;
        int D0 = D0();
        WeakReference<igm> weakReference = this.q;
        if (weakReference == null) {
            igm = null;
        } else {
            igm = weakReference.get();
        }
        EditorTransitionUIController editorTransitionUIController = new EditorTransitionUIController(context, editorControlView, this, D0, igm);
        editorTransitionUIController.D = this;
        return editorTransitionUIController;
    }

    @Override // com.oplus.aiunit.vision.du6, com.oplus.aiunit.vision.ee6
    public final void R() {
        super.R();
        EditorTransitionVM editorTransitionVM = this.w;
        editorTransitionVM.e.removeObserver(new xv6(this, 0));
        editorTransitionVM.f.removeObserver(new yv6(this, 0));
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final EditorTrackScene V() {
        return EditorTrackScene.TRANSITION;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final PageLevelEnum X() {
        return PageLevelEnum.PAGE_LEVEL_SECOND;
    }

    public final int b1() {
        boolean z = this.y;
        int i = this.x;
        if (z) {
            return i;
        }
        return i - 1;
    }

    public final boolean c1(int i, TransitionEntity transitionEntity, boolean z) {
        boolean z2 = false;
        if (O0() == null) {
            kg8.l("EditorTransitionState", 3, "[onIconClick] Can not handle transition", null);
            return false;
        }
        boolean allMatch = O0().e3().stream().filter(new zv6()).allMatch(new aw6(0));
        kg8.w("EditorTransitionState", 3, x8b.a("[onSelectTransitionEntity] isApplyToAll = ", z, ", isAllClipLongEnough = ", allMatch));
        if (allMatch || !z) {
            z2 = true;
        }
        if (!transitionEntity.isNeedDownloadFile()) {
            f1(transitionEntity, O0(), z);
        } else if (!vid.d()) {
            Lazy lazy = NetworkPermissionHelper.f15696a;
            NetworkPermissionHelper.b(this.b, R$string.authorizing_request_network_title, R$string.authorizing_request_network_transition, NetworkPermissionHelper.Scene.TRANSITION_ITEM_DOWNLOAD, new Function0(i, transitionEntity, this, z) { // from class: com.oplus.aiunit.vision.bw6

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ b f2551a;
                public final /* synthetic */ int b;
                public final /* synthetic */ TransitionEntity c;
                public final /* synthetic */ boolean d;

                {
                    this.f2551a = r3;
                    this.b = r1;
                    this.c = r2;
                    this.d = r4;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    b bVar = this.f2551a;
                    bVar.getClass();
                    TransitionEntity transitionEntity2 = this.c;
                    transitionEntity2.setItemStatus(1);
                    TransitionMenuDataAdapter transitionMenuDataAdapter = ((EditorTransitionUIController) bVar.f3646a).E;
                    int i2 = this.b;
                    if (transitionMenuDataAdapter != null) {
                        transitionMenuDataAdapter.notifyItemChanged(i2);
                    }
                    bVar.w.z(transitionEntity2.getId(), new a(i2, transitionEntity2, bVar, this.d));
                    return null;
                }
            }, null, null);
        } else {
            transitionEntity.setItemStatus(1);
            TransitionMenuDataAdapter transitionMenuDataAdapter = ((EditorTransitionUIController) this.f3646a).E;
            if (transitionMenuDataAdapter != null) {
                transitionMenuDataAdapter.notifyItemChanged(i);
            }
            this.w.z(transitionEntity.getId(), new a(i, transitionEntity, this, z));
        }
        return z2;
    }

    public final void d1(int i, boolean z) {
        long j;
        WeakReference<igm> weakReference = this.q;
        if (weakReference == null) {
            kg8.l("EditorTransitionState", 3, "[updateTransition] weakTimelineViewModel is null", null);
            return;
        }
        igm igm = weakReference.get();
        if (igm == null) {
            kg8.l("EditorTransitionState", 3, "[updateTransition] timelineViewModel is null", null);
            return;
        }
        this.f.n0();
        this.x = i;
        this.y = z;
        kg8.w("EditorTransitionState", 3, "[updateTransition] index = " + i + ", isTail = " + z + ", transitionIndex = " + b1());
        nc3 k = igm.k(0, this.x);
        if (k == null) {
            kg8.l("EditorTransitionState", 3, "[updateTransition] clipModel is null", null);
            return;
        }
        e1();
        long c = xmm.c(1);
        if (this.y) {
            j = k.h() - c;
        } else {
            j = k.e + c;
        }
        igm.u = true;
        igm.b.c.f((int) xmm.f(j));
        s0(j, false);
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e1() {
        /*
            r5 = this;
            r0 = 0
            r1 = 0
            r2 = 3
            java.lang.String r3 = "EditorTransitionState"
            com.oplus.aiunit.vision.ch6 r4 = r5.f
            if (r4 != 0) goto L_0x000f
            java.lang.String r4 = "engine is null"
            com.oplus.aiunit.vision.kg8.l(r3, r2, r4, r0)
            goto L_0x0036
        L_0x000f:
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline r4 = r4.t()
            if (r4 != 0) goto L_0x001b
            java.lang.String r4 = "timeline is null"
            com.oplus.aiunit.vision.kg8.l(r3, r2, r4, r0)
            goto L_0x0036
        L_0x001b:
            com.oplus.aiunit.vision.spa r4 = r4.getVideoTrack(r1)
            if (r4 != 0) goto L_0x0027
            java.lang.String r4 = "video track is null"
            com.oplus.aiunit.vision.kg8.l(r3, r2, r4, r0)
            goto L_0x0036
        L_0x0027:
            int r0 = r5.b1()
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.transition.BaseTransition r0 = r4.t0(r0)
            if (r0 == 0) goto L_0x0036
            java.lang.String r0 = r0.getName()
            goto L_0x0038
        L_0x0036:
            java.lang.String r0 = ""
        L_0x0038:
            T extends com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController r5 = r5.f3646a
            com.oplus.gallery.videoeditorpage.video.business.transition.EditorTransitionUIController r5 = (com.oplus.gallery.videoeditorpage.video.business.transition.EditorTransitionUIController) r5
            java.util.ArrayList r2 = r5.z
            if (r2 == 0) goto L_0x005c
            r3 = r1
        L_0x0041:
            int r4 = r2.size()
            if (r3 >= r4) goto L_0x005c
            java.lang.Object r4 = r2.get(r3)
            com.oplus.gallery.videoeditorpage.resource.room.entity.TransitionEntity r4 = (com.oplus.gallery.videoeditorpage.resource.room.entity.TransitionEntity) r4
            java.lang.String r4 = r4.getResourceId()
            boolean r4 = android.text.TextUtils.equals(r4, r0)
            if (r4 == 0) goto L_0x0059
            r1 = r3
            goto L_0x005c
        L_0x0059:
            int r3 = r3 + 1
            goto L_0x0041
        L_0x005c:
            int r0 = r5.C
            if (r0 == r1) goto L_0x0063
            r5.n0(r1)
        L_0x0063:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.transition.b.e1():void");
    }

    public final void f1(@NonNull TransitionEntity transitionEntity, @NonNull spa spa, boolean z) {
        boolean z2;
        d6a d6a;
        if (z) {
            int transitionCount = spa.getTransitionCount();
            z2 = false;
            for (int i = 0; i < transitionCount; i++) {
                if (i == b1()) {
                    z2 = g1(transitionEntity, i, spa);
                } else {
                    g1(transitionEntity, i, spa);
                }
            }
        } else {
            z2 = g1(transitionEntity, b1(), spa);
        }
        if (z2) {
            d6a O3 = spa.O3(b1());
            int b1 = b1() + 1;
            if (b1 < spa.u2()) {
                d6a = spa.O3(b1);
            } else {
                d6a = null;
            }
            if (L0() == null) {
                kg8.j(3, "EditorTransitionState", "[playTransitionBetween] timeline is null");
            } else {
                long outPoint = O3.getOutPoint();
                long inPoint = O3.getInPoint();
                long j = outPoint - Constant.MIN_CLIP_DURATION;
                long j2 = outPoint + Constant.MIN_CLIP_DURATION + 110000;
                if (j < 0) {
                    j = 0;
                }
                if (j >= inPoint) {
                    inPoint = j;
                }
                if (d6a != null) {
                    long outPoint2 = d6a.getOutPoint();
                    if (j2 > outPoint2) {
                        j2 = outPoint2;
                    }
                }
                if (j2 > L0().getDuration()) {
                    j2 = L0().getDuration();
                }
                this.f.m0(inPoint, j2);
            }
        }
        this.z = true;
    }

    public final boolean g1(@NonNull TransitionEntity transitionEntity, int i, @NonNull spa spa) {
        boolean z;
        boolean z2;
        MeicamVideoTransition meicamVideoTransition;
        int i2 = i + 1;
        if (i2 >= spa.u2()) {
            kg8.l("EditorTransitionState", 3, "[updateTransition] nextClipIndex is out of range", null);
            return false;
        }
        d6a O3 = spa.O3(i);
        d6a O32 = spa.O3(i2);
        if (O3 == null || O32 == null) {
            kg8.l("EditorTransitionState", 3, "[updateTransition] clip is null", null);
            return false;
        }
        if (O3.getDuration() < 1000000) {
            z = true;
        } else {
            z = false;
        }
        if (O32.getDuration() < 1000000) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z || z2) {
            kg8.G(3, "EditorTransitionState", x8b.a("[updateTransition] clip is out if time. clipIsOutOfTime = ", z, ", nextClipIsOutOfTime = ", z2));
            return false;
        }
        String resourceId = transitionEntity.getResourceId();
        if (resourceId.isEmpty()) {
            spa.I6(i, null);
        } else {
            BaseTransition baseTransition = this.f.F().b.get(resourceId);
            if (baseTransition == null) {
                meicamVideoTransition = null;
            } else {
                meicamVideoTransition = ((MeicamVideoTransition) baseTransition).clone();
            }
            if (meicamVideoTransition == null) {
                kg8.l("EditorTransitionState", 3, if3.a("[updateTransition] transition ", resourceId, " is not exist"), null);
                return false;
            }
            spa.I6(i, meicamVideoTransition);
        }
        WeakReference<igm> weakReference = this.q;
        if (!(weakReference == null || weakReference.get() == null)) {
            nc3 Z0 = Z0((ipa) O3, i);
            igm igm = weakReference.get();
            if (Z0 == null) {
                igm.getClass();
            } else {
                ClipViewWrapper p = igm.p(Z0);
                if (p != null) {
                    p.c();
                }
            }
            nc3 Z02 = Z0((ipa) O32, i2);
            igm igm2 = weakReference.get();
            if (Z02 == null) {
                igm2.getClass();
            } else {
                ClipViewWrapper p2 = igm2.p(Z02);
                if (p2 != null) {
                    p2.c();
                }
            }
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void h0(ITimeline iTimeline, boolean z) {
        super.h0(iTimeline, z);
        e1();
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void q0(boolean z) {
        super.q0(z);
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final boolean u0() {
        return false;
    }
}
