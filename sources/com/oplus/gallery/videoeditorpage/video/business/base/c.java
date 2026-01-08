package com.oplus.gallery.videoeditorpage.video.business.base;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.aiunit.vision.aw;
import com.oplus.aiunit.vision.by6;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.cz0;
import com.oplus.aiunit.vision.d73;
import com.oplus.aiunit.vision.ddm;
import com.oplus.aiunit.vision.du6;
import com.oplus.aiunit.vision.fyi;
import com.oplus.aiunit.vision.igm;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nc3;
import com.oplus.aiunit.vision.sbj;
import com.oplus.aiunit.vision.xaa;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.abilities.editengine.interfaces.ScrollMode;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorEffectTrackUIController;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.output.OperationType;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorEffectTrackState.kt */
/* loaded from: classes11.dex */
public abstract class c<T extends EditorEffectTrackUIController> extends du6<T> implements EditorTrackBaseUIController.a, EditorEffectTrackUIController.a {
    public static final /* synthetic */ int x = 0;
    public final Handler w = new Handler(Looper.getMainLooper());

    /* compiled from: EditorEffectTrackState.kt */
    /* loaded from: classes11.dex */
    public static final class a implements xaa {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ c<T> f15711a;

        public a(c<T> cVar) {
            this.f15711a = cVar;
        }

        @Override // com.oplus.aiunit.vision.xaa
        public final void a(IBaseClip iBaseClip) {
            Unit unit;
            c<T> cVar = this.f15711a;
            if (iBaseClip != null) {
                ((EditorEffectTrackUIController) cVar.f3646a).getClass();
                iBaseClip.setTrackIndex(0);
                cVar.f1();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                cVar.f1();
                cVar.c.b(cVar.f.B(), false);
            }
        }
    }

    /* compiled from: EditorEffectTrackState.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "copy filter fx start end time is invalid: ";
        }
    }

    /* compiled from: EditorEffectTrackState.kt */
    /* renamed from: com.oplus.gallery.videoeditorpage.video.business.base.c$c  reason: collision with other inner class name */
    /* loaded from: classes11.dex */
    public static final class C1033c extends Lambda implements Function0<String> {
        public static final C1033c INSTANCE = new C1033c();

