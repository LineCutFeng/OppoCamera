package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.video.business.output.EditorSaveUIController;
import com.oplus.gallery.videoeditorpage.widget.SquareProgressBar;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorSaveUIController.kt */
/* loaded from: classes11.dex */
public final class yq6 extends Lambda implements Function0<SquareProgressBar> {
    final /* synthetic */ EditorSaveUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yq6(EditorSaveUIController editorSaveUIController) {
        super(0);
        this.this$0 = editorSaveUIController;
    }

    @Override // kotlin.jvm.functions.Function0
    public final SquareProgressBar invoke() {
        return (SquareProgressBar) EditorSaveUIController.j0(this.this$0, R$id.save_progress_bar);
    }
}
