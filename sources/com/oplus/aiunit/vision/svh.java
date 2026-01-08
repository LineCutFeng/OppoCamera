package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewWatermarkSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreviewWatermarkSection.kt */
/* loaded from: classes10.dex */
public final class svh extends Lambda implements Function0<Unit> {
    final /* synthetic */ PreviewWatermarkSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public svh(PreviewWatermarkSection previewWatermarkSection) {
        super(0);
        this.this$0 = previewWatermarkSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Function0<Unit> function0 = this.this$0.f;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
