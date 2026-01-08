package com.oplus.aiunit.vision;

import androidx.graphics.opengl.GLFrameBufferRenderer;
import com.oplus.gallery.photoeditor.editingvvm.preview.EditingSurfaceView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditingSurfaceView.kt */
/* loaded from: classes10.dex */
public final class x96 extends Lambda implements Function0<Unit> {
    final /* synthetic */ EditingSurfaceView this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x96(EditingSurfaceView editingSurfaceView) {
        super(0);
        this.this$0 = editingSurfaceView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        GLFrameBufferRenderer gLFrameBufferRenderer = this.this$0.c;
        if (gLFrameBufferRenderer != null) {
            gLFrameBufferRenderer.releaseFrameBuffer();
        }
    }
}
