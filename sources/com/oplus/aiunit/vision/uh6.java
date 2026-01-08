package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.videoeditorpage.video.business.exportolive.EditorExportOliveUIController;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorExportOliveState.kt */
/* loaded from: classes11.dex */
public final class uh6 extends ee6<EditorExportOliveUIController> {
    public final Context l;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uh6(BaseActivity baseActivity, EditorControlView editorControlView) {
        super("EditorExportOliveState", baseActivity, editorControlView);
        Intrinsics.checkNotNullParameter(baseActivity, "context");
        Intrinsics.checkNotNullParameter(editorControlView, "editorControlView");
        this.l = baseActivity;
    }

    /* Return type fixed from 'com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController' to match base method */
    @Override // com.oplus.aiunit.vision.ee6
    public final EditorExportOliveUIController Q() {
        ch6 ch6 = this.f;
        Intrinsics.checkNotNullExpressionValue(ch6, "getEditorEngine(...)");
        return new EditorExportOliveUIController(this.l, ch6, this);
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final boolean g0() {
        Context context = this.l;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.activity.BaseActivity");
        BaseActivity baseActivity = (BaseActivity) context;
        baseActivity.setResult(0);
        baseActivity.finish();
        return false;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final boolean u0() {
        return true;
    }
}
