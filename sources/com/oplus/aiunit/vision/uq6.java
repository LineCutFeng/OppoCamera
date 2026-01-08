package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.ui.SuitableSizeTextView;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.video.business.output.EditorSaveUIController;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorSaveUIController.kt */
/* loaded from: classes11.dex */
public final class uq6 extends Lambda implements Function0<SuitableSizeTextView> {
    final /* synthetic */ EditorSaveUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uq6(EditorSaveUIController editorSaveUIController) {
        super(0);
        this.this$0 = editorSaveUIController;
    }

    @Override // kotlin.jvm.functions.Function0
    public final SuitableSizeTextView invoke() {
        return (SuitableSizeTextView) EditorSaveUIController.j0(this.this$0, R$id.save_cancel_btn);
    }
}
