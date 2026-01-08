package com.oplus.gallery.videoeditorpage.video.business.replace;

import android.content.Context;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.du6;
import com.oplus.aiunit.vision.ipa;
import com.oplus.aiunit.vision.jp6;
import com.oplus.aiunit.vision.jw6;
import com.oplus.aiunit.vision.o7h;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.base.PageLevelEnum;
import com.oplus.gallery.videoeditorpage.video.business.replace.a;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorReplaceState.kt */
/* loaded from: classes11.dex */
public final class c extends du6<EditorReplaceUIController> {
    public final ITimeline w;
    public final ipa x;
    public final a.AbstractC1041a y;
    public final o7h z;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(EditorActivity editorActivity, EditorControlView editorControlView, MeicamTimeline meicamTimeline, ipa ipa, a.AbstractC1041a aVar, o7h o7h) {
        super("EditorReplaceState", editorActivity, editorControlView);
        Intrinsics.checkNotNullParameter(editorActivity, "context");
        Intrinsics.checkNotNullParameter(editorControlView, "editorControlView");
        Intrinsics.checkNotNullParameter(meicamTimeline, "replaceTimeline");
        Intrinsics.checkNotNullParameter(ipa, "editVideoClip");
        Intrinsics.checkNotNullParameter(aVar, "onSelectionListener");
        Intrinsics.checkNotNullParameter(o7h, "itemInfo");
        this.w = meicamTimeline;
        this.x = ipa;
        this.y = aVar;
        this.z = o7h;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void N() {
        EditorReplaceVM n0 = ((EditorReplaceUIController) this.f3646a).n0();
        ITimeline iTimeline = n0.g;
        ch6 ch6 = n0.f15776a;
        ch6.W(iTimeline, true);
        ch6.a0(0, n0.h);
        ch6.T(n0.i);
        super.N();
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void O() {
        EditorReplaceVM n0 = ((EditorReplaceUIController) this.f3646a).n0();
        long j = n0.j;
        long y = n0.y();
        o7h o7h = n0.c;
        jp6 jp6 = new jp6(j, y, 0, o7h.m);
        ch6 ch6 = n0.f15776a;
        ch6.W(n0.g, false);
        ch6.a0(0, n0.h);
        ((jw6) n0.e).a(o7h, jp6);
        ch6.T(n0.i);
        super.O();
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final EditorBaseUIController Q() {
        Context context = this.b;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        EditorControlView editorControlView = this.c;
        Intrinsics.checkNotNullExpressionValue(editorControlView, "getEditorControlView(...)");
        return new EditorReplaceUIController(context, editorControlView, this, this.w, this.z, this.x.H0(), this.y);
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final PageLevelEnum X() {
        return PageLevelEnum.PAGE_LEVEL_SECOND;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final Pair<Long, Long> Y(long j) {
        return new Pair<>(Long.valueOf(j), Long.valueOf(((EditorReplaceUIController) this.f3646a).n0().y()));
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final boolean e0() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final boolean u0() {
        return false;
    }
}
