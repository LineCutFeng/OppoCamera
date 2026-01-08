package com.oplus.gallery.videoeditorpage.video.business.trim;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.aiunit.vision.b41;
import com.oplus.aiunit.vision.bp1;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.du6;
import com.oplus.aiunit.vision.hw6;
import com.oplus.aiunit.vision.i9a;
import com.oplus.aiunit.vision.igm;
import com.oplus.aiunit.vision.ipa;
import com.oplus.aiunit.vision.iw6;
import com.oplus.aiunit.vision.jge;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nc3;
import com.oplus.aiunit.vision.sbj;
import com.oplus.aiunit.vision.spa;
import com.oplus.aiunit.vision.tgn;
import com.oplus.aiunit.vision.w52;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.videoeditorpage.abilities.editengine.interfaces.ScrollMode;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.cover.EditorCoverHelper;
import com.oplus.gallery.videoeditorpage.video.business.output.OperationType;
import com.oplus.gallery.videoeditorpage.video.business.track.config.EditorTrackScene;
import com.oplus.gallery.videoeditorpage.video.business.track.view.ClipSelectType;
import com.oplus.gallery.videoeditorpage.video.business.track.view.TrackLayout;
import com.oplus.gallery.videoeditorpage.video.business.trim.EditorTrimUIController;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.Job;

/* compiled from: EditorTrimState.java */
/* loaded from: classes11.dex */
public final class a extends du6<EditorTrimUIController> implements EditorBaseUIController.a<Object>, EditorTrimUIController.c, EditorTrimUIController.a, EditorTrimUIController.b {
    public static final /* synthetic */ int z = 0;
    public final List<i9a> w = Collections.singletonList(new bp1());
    @VisibleForTesting(otherwise = 2)
    public boolean x = false;
    public boolean y;

