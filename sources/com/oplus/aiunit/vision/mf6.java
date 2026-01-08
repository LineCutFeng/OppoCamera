package com.oplus.aiunit.vision;

import android.util.Size;
import com.oplus.gallery.videoeditorpage.video.business.canvas.EditorCanvasVM;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorCanvasVM.kt */
/* loaded from: classes11.dex */
public final class mf6 extends Lambda implements Function0<String> {
    final /* synthetic */ Size $newSize;
    final /* synthetic */ dfi $ratioOption;
    final /* synthetic */ EditorCanvasVM this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mf6(dfi dfi, EditorCanvasVM editorCanvasVM, Size size) {
        super(0);
        this.$ratioOption = dfi;
        this.this$0 = editorCanvasVM;
        this.$newSize = size;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyRatioOptionChanged]: aspectRatio=" + this.$ratioOption.b + " originalSize=" + this.this$0.f15713a.z() + " newSize=" + this.$newSize;
    }
}
