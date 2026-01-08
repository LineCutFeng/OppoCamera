package com.oplus.aiunit.vision;

import android.app.Dialog;
import android.content.Context;
import android.graphics.PointF;
import android.os.HandlerThread;
import com.oplus.aiunit.vision.rg6;
import com.oplus.gallery.addon.os.VibratorUtils;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.MeicamCaption;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.base.PageLevelEnum;
import com.oplus.gallery.videoeditorpage.video.business.caption.CaptionDialogState;
import com.oplus.gallery.videoeditorpage.video.business.caption.CaptionInputDialogFragment;
import com.oplus.gallery.videoeditorpage.video.business.caption.EditorCaptionUIController;
import com.oplus.gallery.videoeditorpage.video.business.caption.widget.EditTextPreviewView;
import com.oplus.gallery.videoeditorpage.video.business.output.OperationType;
import com.oplus.gallery.videoeditorpage.video.business.preview.EditorPreviewView;
import com.oplus.gallery.videoeditorpage.video.business.track.config.EditorTrackScene;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditorCaptionState.kt */
@SourceDebugExtension({"SMAP\nEditorCaptionState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorCaptionState.kt\ncom/oplus/gallery/videoeditorpage/video/business/caption/EditorCaptionState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,786:1\n1#2:787\n766#3:788\n857#3,2:789\n1045#3:791\n1549#3:792\n1620#3,3:793\n1549#3:796\n1620#3,3:797\n1855#3:800\n1855#3,2:801\n1856#3:803\n*S KotlinDebug\n*F\n+ 1 EditorCaptionState.kt\ncom/oplus/gallery/videoeditorpage/video/business/caption/EditorCaptionState\n*L\n303#1:788\n303#1:789,2\n304#1:791\n630#1:792\n630#1:793,3\n635#1:796\n635#1:797,3\n680#1:800\n686#1:801,2\n680#1:803\n*E\n"})
/* loaded from: classes11.dex */
public final class pf6 extends com.oplus.gallery.videoeditorpage.video.business.base.c<EditorCaptionUIController> implements ena, EditorPreviewView.e, EditTextPreviewView.a {
    public static final /* synthetic */ int F = 0;
    public boolean A;
    public boolean B;
    public ys6 C;
    public boolean D;
    public boolean E;
    public final EditorPreviewView y;
    public BaseCaption z;

    /* compiled from: EditorCaptionState.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function1<BaseCaption, Unit> {
        final /* synthetic */ pf6 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(pf6 pf6) {
            super(1);
            this.this$0 = pf6;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(BaseCaption baseCaption) {
            invoke(baseCaption);
            return Unit.INSTANCE;
        }

        public final void invoke(BaseCaption baseCaption) {
            pf6 pf6 = this.this$0;
            int i = pf6.F;
            pf6.m1(baseCaption);
            this.this$0.z = baseCaption;
        }
    }

