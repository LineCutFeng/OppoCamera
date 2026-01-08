package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.app.sticker.EditorStickerUIController;
import com.oplus.gallery.pictureeditorpage.app.sticker.ui.StickerView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorStickerUIController.kt */
/* loaded from: classes10.dex */
public final class us6 extends Lambda implements Function0<String> {
    final /* synthetic */ EditorStickerUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public us6(EditorStickerUIController editorStickerUIController) {
        super(0);
        this.this$0 = editorStickerUIController;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("Added sticker num = ");
        StickerView stickerView = this.this$0.H;
        if (stickerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerView");
            stickerView = null;
        }
        sb.append(stickerView.getDrawableStack().size());
        return sb.toString();
    }
}
