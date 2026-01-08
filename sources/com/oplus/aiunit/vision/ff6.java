package com.oplus.aiunit.vision;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.video.business.canvas.EditorCanvasUIController;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorCanvasUIController.kt */
/* loaded from: classes11.dex */
public final class ff6 extends Lambda implements Function0<ConstraintLayout> {
    final /* synthetic */ EditorCanvasUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ff6(EditorCanvasUIController editorCanvasUIController) {
        super(0);
        this.this$0 = editorCanvasUIController;
    }

    @Override // kotlin.jvm.functions.Function0
    public final ConstraintLayout invoke() {
        return (ConstraintLayout) EditorCanvasUIController.j0(this.this$0, R$id.canvas_menu_container);
    }
}
