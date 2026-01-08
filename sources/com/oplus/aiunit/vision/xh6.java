package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.video.business.exportolive.EditorExportOliveUIController;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorExportOliveUIController.kt */
/* loaded from: classes11.dex */
public final class xh6 extends Lambda implements Function0<String> {
    final /* synthetic */ wcj $saveVideoData;
    final /* synthetic */ EditorExportOliveUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xh6(wcj wcj, EditorExportOliveUIController editorExportOliveUIController) {
        super(0);
        this.$saveVideoData = wcj;
        this.this$0 = editorExportOliveUIController;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[done] newTask videoData=" + this.$saveVideoData + ", coverTime=" + this.this$0.y;
    }
}
