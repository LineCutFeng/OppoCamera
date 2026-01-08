package com.oplus.gallery.videoeditorpage.video.business.sort;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.ee6;
import com.oplus.aiunit.vision.fr6;
import com.oplus.aiunit.vision.i9a;
import com.oplus.aiunit.vision.ipa;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.spa;
import com.oplus.aiunit.vision.u61;
import com.oplus.aiunit.vision.uc3;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import com.oplus.gallery.videoeditorpage.video.business.base.PageLevelEnum;
import com.oplus.gallery.videoeditorpage.video.business.output.OperationType;
import com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortUIController;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: EditorSortState.java */
/* loaded from: classes11.dex */
public final class b extends ee6<EditorSortUIController> implements EditorSortUIController.c {
    public final int l;
    public final List<i9a> m;
    @VisibleForTesting(otherwise = 2)
    public boolean n = false;
    public long o = -1;
    public Runnable p;

    public b(Context context, EditorControlView editorControlView, int i, List<i9a> list) {
        super("EditorSortState", context, editorControlView);
        this.l = i;
        this.m = list;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void M(boolean z) {
        if (!z) {
            O();
        }
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void N() {
        super.N();
        this.g.c(false);
        this.n = false;
        this.f.O(true);
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void O() {
        super.O();
        if (this.n) {
            r0(OperationType.SORT);
            ch6 ch6 = this.f;
            ch6.O(true);
            s0(ch6.B(), true);
        }
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void P() {
        super.P();
        this.n = false;
        ch6 ch6 = this.f;
        ch6.n0();
        if (this.o < 0) {
            this.o = ch6.B();
        }
        Runnable runnable = this.p;
        if (runnable != null) {
            runnable.run();
        }
    }

    /* Return type fixed from 'com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController' to match base method */
    @Override // com.oplus.aiunit.vision.ee6
    public final EditorSortUIController Q() {
        long j;
        kg8.b("EditorSortState", 3, "[createUIController] mInitialClipIndex = " + this.l);
        ArrayList arrayList = new ArrayList();
        ch6 ch6 = this.f;
        if (ch6 == null) {
            kg8.o("EditorSortState", "editor engine is null", null);
        } else {
            MeicamTimeline t = ch6.t();
            if (t == null) {
                kg8.o("EditorSortState", "timeline is null", null);
            } else {
                spa videoTrack = t.getVideoTrack(0);
                if (videoTrack == null) {
                    kg8.o("EditorSortState", "video track is null", null);
                } else {
                    for (ipa ipa : videoTrack.s()) {
                        if (ipa != null) {
                            boolean z = true;
                            if (ipa.a() != 1 || ipa.r0()) {
                                z = false;
                            }
                            if (z) {
                                j = 0;
                            } else {
                                j = ipa.s();
                            }
                            arrayList.add(new uc3(ipa.getFilePath(), ipa.getDuration(), j));
                        }
                    }
                }
            }
        }
        EditorSortUIController editorSortUIController = new EditorSortUIController(this.b, this.c, this, this.l, arrayList);
        editorSortUIController.w = this;
        return editorSortUIController;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void R() {
        super.R();
        this.p = null;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final PageLevelEnum X() {
        return PageLevelEnum.PAGE_LEVEL_SECOND;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void j0(long j) {
        int i;
        EditorSortUIController editorSortUIController = (EditorSortUIController) this.f3646a;
        ee6 ee6 = editorSortUIController.e;
        if (ee6 == null) {
            kg8.j(3, "EditorSortUIController", "[updatePlayingIndex] mEditorState is null");
        } else {
            List<ipa> U = ((b) ee6).U();
            if (U != null) {
                int i2 = editorSortUIController.A.e;
                if (editorSortUIController.B == null) {
                    editorSortUIController.B = U.get(i2);
                }
                if (j < editorSortUIController.B.getInPoint() || j >= editorSortUIController.B.getOutPoint()) {
                    for (int i3 = 0; i3 < U.size(); i3++) {
                        ipa ipa = U.get(i3);
                        if ((j >= ipa.getInPoint() && j < ipa.getOutPoint()) || (i3 == U.size() - 1 && j == ipa.getOutPoint())) {
                            editorSortUIController.B = ipa;
                            i = i3;
                            break;
                        }
                    }
                }
                i = i2;
                if (i != editorSortUIController.A.e) {
                    StringBuilder sb = new StringBuilder("[updatePlayingIndex] currentIndex = ");
                    u61.b(sb, editorSortUIController.A.e, ", playingIndex = ", i, ", position =");
                    sb.append(j);
                    kg8.b("EditorSortUIController", 3, sb.toString());
                    editorSortUIController.k0(j, editorSortUIController.B.getInPoint(), true, i);
                }
            }
        }
        editorSortUIController.t.post(new fr6(editorSortUIController, j, 0));
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void k0(boolean z) {
        ((EditorSortUIController) this.f3646a).B = null;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void l0() {
        ((EditorSortUIController) this.f3646a).B = null;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void o0() {
        int i;
        List<ipa> U = U();
        int i2 = ((EditorSortUIController) this.f3646a).A.e;
        if (U == null || i2 >= U.size() || i2 < 0) {
            kg8.l("EditorSortState", 3, "[playbackTimeline] play error", null);
            return;
        }
        ipa ipa = U.get(i2);
        ch6 ch6 = this.f;
        long B = ch6.B();
        int i3 = 0;
        while (true) {
            if (i3 >= U.size()) {
                i = i2;
                break;
            }
            ipa ipa2 = U.get(i3);
            if (B >= ipa2.getInPoint() && B <= ipa2.getOutPoint()) {
                i = i3;
                ipa = ipa2;
                break;
            }
            i3++;
        }
        if (ipa != null) {
            if (i == U.size() - 1 && B >= ch6.t().getDuration() - 110000) {
                B = ipa.getInPoint();
            }
            ch6.m0(B, -1);
            ((EditorSortUIController) this.f3646a).k0(B, ipa.getInPoint(), false, i);
        }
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
