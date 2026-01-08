package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.SparseArray;
import com.oplus.gallery.videoeditorpage.abilities.editengine.interfaces.ScrollMode;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.base.PageLevelEnum;
import com.oplus.gallery.videoeditorpage.video.business.output.OperationType;
import com.oplus.gallery.videoeditorpage.video.business.speeder.EditorSpeederUIController;
import com.oplus.gallery.videoeditorpage.video.business.speeder.EditorSpeederVM;
import com.oplus.gallery.videoeditorpage.video.business.track.config.EditorTrackScene;
import com.oplus.gallery.videoeditorpage.video.business.trim.OperatorType;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorSpeederState.kt */
/* loaded from: classes11.dex */
public final class mr6 extends du6<EditorSpeederUIController> {
    public final igm w;
    public final List<i9a> x;

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.i9a> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mr6(Context context, EditorControlView editorControlView, igm igm, List<? extends i9a> list) {
        super("EditorSpeederState", context, editorControlView, new WeakReference(igm));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editorControlView, "editorControlView");
        Intrinsics.checkNotNullParameter(igm, "timelineViewModel");
        this.w = igm;
        this.x = list;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void N() {
        EditorSpeederVM q0 = ((EditorSpeederUIController) this.f3646a).q0();
        if (!q0.D()) {
            q0.f15801a.c(false);
            ch6 ch6 = q0.b;
            ch6.a0(0, ch6.B());
        }
        ch6 ch62 = this.f;
        if (ch62 != null) {
            ch62.o0();
        }
        super.N();
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void O() {
        EditorSpeederVM q0 = ((EditorSpeederUIController) this.f3646a).q0();
        if (!q0.D()) {
            List<i9a> list = q0.e;
            if (list != null) {
                for (i9a i9a : list) {
                    if (i9a != null) {
                        i9a.a(q0.b.t(), OperatorType.SPEED);
                    }
                }
            }
            q0.f15801a.d(OperationType.SPEEDER, null);
        }
        ch6 ch6 = this.f;
        if (ch6 != null) {
            ch6.o0();
        }
        super.O();
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void P() {
        super.P();
        v0();
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final EditorBaseUIController Q() {
        Context context = this.b;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        EditorControlView editorControlView = this.c;
        Intrinsics.checkNotNullExpressionValue(editorControlView, "mEditorControlView");
        jge jge = this.g;
        Intrinsics.checkNotNullExpressionValue(jge, "getOperationSaveHelper(...)");
        return new EditorSpeederUIController(context, editorControlView, this, jge, this.w, this.x);
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final EditorTrackScene V() {
        return EditorTrackScene.SPEED;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final PageLevelEnum X() {
        return PageLevelEnum.PAGE_LEVEL_SECOND;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void h0(ITimeline iTimeline, boolean z) {
        super.h0(iTimeline, z);
        if (iTimeline != null) {
            MeicamTimeline t = this.f.t();
            Intrinsics.checkNotNull(t);
            SparseArray<ArrayList<nc3>> J0 = J0(t);
            EditorSpeederUIController editorSpeederUIController = (EditorSpeederUIController) this.f3646a;
            editorSpeederUIController.getClass();
            Intrinsics.checkNotNullParameter(J0, "clips");
            editorSpeederUIController.j0(J0, ScrollMode.INVOCATION);
        }
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final boolean u0() {
        return false;
    }
}