    public a(Context context, EditorControlView editorControlView, WeakReference<igm> weakReference) {
        super("EditorTrimState", context, editorControlView, weakReference);
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void N() {
        super.N();
        kg8.d("EditorTrimState", "clickCancel()");
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void O() {
        super.O();
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void P() {
        super.P();
        kg8.e("EditorTrimState", "create()", null);
        d1();
        kg8.e("EditorTrimState", "refreshWhenSelectClipChanged", null);
        v0();
        if (a1() == null) {
            kg8.o("EditorTrimState", "refreshWhenSelectClipChanged: index is error", null);
            return;
        }
        EditorTrimUIController editorTrimUIController = (EditorTrimUIController) this.f3646a;
        COUITextView cOUITextView = editorTrimUIController.B;
        if (cOUITextView != null) {
            cOUITextView.setEnabled(true);
        }
        COUITextView cOUITextView2 = editorTrimUIController.C;
        if (cOUITextView2 != null) {
            cOUITextView2.setEnabled(true);
        }
        COUITextView cOUITextView3 = editorTrimUIController.D;
        if (cOUITextView3 != null) {
            cOUITextView3.setEnabled(false);
        }
        COUITextView cOUITextView4 = editorTrimUIController.E;
        if (cOUITextView4 != null) {
            cOUITextView4.setEnabled(true);
        }
        COUITextView cOUITextView5 = editorTrimUIController.F;
        if (cOUITextView5 != null) {
            cOUITextView5.setEnabled(true);
        }
        COUITextView cOUITextView6 = editorTrimUIController.G;
        if (cOUITextView6 != null) {
            cOUITextView6.setEnabled(true);
        }
    }

    @Override // com.oplus.aiunit.vision.ee6
    @NonNull
    public final EditorBaseUIController Q() {
        igm igm = null;
        kg8.e("EditorTrimState", "createUIController()", null);
        WeakReference<igm> weakReference = this.q;
        if (weakReference != null) {
            igm = weakReference.get();
        }
        EditorTrimUIController editorTrimUIController = new EditorTrimUIController(this.b, this.c, this, igm);
        editorTrimUIController.p = this;
        editorTrimUIController.A = this;
        editorTrimUIController.H = this;
        editorTrimUIController.O = this;
        editorTrimUIController.x = new iw6(this);
        return editorTrimUIController;
    }

    @Override // com.oplus.aiunit.vision.du6, com.oplus.aiunit.vision.ee6
    public final void R() {
        super.R();
        Context context = this.b;
        if (context instanceof EditorActivity) {
            ((EditorActivity) context).t0(null);
        }
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final List<i9a> T() {
        return this.w;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final EditorTrackScene V() {
        return EditorTrackScene.TRIM;
    }

    @Override // com.oplus.aiunit.vision.ee6, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(@NonNull AppUiResponder.b bVar) {
        super.a(bVar);
        c1(ScrollMode.INVOCATION);
    }

    @Nullable
    public final ipa a1() {
        if (this.f == null) {
            return null;
        }
        return ((EditorTrimUIController) this.f3646a).z;
    }

    @Nullable
    public final igm b1() {
        WeakReference<igm> weakReference = this.q;
        if (weakReference != null) {
            return weakReference.get();
        }
        kg8.j(3, "EditorTrimState", "[getTimelineViewModel] timelineViewModelWeakReference is null");
        return null;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final boolean c0() {
        return true;
    }

    public final void c1(ScrollMode scrollMode) {
        ch6 ch6 = this.f;
        if (ch6 != null && this.f3646a != 0) {
            if (this.y) {
                kg8.G(3, "EditorTrimState", "[updateZoomInOutFrameLayout] track is updating.");
                return;
            }
            this.y = true;
            ((EditorTrimUIController) this.f3646a).j0(C0(ch6.t()), scrollMode);
            Context context = this.b;
            if (context instanceof EditorActivity) {
                ((EditorActivity) context).runOnUiThread(new b41(this, 9));
            }
        }
    }

    public final void d1() {
        boolean z2;
        ch6 ch6 = this.f;
        if (ch6 == null || ch6.t() == null) {
            kg8.o("EditorTrimState", "updateUIControlButtonStatus current time line is invalid!", null);
            return;
        }
        boolean z3 = false;
        spa videoTrack = ch6.t().getVideoTrack(0);
        if (videoTrack == null) {
            kg8.o("EditorTrimState", "updateUIControlButtonStatus current track is invalid!", null);
            return;
        }
        if (videoTrack.Q() > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        EditorTrimUIController editorTrimUIController = (EditorTrimUIController) this.f3646a;
        if (editorTrimUIController.z != null && z2) {
            z3 = true;
        }
        COUITextView cOUITextView = editorTrimUIController.D;
        if (cOUITextView != null) {
            cOUITextView.setEnabled(z3);
        }
        COUITextView cOUITextView2 = editorTrimUIController.G;
        if (cOUITextView2 != null) {
            cOUITextView2.setEnabled(z2);
        }
        V0(ch6.t());
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void f0(int i, int i2, Intent intent) {
        if (i2 == -1 && i == 800 && a1() != null) {
            r0(OperationType.TAILOR);
        }
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final boolean g0() {
        super.g0();
        return true;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void h0(ITimeline iTimeline, boolean z2) {
        ScrollMode scrollMode;
        super.h0(iTimeline, z2);
        if (iTimeline != null) {
            d1();
            if (z2) {
                scrollMode = ScrollMode.INVOCATION;
            } else {
                scrollMode = ScrollMode.NONE;
            }
            c1(scrollMode);
        }
    }

    @Override // com.oplus.aiunit.vision.du6, com.oplus.aiunit.vision.ee6
    public final void j0(long j) {
        super.j0(j);
        EditorTrimUIController editorTrimUIController = (EditorTrimUIController) this.f3646a;
        if (editorTrimUIController != null) {
            editorTrimUIController.p0(j);
        }
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void m0(long j) {
        T t = this.f3646a;
        if (t != 0) {
            ((EditorTrimUIController) t).p0(j);
        }
    }

    @Override // com.oplus.aiunit.vision.du6, com.oplus.aiunit.vision.ee6
    public final void n0(boolean z2) {
        kg8.d("EditorTrimState", "pause()");
        super.n0(z2);
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void q0(boolean z2) {
        kg8.e("EditorTrimState", " resume", null);
        super.q0(z2);
        c1(ScrollMode.INVOCATION);
        if (this.x) {
            this.x = false;
            WeakReference<igm> weakReference = this.q;
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().H(-1, false);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final boolean u0() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void w0() {
        igm b1 = b1();
        if (b1 != null) {
            TrackLayout trackLayout = b1.b;
            trackLayout.c.g();
            trackLayout.f.fling(0);
        }
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void x0(boolean z2, sbj sbj) {
        igm igm;
        jge jge;
        boolean z3;
        igm b1;
        ClipSelectType clipSelectType;
        c1(ScrollMode.INVOCATION);
        OperationType operationType = sbj.b;
        ch6 ch6 = this.f;
        if (!(operationType == null || (jge = this.g) == null)) {
            String b = jge.b(OperationType.CANVAS_DRAG);
            String b2 = jge.b(OperationType.CANVAS_ROTATE_ZOOM);
            String b3 = jge.b(operationType);
            boolean equals = b3.equals(b);
            int i = 0;
            String str = sbj.f9836a;
            if (equals || b3.equals(b2)) {
                if (TextUtils.isEmpty(str)) {
                    kg8.o("EditorTrimState", "updateSelectedClip, clipTrackIndexInfo is empty", null);
                } else {
                    String[] split = str.split("_");
                    if (split != null && split.length > 1) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        MeicamTimeline t = ch6.t();
                        if (t == null) {
                            kg8.o("EditorTrimState", "updateSelectedClip timeline is null", null);
                        } else {
                            List<? extends spa> videoTrackList = t.getVideoTrackList();
                            if (videoTrackList == null || parseInt >= videoTrackList.size()) {
                                kg8.o("EditorTrimState", "updateSelectedClip, videoTrackList is null", null);
                            } else {
                                spa spa = (spa) videoTrackList.get(parseInt);
                                if (spa == null) {
                                    kg8.o("EditorTrimState", "updateSelectedClip videoTrack is null", null);
                                } else if (parseInt2 < spa.Q()) {
                                    ipa ipa = (ipa) spa.O3(parseInt2);
                                    if (ipa != null) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (!(this.f3646a == 0 || (b1 = b1()) == null)) {
                                        if (z3) {
                                            clipSelectType = ClipSelectType.STRONG;
                                        } else {
                                            clipSelectType = ClipSelectType.NONE;
                                        }
                                        if (ipa == null) {
                                            nc3 nc3 = b1.s;
                                            if (nc3 != null) {
                                                b1.E(nc3, clipSelectType);
                                            }
                                        } else {
                                            b1.C(0, ipa.J0(), clipSelectType);
                                        }
                                    }
                                    Context context = this.b;
                                    if (context instanceof EditorActivity) {
                                        ((EditorActivity) context).t0(ipa);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            OperationType operationType2 = OperationType.IMPORT_CLIP;
            if (operationType == operationType2 || operationType == OperationType.DELETE_MATERIAL) {
                try {
                    String[] split2 = str.split(",");
                    if (split2.length == 0) {
                        kg8.l("EditorTrimState", 3, "handleClipAddRemove fail, filePaths is empty", null);
                    } else {
                        tgn a2 = tgn.e.a();
                        if (operationType == operationType2) {
                            if (z2) {
                                int length = split2.length;
                                while (i < length) {
                                    a2.i(split2[i]);
                                    i++;
                                }
                            } else {
                                int length2 = split2.length;
                                while (i < length2) {
                                    a2.a(split2[i]);
                                    i++;
                                }
                            }
                        } else if (z2) {
                            int length3 = split2.length;
                            while (i < length3) {
                                a2.a(split2[i]);
                                i++;
                            }
                        } else {
                            int length4 = split2.length;
                            while (i < length4) {
                                a2.i(split2[i]);
                                i++;
                            }
                        }
                    }
                } catch (Exception e) {
                    kg8.l("EditorTrimState", 3, "handleClipAddRemove extra split error:", e);
                }
            }
        }
        WeakReference<igm> weakReference = this.q;
        if (weakReference != null && (igm = weakReference.get()) != null) {
            MeicamTimeline t2 = ch6.t();
            if (t2.getCoverMode() != EditorCoverHelper.CoverMode.DEFAULT_COVER) {
                EditorCoverHelper editorCoverHelper = EditorCoverHelper.f15729a;
                Context context2 = this.b;
                ch6 ch62 = this.f;
                EditorCoverHelper.CoverMode coverMode = t2.getCoverMode();
                long longValue = t2.getCoverTimestamp().longValue();
                String coverFilePath = t2.getCoverFilePath();
                hw6 hw6 = new Function4() { // from class: com.oplus.aiunit.vision.hw6
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        Boolean bool = (Boolean) obj;
                        Long l = (Long) obj3;
                        String str2 = (String) obj4;
                        igm.this.G((Bitmap) obj2);
                        return null;
                    }
                };
                editorCoverHelper.getClass();
                EditorCoverHelper.c(context2, ch62, coverMode, longValue, coverFilePath, true, hw6);
                return;
            }
            EditorCoverHelper.f15729a.getClass();
            Job job = EditorCoverHelper.b;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            w52.r(EditorCoverHelper.c);
            EditorCoverHelper.c = null;
            igm.G(null);
        }
    }
}
