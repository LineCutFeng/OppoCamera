package com.oplus.aiunit.vision;

import androidx.lifecycle.ViewModelProvider;
import com.oplus.gallery.videoeditorpage.video.business.canvas.EditorCanvasUIController;
import com.oplus.gallery.videoeditorpage.video.business.canvas.EditorCanvasVM;
import com.oplus.gallery.videoeditorpage.video.business.canvas.EditorCanvasVMFactory;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorCanvasUIController.kt */
/* loaded from: classes11.dex */
public final class jf6 extends Lambda implements Function0<EditorCanvasVM> {
    final /* synthetic */ EditorCanvasUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jf6(EditorCanvasUIController editorCanvasUIController) {
        super(0);
        this.this$0 = editorCanvasUIController;
    }

    @Override // kotlin.jvm.functions.Function0
    public final EditorCanvasVM invoke() {
        ch6 ch6 = this.this$0.e.f;
        Intrinsics.checkNotNullExpressionValue(ch6, "getEditorEngine(...)");
        jge jge = this.this$0.e.g;
        Intrinsics.checkNotNullExpressionValue(jge, "getOperationSaveHelper(...)");
        return (EditorCanvasVM) new ViewModelProvider(this.this$0, new EditorCanvasVMFactory(ch6, jge)).get(EditorCanvasVM.class);
    }
}
