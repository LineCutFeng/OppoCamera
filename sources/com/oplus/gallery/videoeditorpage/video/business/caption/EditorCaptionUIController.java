package com.oplus.gallery.videoeditorpage.video.business.caption;

import android.content.Context;
import android.graphics.PointF;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.ee6;
import com.oplus.aiunit.vision.gf2;
import com.oplus.aiunit.vision.igm;
import com.oplus.aiunit.vision.jge;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nc3;
import com.oplus.aiunit.vision.of6;
import com.oplus.aiunit.vision.pf6;
import com.oplus.aiunit.vision.spa;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorEffectTrackUIController;
import com.oplus.gallery.videoeditorpage.video.business.caption.widget.EditTextPreviewView;
import com.oplus.gallery.videoeditorpage.video.business.output.OperationType;
import com.oplus.gallery.videoeditorpage.video.business.preview.EditorPreviewView;
import com.oplus.gallery.videoeditorpage.video.business.track.view.ClipViewWrapper;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorCaptionUIController.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/caption/EditorCaptionUIController;", "Lcom/oplus/gallery/videoeditorpage/video/business/base/EditorEffectTrackUIController;", "Lcom/oplus/gallery/videoeditorpage/video/business/caption/widget/EditTextPreviewView$a;", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class EditorCaptionUIController extends EditorEffectTrackUIController implements EditTextPreviewView.a {
    public final pf6 T;
    public final EditorPreviewView U;
    public final Function2<Long, BaseCaption, Unit> V;

    /* compiled from: EditorCaptionUIController.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ BaseCaption $baseCaption;
        final /* synthetic */ long $curPosition;
        final /* synthetic */ int $index;
        final /* synthetic */ PointF $pointF;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BaseCaption baseCaption, int i, PointF pointF, long j) {
            super(0);
            this.$baseCaption = baseCaption;
            this.$index = i;
            this.$pointF = pointF;
            this.$curPosition = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCaptionClick: baseCaption is null or index invalid. baseCaption=" + this.$baseCaption + ", index=" + this.$index + ", pointF=(" + this.$pointF.x + ", " + this.$pointF.y + "), currentPosition=" + this.$curPosition;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditorCaptionUIController(Context context, EditorControlView editorControlView, pf6 pf6, EditorPreviewView editorPreviewView, igm igm, EditorEffectTrackUIController.a aVar, boolean z, of6 of6) {
        super(context, editorControlView, pf6, aVar, igm, z);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editorControlView, "editorControlView");
        Intrinsics.checkNotNullParameter(pf6, "state");
        Intrinsics.checkNotNullParameter(editorPreviewView, "liveWindow");
        Intrinsics.checkNotNullParameter(aVar, "onEffectActionListener");
        Intrinsics.checkNotNullParameter(of6, "captionSelectedCallback");
        this.T = pf6;
        this.U = editorPreviewView;
        this.V = of6;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorEffectTrackUIController, com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.aiunit.vision.e6a
    public final void B(ClipViewWrapper clipViewWrapper, long j, long j2, boolean z) {
        long j3;
        BaseCaption baseCaption;
        spa spa;
        jge jge;
        Intrinsics.checkNotNullParameter(clipViewWrapper, "clipViewWrapper");
        super.B(clipViewWrapper, j, j2, z);
        nc3 relativeData = clipViewWrapper.getRelativeData();
        if (relativeData != null) {
            boolean f = relativeData.f();
            pf6 pf6 = this.T;
            if (!f && (baseCaption = relativeData.n) != null) {
                baseCaption.setInTime(relativeData.e);
                baseCaption.setOutTime((relativeData.d - relativeData.c) + relativeData.e);
                MeicamTimeline t = pf6.f.t();
                if (t != null) {
                    spa = t.getVideoTrack(0);
                } else {
                    spa = null;
                }
                baseCaption.updateCaptionSpeedParams(spa);
                ee6 ee6 = this.e;
                if (!(ee6 == null || (jge = ee6.g) == null)) {
                    Intrinsics.checkNotNull(jge);
                    jge.d(OperationType.CAPTION_UPDATE, null);
                }
            }
            if (z) {
                j3 = pf6.f.B() - ((long) 10000);
            } else {
                j3 = pf6.f.B() + ((long) 10000);
            }
            pf6.f.a0(2, j3);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.caption.widget.EditTextPreviewView.a
    public final void D(PointF pointF) {
        Intrinsics.checkNotNullParameter(pointF, "pointF");
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.caption.widget.EditTextPreviewView.a
    public final void E(PointF pointF, PointF pointF2) {
        Intrinsics.checkNotNullParameter(pointF, "prePointF");
        Intrinsics.checkNotNullParameter(pointF2, "nowPointF");
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.caption.widget.EditTextPreviewView.a
    public final void F(PointF pointF) {
        long j;
        int i;
        ch6 ch6;
        Intrinsics.checkNotNullParameter(pointF, "pointF");
        BaseCaption l1 = this.T.l1(pointF);
        ee6 ee6 = this.e;
        if (ee6 == null || (ch6 = ee6.f) == null) {
            j = 0;
        } else {
            j = ch6.B();
        }
        igm igm = this.w;
        if (igm != null) {
            i = igm.r(j);
        } else {
            i = -1;
        }
        if (l1 == null || i <= -1) {
            kg8.c("EditorCaptionUIController", 3, new a(l1, i, pointF, j));
        } else {
            q0(j, false, false);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorEffectTrackUIController, com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void O() {
        super.O();
        EditTextPreviewView editTextPreviewView = this.U.c;
        editTextPreviewView.getClass();
        Intrinsics.checkNotNullParameter(this, "listener");
        ArrayList arrayList = editTextPreviewView.c;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorEffectTrackUIController, com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void P() {
        EditTextPreviewView editTextPreviewView = this.U.c;
        editTextPreviewView.getClass();
        Intrinsics.checkNotNullParameter(this, "listener");
        editTextPreviewView.c.remove(this);
        super.P();
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.caption.widget.EditTextPreviewView.a
    public final void d(PointF pointF) {
        Intrinsics.checkNotNullParameter(pointF, "curPoint");
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.caption.widget.EditTextPreviewView.a
    public final void j(PointF pointF) {
        Intrinsics.checkNotNullParameter(pointF, "curPoint");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0015, code lost:
        if (r4.C == true) goto L_0x0019;
     */
    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorEffectTrackUIController, com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.aiunit.vision.e6a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void l(com.oplus.gallery.videoeditorpage.video.business.track.view.ClipViewWrapper r4, com.oplus.gallery.videoeditorpage.video.business.track.view.ClipSelectType r5) {
        /*
            r3 = this;
            java.lang.String r0 = "selectType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.oplus.aiunit.vision.ee6 r0 = r3.e
            com.oplus.aiunit.vision.ch6 r0 = r0.f
            long r0 = r0.B()
            super.l(r4, r5)
            if (r4 == 0) goto L_0x0018
            boolean r5 = r4.C
            r2 = 1
            if (r5 != r2) goto L_0x0018
            goto L_0x0019
        L_0x0018:
            r2 = 0
        L_0x0019:
            if (r2 == 0) goto L_0x001c
            return
        L_0x001c:
            if (r4 == 0) goto L_0x0023
            com.oplus.aiunit.vision.nc3 r4 = r4.getRelativeData()
            goto L_0x0024
        L_0x0023:
            r4 = 0
        L_0x0024:
            if (r4 == 0) goto L_0x0041
            boolean r5 = r4.f()
            if (r5 != 0) goto L_0x0041
            int r5 = r4.h
            r2 = 4
            if (r5 != r2) goto L_0x0041
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption r4 = r4.n
            java.lang.String r0 = "getCaption(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            kotlin.jvm.functions.Function2<java.lang.Long, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption, kotlin.Unit> r3 = r3.V
            r3.invoke(r5, r4)
        L_0x0041:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.caption.EditorCaptionUIController.l(com.oplus.gallery.videoeditorpage.video.business.track.view.ClipViewWrapper, com.oplus.gallery.videoeditorpage.video.business.track.view.ClipSelectType):void");
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.aiunit.vision.e6a
    public final nc3 v(int i, int i2, int i3, int i4, long j, nc3 nc3) {
        spa spa;
        jge jge;
        if (nc3 == null) {
            return null;
        }
        BaseCaption baseCaption = nc3.n;
        if (baseCaption == null) {
            StringBuilder sb = new StringBuilder("onClipIndexChanged: caption is null!   InPoint: ");
            sb.append(nc3.e);
            sb.append("  TrackIndex: ");
            gf2.a(sb, nc3.f7530a, "EditorCaptionUIController", null);
            return nc3;
        }
        long inTime = baseCaption.getInTime();
        long j2 = (nc3.d + j) - nc3.c;
        if (j >= inTime) {
            baseCaption.setOutTime(j2);
            baseCaption.setInTime(j);
        } else {
            baseCaption.setInTime(j);
            baseCaption.setOutTime(j2);
        }
        nc3.e = baseCaption.getInTime();
        nc3.b = i4;
        n0();
        pf6 pf6 = this.T;
        ch6 ch6 = pf6.f;
        ch6.a0(2, ch6.B());
        MeicamTimeline t = pf6.f.t();
        if (t != null) {
            spa = t.getVideoTrack(0);
        } else {
            spa = null;
        }
        baseCaption.updateCaptionSpeedParams(spa);
        ee6 ee6 = this.e;
        if (!(ee6 == null || (jge = ee6.g) == null)) {
            jge.d(OperationType.CAPTION_UPDATE, null);
        }
        return nc3;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorEffectTrackUIController, com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.aiunit.vision.rae
    public final boolean x() {
        this.T.n1(false);
        super.x();
        return true;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.caption.widget.EditTextPreviewView.a
    public final void t() {
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.caption.widget.EditTextPreviewView.a
    public final void g(float f, float f2) {
    }
}