    /* compiled from: Comparisons.kt */
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 EditorCaptionState.kt\ncom/oplus/gallery/videoeditorpage/video/business/caption/EditorCaptionState\n*L\n1#1,328:1\n304#2:329\n*E\n"})
    /* loaded from: classes11.dex */
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((BaseCaption) t).getInTime()), Long.valueOf(((BaseCaption) t2).getInTime()));
        }
    }

    /* compiled from: EditorCaptionState.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "editPageState is null, cannot exit edit page";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pf6(Context context, EditorControlView editorControlView, EditorPreviewView editorPreviewView, WeakReference<igm> weakReference) {
        super("EditorCaptionState", context, editorControlView, weakReference);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editorControlView, "editorControlView");
        Intrinsics.checkNotNullParameter(editorPreviewView, "liveWindow");
        Intrinsics.checkNotNullParameter(weakReference, "weakTimelineViewModel");
        this.y = editorPreviewView;
        this.d = editorPreviewView;
        if (editorPreviewView != null) {
            ArrayList arrayList = editorPreviewView.o;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
        }
        EditorPreviewView editorPreviewView2 = this.d;
        if (editorPreviewView2 != null) {
            EditTextPreviewView editTextPreviewView = editorPreviewView2.c;
            editTextPreviewView.getClass();
            Intrinsics.checkNotNullParameter(this, "listener");
            ArrayList arrayList2 = editTextPreviewView.c;
            if (!arrayList2.contains(this)) {
                arrayList2.add(this);
            }
        }
        ArrayList arrayList3 = this.f.c;
        if (!arrayList3.contains(this)) {
            arrayList3.add(this);
        }
    }

    public static PointF g1(List list) {
        if (list == null || list.size() <= 2) {
            return new PointF(0.0f, 0.0f);
        }
        float f = (float) 2;
        return new PointF((((PointF) list.get(0)).x + ((PointF) list.get(2)).x) / f, (((PointF) list.get(0)).y + ((PointF) list.get(2)).y) / f);
    }

    public static boolean i1(long j, BaseCaption baseCaption) {
        if (baseCaption != null) {
            long inTime = baseCaption.getInTime();
            if (j < baseCaption.getOutTime() && inTime <= j) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.caption.widget.EditTextPreviewView.a
    public final void D(PointF pointF) {
        Intrinsics.checkNotNullParameter(pointF, "pointF");
        if (l1(pointF) != null) {
            o1();
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.caption.widget.EditTextPreviewView.a
    public final void E(PointF pointF, PointF pointF2) {
        PointF M;
        BaseCaption h1;
        boolean z;
        Intrinsics.checkNotNullParameter(pointF, "prePointF");
        Intrinsics.checkNotNullParameter(pointF2, "nowPointF");
        ch6 ch6 = this.f;
        PointF M2 = ch6.M(pointF);
        if (M2 != null && (M = ch6.M(pointF2)) != null && this.A && (h1 = h1()) != null) {
            List<PointF> boundingRectangleVertices = h1.getBoundingRectangleVertices();
            PointF pointF3 = new PointF(M.x - M2.x, M.y - M2.y);
            BaseCaption h12 = h1();
            if (h12 != null) {
                h12.translateCaption(pointF3);
            }
            boolean z2 = false;
            if (pointF3.x == 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (pointF3.y == 0.0f) {
                    z2 = true;
                }
                if (z2) {
                    return;
                }
            }
            k1(g1(boundingRectangleVertices));
            p1(h1);
            q1();
            this.B = true;
        }
    }

    @Override // com.oplus.aiunit.vision.du6
    public final int E0() {
        return 4;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.caption.widget.EditTextPreviewView.a
    public final void F(PointF pointF) {
        Intrinsics.checkNotNullParameter(pointF, "pointF");
        if (this.A) {
            o1();
        } else if (l1(pointF) != null) {
            if (this.E) {
                this.f.n0();
            }
            n1(true);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.preview.EditorPreviewView.e
    public final void L() {
        BaseCaption h1 = h1();
        if (h1 != null) {
            if (!i1(this.f.B(), h1)) {
                n1(false);
            } else {
                p1(h1);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.du6
    public final rg6 M0() {
        return rg6.a.a(EditorTrackScene.CAPTION);
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.c, com.oplus.aiunit.vision.ee6
    public final void P() {
        super.P();
        this.y.setDrawRectVisible(0);
        n1(false);
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final EditorBaseUIController Q() {
        igm igm;
        boolean z = !a0().isEmpty();
        Context context = this.b;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        EditorControlView editorControlView = this.c;
        Intrinsics.checkNotNullExpressionValue(editorControlView, "mEditorControlView");
        EditorPreviewView editorPreviewView = this.y;
        WeakReference<igm> weakReference = this.q;
        if (weakReference != null) {
            igm = weakReference.get();
        } else {
            igm = null;
        }
        EditorCaptionUIController editorCaptionUIController = new EditorCaptionUIController(context, editorControlView, this, editorPreviewView, igm, this, z, new of6(this));
        editorCaptionUIController.x = this;
        return editorCaptionUIController;
    }

    @Override // com.oplus.aiunit.vision.du6, com.oplus.aiunit.vision.ee6
    public final void R() {
        super.R();
        n1(false);
        this.y.setDrawRectVisible(4);
        this.f.c.remove(this);
        EditorPreviewView editorPreviewView = this.d;
        if (editorPreviewView != null) {
            editorPreviewView.o.remove(this);
        }
        EditorPreviewView editorPreviewView2 = this.d;
        if (editorPreviewView2 != null) {
            EditTextPreviewView editTextPreviewView = editorPreviewView2.c;
            editTextPreviewView.getClass();
            Intrinsics.checkNotNullParameter(this, "listener");
            editTextPreviewView.c.remove(this);
        }
    }

    @Override // com.oplus.aiunit.vision.du6
    public final boolean R0() {
        EditorCaptionUIController editorCaptionUIController = (EditorCaptionUIController) this.f3646a;
        if (editorCaptionUIController != null) {
            return editorCaptionUIController.y;
        }
        ch6 ch6 = this.f;
        long C = ch6.C();
        long B = ch6.B();
        List<BaseCaption> a0 = a0();
        Intrinsics.checkNotNullParameter(a0, "videoFxs");
        return fy6.b(B, fy6.a(C, a0));
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final EditorTrackScene V() {
        return EditorTrackScene.CAPTION;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.c, com.oplus.aiunit.vision.du6
    public final void W0(nc3 nc3, IBaseClip iBaseClip) {
        BaseCaption baseCaption;
        Intrinsics.checkNotNullParameter(nc3, "clipModel");
        Intrinsics.checkNotNullParameter(iBaseClip, "baseVideoFx");
        super.W0(nc3, iBaseClip);
        if (iBaseClip instanceof BaseCaption) {
            baseCaption = (BaseCaption) iBaseClip;
        } else {
            baseCaption = null;
        }
        nc3.n = baseCaption;
        nc3.l = baseCaption.getText();
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final PageLevelEnum X() {
        if (e0()) {
            return PageLevelEnum.PAGE_LEVEL_SECOND;
        }
        return PageLevelEnum.PAGE_LEVEL_FIRST;
    }

    @Override // com.oplus.aiunit.vision.du6, com.oplus.aiunit.vision.ee6
    public final List<BaseCaption> a0() {
        List<BaseCaption> captionList = this.f.t().getCaptionList();
        Intrinsics.checkNotNullExpressionValue(captionList, "getCaptionList(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : captionList) {
            if (!((BaseCaption) obj).getIsDefaultCaption()) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.sortedWith(arrayList, new b());
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.c
    public final <T extends du6<EditorTrackBaseUIController<Object>>> T a1(int i) {
        boolean z;
        BaseCaption h1 = h1();
        if (h1 == null || !h1.getIsDefaultCaption()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            this.E = true;
        }
        n1(false);
        Context context = this.b;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        EditorControlView editorControlView = this.c;
        Intrinsics.checkNotNullExpressionValue(editorControlView, "mEditorControlView");
        ys6 ys6 = new ys6(context, editorControlView, this.q, h1(), i, this.D, this, new a(this));
        this.C = ys6;
        this.D = false;
        return ys6;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.c
    public final Pair<IBaseClip, OperationType> c1(IBaseClip iBaseClip, long j, long j2) {
        MeicamCaption meicamCaption;
        Intrinsics.checkNotNullParameter(iBaseClip, "fx");
        BaseCaption h1 = h1();
        spa spa = null;
        if (h1 instanceof MeicamCaption) {
            meicamCaption = (MeicamCaption) h1;
        } else {
            meicamCaption = null;
        }
        if (meicamCaption != null) {
            m13 m13 = new m13(j, j2);
            m13.e = meicamCaption.getTrackIndex();
            m13.c = meicamCaption.getText();
            m13.d = meicamCaption.getCaptionType();
            BaseCaption copy = meicamCaption.copy(L0(), m13);
            if (copy != null) {
                MeicamTimeline t = this.f.t();
                if (t != null) {
                    spa = t.getVideoTrack(0);
                }
                copy.updateCaptionSpeedParams(spa);
                return new Pair<>(copy, OperationType.CAPTION_UPDATE);
            }
        }
        return null;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.caption.widget.EditTextPreviewView.a
    public final void d(PointF pointF) {
        Intrinsics.checkNotNullParameter(pointF, "curPoint");
        BaseCaption h1 = h1();
        if (h1 != null && !h1.getIsDefaultCaption() && h1.isOperationAdd()) {
            h1.setOperationAdd(false);
            jge jge = this.g;
            if (jge != null) {
                Intrinsics.checkNotNull(jge);
                jge.d(OperationType.CAPTION_ADD, null);
            }
        }
        EditorPreviewView editorPreviewView = this.y;
        editorPreviewView.setHorizontalReferenceLineVisibility(false);
        editorPreviewView.setVerticalReferenceLineVisibility(false);
        BaseCaption l1 = l1(pointF);
        if (l1 != null && !Intrinsics.areEqual(l1, h1())) {
            m1(l1);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.c
    public final void d1(IBaseClip iBaseClip) {
        Intrinsics.checkNotNullParameter(iBaseClip, "fx");
        j1();
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final boolean e0() {
        boolean z;
        EditorCaptionUIController editorCaptionUIController = (EditorCaptionUIController) this.f3646a;
        if (editorCaptionUIController == null) {
            z = a0().isEmpty();
        } else if (!editorCaptionUIController.Z()) {
            z = true;
        } else {
            z = false;
        }
        if (!z || !R0()) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.caption.widget.EditTextPreviewView.a
    public final void f() {
        n1(false);
        ((EditorCaptionUIController) this.f3646a).x();
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.caption.widget.EditTextPreviewView.a
    public final void g(float f, float f2) {
        boolean z;
        BaseCaption h1;
        BaseCaption h12 = h1();
        if (h12 != null && this.A) {
            BaseCaption h13 = h1();
            if (h13 != null) {
                h13.scaleCaption(f);
                this.B = true;
            }
            if (f2 == 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if (!z && (h1 = h1()) != null) {
                h1.rotateCaption(f2);
                List<PointF> boundingRectangleVertices = h1.getBoundingRectangleVertices();
                if (boundingRectangleVertices != null) {
                    Intrinsics.checkNotNull(boundingRectangleVertices);
                    k1(g1(boundingRectangleVertices));
                }
                this.B = true;
            }
            p1(h12);
            q1();
        }
    }

    public final BaseCaption h1() {
        IBaseClip iBaseClip;
        BaseCaption baseCaption = this.z;
        if (baseCaption != null && baseCaption.getIsDefaultCaption()) {
            return this.z;
        }
        EditorCaptionUIController editorCaptionUIController = (EditorCaptionUIController) this.f3646a;
        if (editorCaptionUIController != null) {
            iBaseClip = editorCaptionUIController.C;
        } else {
            iBaseClip = null;
        }
        if (iBaseClip instanceof BaseCaption) {
            return (BaseCaption) iBaseClip;
        }
        return null;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.caption.widget.EditTextPreviewView.a
    public final void j(PointF pointF) {
        OperationType operationType;
        Intrinsics.checkNotNullParameter(pointF, "curPoint");
        EditorPreviewView editorPreviewView = this.y;
        editorPreviewView.setHorizontalReferenceLineVisibility(false);
        editorPreviewView.setVerticalReferenceLineVisibility(false);
        if (this.B) {
            BaseCaption h1 = h1();
            if (h1 != null && !h1.getIsDefaultCaption()) {
                if (h1.isOperationAdd()) {
                    operationType = OperationType.CAPTION_ADD;
                } else {
                    operationType = OperationType.CAPTION_UPDATE;
                }
                h1.setOperationAdd(false);
                jge jge = this.g;
                if (jge != null) {
                    Intrinsics.checkNotNull(jge);
                    jge.d(operationType, null);
                }
            }
            this.B = false;
        }
    }

    public final void j1() {
        this.f.Q(h1());
        BaseCaption h1 = h1();
        Unit unit = null;
        if (h1 != null && !h1.getIsDefaultCaption()) {
            jge jge = this.g;
            Intrinsics.checkNotNullExpressionValue(jge, "getOperationSaveHelper(...)");
            jge.d(OperationType.CAPTION_UPDATE, null);
        }
        this.z = null;
        m1(null);
        n1(false);
        ys6 ys6 = this.C;
        if (ys6 != null) {
            if (!e8k.g()) {
                ys6.i(CaptionDialogState.FINISHED);
            }
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            kg8.c("EditorCaptionState", 3, c.INSTANCE);
        }
        q1();
        f1();
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void k0(boolean z) {
        n1(false);
        this.E = true;
    }

    public final void k1(PointF pointF) {
        boolean z;
        PointF L = this.f.L(pointF);
        EditorPreviewView editorPreviewView = this.y;
        int liveWindowHeight = editorPreviewView.getLiveWindowHeight() / 2;
        boolean z2 = true;
        if (Math.abs(L.x - ((float) (editorPreviewView.getLiveWindowWidth() / 2))) <= 2.0f) {
            editorPreviewView.setVerticalReferenceLineVisibility(true);
            z = true;
        } else {
            editorPreviewView.setVerticalReferenceLineVisibility(false);
            z = false;
        }
        if (Math.abs(L.y - ((float) liveWindowHeight)) <= 2.0f) {
            editorPreviewView.setHorizontalReferenceLineVisibility(true);
        } else {
            editorPreviewView.setHorizontalReferenceLineVisibility(false);
            z2 = z;
        }
        if (z2) {
            Context context = this.b;
            Intrinsics.checkNotNullExpressionValue(context, "mContext");
            HandlerThread handlerThread = VibratorUtils.b;
            VibratorUtils.EffectType effectType = VibratorUtils.EffectType.VIBRATE_TYPE_WEAK;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(effectType, "vibrateType");
            if (!VibratorUtils.a(context)) {
                q8j.e("VibratorUtils", "the current device does not enable vibration");
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - VibratorUtils.f13294a >= 500) {
                VibratorUtils.f13294a = currentTimeMillis;
                VibratorUtils.e(context, effectType, false);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void l0() {
        this.E = false;
        ch6 ch6 = this.f;
        ch6.a0(2, ch6.B());
        BaseCaption h1 = h1();
        if (h1 != null) {
            p1(h1);
        }
    }

    public final BaseCaption l1(PointF pointF) {
        List<BaseCaption> captionList;
        List<PointF> boundingRectangleVertices;
        Intrinsics.checkNotNullParameter(pointF, "curPoint");
        ch6 ch6 = this.f;
        long B = ch6.B();
        MeicamTimeline t = ch6.t();
        if (t == null || (captionList = t.getCaptionList()) == null || captionList.size() == 0) {
            return null;
        }
        for (BaseCaption baseCaption : CollectionsKt.asReversedMutable(captionList)) {
            if (i1(B, baseCaption) && (boundingRectangleVertices = baseCaption.getBoundingRectangleVertices()) != null) {
                Intrinsics.checkNotNull(boundingRectangleVertices);
                ArrayList arrayList = new ArrayList();
                for (PointF pointF2 : boundingRectangleVertices) {
                    PointF L = ch6.L(pointF2);
                    if (L != null) {
                        arrayList.add(L);
                    }
                }
                if (this.y.getEditTextPreviewView().b((int) pointF.x, (int) pointF.y)) {
                    return baseCaption;
                }
            }
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void m0(long j) {
        if (!this.E) {
            r1(j);
        }
    }

    public final void m1(BaseCaption baseCaption) {
        EditorCaptionUIController editorCaptionUIController = (EditorCaptionUIController) this.f3646a;
        if (editorCaptionUIController != null) {
            editorCaptionUIController.C = baseCaption;
        }
        ys6 ys6 = this.C;
        if (ys6 != null) {
            ys6.w = baseCaption;
        }
        if (baseCaption == null) {
            n1(false);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void n1(boolean z) {
        int i;
        if (this.A != z) {
            this.A = z;
            if (z) {
                i = 3;
            } else {
                i = 0;
            }
            EditorPreviewView editorPreviewView = this.y;
            editorPreviewView.setDrawFlag(i);
            editorPreviewView.setDrawLineFlag(z);
        }
    }

    public final void o1() {
        Unit unit;
        CaptionInputDialogFragment captionInputDialogFragment;
        boolean z;
        ys6 ys6 = this.C;
        if (ys6 == null || (captionInputDialogFragment = ys6.B) == null) {
            unit = null;
        } else {
            Dialog dialog = captionInputDialogFragment.getDialog();
            if (dialog != null) {
                z = dialog.isShowing();
            } else {
                z = false;
            }
            if (!z) {
                this.D = true;
                b1(1);
            }
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            this.D = true;
            b1(1);
        }
    }

    /* JADX WARN: Type inference failed for: r2v17, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v12, types: [T, java.util.ArrayList] */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void p1(com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption r12) {
        /*
        // Method dump skipped, instructions count: 321
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pf6.p1(com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption):void");
    }

    public final void q1() {
        ch6 ch6 = this.f;
        long B = ch6.B();
        ch6.a0(2, B);
        EditorControlView editorControlView = this.c;
        if (editorControlView != null) {
            com.oplus.gallery.videoeditorpage.video.business.menu.b bVar = editorControlView.getEditorStateManager().f5618a;
        }
        j0(B);
    }

    public final void r1(long j) {
        BaseCaption baseCaption;
        BaseCaption h1;
        ch6 ch6 = this.f;
        ArrayList r = ch6.r(j);
        Intrinsics.checkNotNullExpressionValue(r, "getCaptionsByTimelinePosition(...)");
        boolean z = true;
        Unit unit = null;
        if (!r.isEmpty()) {
            ArrayList r2 = ch6.r(j);
            Intrinsics.checkNotNullExpressionValue(r2, "getCaptionsByTimelinePosition(...)");
            baseCaption = (BaseCaption) CollectionsKt.first((List<? extends Object>) r2);
        } else {
            baseCaption = null;
        }
        BaseCaption h12 = h1();
        if (h12 == null || h12.getIsDefaultCaption()) {
            z = false;
        }
        if (z) {
            boolean i1 = i1(j, h1());
            if (i1 && (h1 = h1()) != null) {
                p1(h1);
            }
            n1(i1);
        }
        if (baseCaption != null) {
            if (i1(j, baseCaption)) {
                p1(baseCaption);
            }
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            n1(false);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.caption.widget.EditTextPreviewView.a
    public final void t() {
        j1();
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.c, com.oplus.aiunit.vision.ee6
    public final void x0(boolean z, sbj sbj) {
        f1();
        r1(this.f.B());
    }

    @Override // com.oplus.aiunit.vision.ena
    public final void C() {
    }

    @Override // com.oplus.aiunit.vision.du6, com.oplus.aiunit.vision.ee6
    public final void i0(long j) {
    }

    @Override // com.oplus.aiunit.vision.ena
    public final void onStreamingEngineStateChanged(int i) {
    }
}
