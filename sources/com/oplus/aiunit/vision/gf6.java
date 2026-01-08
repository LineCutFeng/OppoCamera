package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.video.business.canvas.EditorCanvasUIController;
import com.oplus.gallery.videoeditorpage.widget.colorpicker.ColorPickerView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorCanvasUIController.kt */
/* loaded from: classes11.dex */
public final class gf6 extends Lambda implements Function0<ColorPickerView> {
    final /* synthetic */ EditorCanvasUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gf6(EditorCanvasUIController editorCanvasUIController) {
        super(0);
        this.this$0 = editorCanvasUIController;
    }

    @Override // kotlin.jvm.functions.Function0
    public final ColorPickerView invoke() {
        return (ColorPickerView) EditorCanvasUIController.j0(this.this$0, R$id.canvas_color_picker);
    }
}
