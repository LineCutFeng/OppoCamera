package com.oplus.aiunit.vision;

import android.util.Size;
import com.oplus.gallery.videoeditorpage.video.business.exportolive.EditorExportOliveUIController;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorExportOliveUIController.kt */
/* loaded from: classes11.dex */
public final class wh6 extends Lambda implements Function0<String> {
    final /* synthetic */ Size $srcSize;
    final /* synthetic */ float $targetFps;
    final /* synthetic */ Size $targetSize;
    final /* synthetic */ EditorExportOliveUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wh6(Size size, Size size2, float f, EditorExportOliveUIController editorExportOliveUIController) {
        super(0);
        this.$targetSize = size;
        this.$srcSize = size2;
        this.$targetFps = f;
        this.this$0 = editorExportOliveUIController;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[done] targetSize=" + this.$targetSize + ", srcSize=" + this.$srcSize + ", targetFps=" + this.$targetFps + ", srcFps=" + this.this$0.s.t().getNodeFps();
    }
}
