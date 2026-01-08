package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewOliveSection;
import com.oplus.gallery.pictureeditorpage.scene.Scene;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreviewOliveSection.kt */
/* loaded from: classes10.dex */
public final class kuh extends Lambda implements Function0<fq9> {
    final /* synthetic */ PreviewOliveSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kuh(PreviewOliveSection previewOliveSection) {
        super(0);
        this.this$0 = previewOliveSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final fq9 invoke() {
        fia invoke = this.this$0.c.invoke(Scene.HDR_IMAGE);
        if (invoke instanceof fq9) {
            return (fq9) invoke;
        }
        return null;
    }
}
