package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.videoeditorpage.video.business.canvas.EditorCanvasUIController;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorCanvasState.kt */
/* loaded from: classes11.dex */
public final class ef6 extends ee6<EditorCanvasUIController> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ef6(Context context, EditorControlView editorControlView) {
        super("EditorCanvasState", context, editorControlView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editorControlView, "editorControlView");
    }

    /* Return type fixed from 'com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController' to match base method */
    @Override // com.oplus.aiunit.vision.ee6
    public final EditorCanvasUIController Q() {
        Context context = this.b;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        EditorControlView editorControlView = this.c;
        Intrinsics.checkNotNullExpressionValue(editorControlView, "mEditorControlView");
        return new EditorCanvasUIController(context, editorControlView, this);
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void m0(long j) {
        EditorCanvasUIController editorCanvasUIController = (EditorCanvasUIController) this.f3646a;
        if (editorCanvasUIController != null && editorCanvasUIController.x) {
            editorCanvasUIController.x = false;
            ((jkd) editorCanvasUIController.t.getValue()).a(0);
        }
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final boolean u0() {
        return true;
    }
}