        public C1033c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateUndo, save info error .";
        }
    }

    /* compiled from: EditorEffectTrackState.kt */
    /* loaded from: classes11.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ sbj $saveInfo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(sbj sbj) {
            super(0);
            this.$saveInfo = sbj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("updateUndo,saveInfo.getExtra(): ");
            sbj sbj = this.$saveInfo;
            sb.append(sbj != null ? sbj.f9836a : null);
            return sb.toString();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(String str, Context context, EditorControlView editorControlView, WeakReference<igm> weakReference) {
        super(str, context, editorControlView, weakReference);
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editorControlView, "editorControlView");
        Intrinsics.checkNotNullParameter(weakReference, "weakTimelineViewModel");
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorEffectTrackUIController.a
    public void G() {
        b1(2);
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorEffectTrackUIController.a
    public final void I() {
        this.c.getEditorStateManager().e(R$id.id_editor_preview_montage);
    }

    @Override // com.oplus.aiunit.vision.ee6
    public void P() {
        super.P();
        f1();
    }

    @Override // com.oplus.aiunit.vision.du6
    public void W0(nc3 nc3, IBaseClip iBaseClip) {
        String str;
        Intrinsics.checkNotNullParameter(nc3, "clipModel");
        Intrinsics.checkNotNullParameter(iBaseClip, "baseVideoFx");
        super.W0(nc3, iBaseClip);
        if (iBaseClip instanceof BaseVideoClipEffect) {
            if (fyi.a()) {
                str = ((BaseVideoClipEffect) iBaseClip).getZhName();
            } else {
                str = ((BaseVideoClipEffect) iBaseClip).getEnName();
            }
            nc3.l = str;
        }
        nc3.k = iBaseClip;
    }

    /* JADX WARN: Incorrect return type in method signature: <T:Lcom/oplus/aiunit/vision/du6<Lcom/oplus/gallery/videoeditorpage/video/business/base/EditorTrackBaseUIController<Ljava/lang/Object;>;>;>(I)TT; */
    public abstract du6 a1(int i);

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorEffectTrackUIController.a
    public void b() {
        b1(0);
    }

    public final void b1(int i) {
        IBaseClip iBaseClip;
        ch6 ch6 = this.f;
        if (ch6.J()) {
            ch6.n0();
        }
        du6 du6 = null;
        EditorControlView editorControlView = this.c;
        if (i == 0 || i == 1) {
            du6 a1 = a1(i);
            if (a1 instanceof du6) {
                du6 = a1;
            }
            if (du6 != null) {
                a aVar = new a(this);
                Intrinsics.checkNotNullParameter(aVar, "fxChangeListener");
                du6.r = aVar;
            }
            if (du6 != null) {
                kg8.b("EditorEffectTrackState", 3, "[handleClick], change state to: " + du6);
                editorControlView.getEditorStateManager().a(du6);
            }
            ((EditorEffectTrackUIController) this.f3646a).H = true;
        } else if (i == 2) {
            IBaseClip iBaseClip2 = ((EditorEffectTrackUIController) this.f3646a).C;
            if (iBaseClip2 != null) {
                by6 F0 = F0(iBaseClip2, a0());
                if (F0 == null || !F0.a()) {
                    kg8.s("EditorEffectTrackState", 3, null, b.INSTANCE, 4);
                    return;
                }
                long j = F0.f2583a;
                long j2 = F0.b;
                if (M0().d) {
                    ((EditorEffectTrackUIController) this.f3646a).getClass();
                }
                Pair<IBaseClip, OperationType> c1 = c1(iBaseClip2, j, j2);
                if (c1 != null) {
                    c1.getFirst().setTrackIndex(0);
                    if (c1.getFirst().getInPoint() >= ch6.B()) {
                        editorControlView.b(c1.getFirst().getInPoint() + ((long) 10000), false);
                    } else if (c1.getFirst().getOutPoint() <= ch6.B()) {
                        editorControlView.b(c1.getFirst().getOutPoint() - ((long) 10000), false);
                    }
                    f1();
                    r0(c1.getSecond());
                }
            }
        } else if (i == 3 && (iBaseClip = ((EditorEffectTrackUIController) this.f3646a).C) != null) {
            e1(iBaseClip);
            f1();
            editorControlView.b(ch6.B(), false);
            d1(iBaseClip);
        }
    }

    @Override // com.oplus.aiunit.vision.ee6
    public boolean c0() {
        return true;
    }

    public Pair<IBaseClip, OperationType> c1(IBaseClip iBaseClip, long j, long j2) {
        Intrinsics.checkNotNullParameter(iBaseClip, "fx");
        return null;
    }

    public void d1(IBaseClip iBaseClip) {
        Intrinsics.checkNotNullParameter(iBaseClip, "fx");
    }

    public void e1(IBaseClip iBaseClip) {
        Intrinsics.checkNotNullParameter(iBaseClip, "fx");
    }

    public final void f1() {
        MeicamTimeline t = this.f.t();
        Intrinsics.checkNotNull(t);
        SparseArray<ArrayList<nc3>> J0 = J0(t);
        X0(t, J0);
        ((EditorEffectTrackUIController) this.f3646a).j0(J0, ScrollMode.SMOOTH);
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorEffectTrackUIController.a
    public void h() {
        b1(3);
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void h0(ITimeline iTimeline, boolean z) {
        super.h0(iTimeline, z);
        f1();
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController.a
    public final void q(long j) {
        if (this.f.J() || j < 0) {
            kg8.l("EditorEffectTrackState", 3, aw.a("onScrolling toPosition is :", j), null);
        } else {
            this.c.b(j, false);
        }
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void q0(boolean z) {
        super.q0(z);
        if (!((EditorEffectTrackUIController) this.f3646a).Z() && R0()) {
            kg8.b("EditorEffectTrackState", 3, "[resume], autoClicked");
            this.w.post(new d73(this, 8));
            HashMap<COUISpringAnimation, COUIDynamicAnimation.OnAnimationEndListener> hashMap = cz0.f3051a;
            cz0.h.clear();
            cz0.j.clear();
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorEffectTrackUIController.a
    public final void u() {
        b1(1);
    }

    @Override // com.oplus.aiunit.vision.ee6
    public boolean u0() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public void x0(boolean z, sbj sbj) {
        if (!(sbj instanceof ddm)) {
            kg8.c("EditorEffectTrackState", 3, C1033c.INSTANCE);
            return;
        }
        kg8.c("EditorEffectTrackState", 3, new d(sbj));
        f1();
    }
}
