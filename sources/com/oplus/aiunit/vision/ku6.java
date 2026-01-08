package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.video.VideoClipPlaybackMode;
import com.oplus.gallery.videoeditorpage.video.business.base.PageLevelEnum;
import com.oplus.gallery.videoeditorpage.video.business.preview.EditorPreviewView;
import com.oplus.gallery.videoeditorpage.video.business.transform.EditorTransformUIController;
import com.oplus.gallery.videoeditorpage.video.business.transform.EditorTransformVM;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorTransformState.kt */
/* loaded from: classes11.dex */
public final class ku6 extends ee6<EditorTransformUIController> {
    public final ipa l;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ku6(Context context, EditorControlView editorControlView, ipa ipa) {
        super("EditorTransformState", context, editorControlView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editorControlView, "editorControlView");
        Intrinsics.checkNotNullParameter(ipa, "videoClip");
        this.l = ipa;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void N() {
        EditorTransformVM m0 = ((EditorTransformUIController) this.f3646a).m0();
        if (!m0.E()) {
            kg8.H("EditorTransformVM", 3, new fv6(m0));
        } else {
            m0.B(true);
        }
        super.N();
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void O() {
        ((EditorTransformUIController) this.f3646a).m0().F();
        super.O();
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void P() {
        super.P();
        v0();
    }

    /* Return type fixed from 'com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController' to match base method */
    @Override // com.oplus.aiunit.vision.ee6
    public final EditorTransformUIController Q() {
        Context context = this.b;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        EditorControlView editorControlView = this.c;
        Intrinsics.checkNotNullExpressionValue(editorControlView, "mEditorControlView");
        ch6 ch6 = this.f;
        Intrinsics.checkNotNullExpressionValue(ch6, "getEditorEngine(...)");
        View findViewById = p0().findViewById(R$id.engine_preview_layout);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        return new EditorTransformUIController(context, editorControlView, this, ch6, (EditorPreviewView) findViewById, this.l);
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final ITimeline S() {
        return ((EditorTransformUIController) this.f3646a).m0().r;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final PageLevelEnum X() {
        return PageLevelEnum.PAGE_LEVEL_SECOND;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final VideoClipPlaybackMode b0() {
        return VideoClipPlaybackMode.SINGLE_VIDEO_CLIP;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void m0(long j) {
        ((jkd) ((EditorTransformUIController) this.f3646a).A.getValue()).a(0);
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final boolean u0() {
        return false;
    }
}
