package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.video.business.output.EditorSaveUIController;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorSaveUIController.kt */
/* loaded from: classes11.dex */
public final class tq6 extends Lambda implements Function0<Integer> {
    final /* synthetic */ EditorSaveUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tq6(EditorSaveUIController editorSaveUIController) {
        super(0);
        this.this$0 = editorSaveUIController;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        return Integer.valueOf(this.this$0.c.getResources().getDimensionPixelSize(R$dimen.videoeditor_activity_save_background_bitmap_size));
    }
}
