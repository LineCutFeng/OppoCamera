package com.oplus.aiunit.vision;

import android.graphics.RectF;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.AiCompositionSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionSection.kt */
/* loaded from: classes10.dex */
public final class mz extends Lambda implements Function0<String> {
    final /* synthetic */ int $bottomOffset;
    final /* synthetic */ int $horizonOffset;
    final /* synthetic */ RectF $originPreviewArea;
    final /* synthetic */ int $topOffset;
    final /* synthetic */ AiCompositionSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mz(RectF rectF, AiCompositionSection aiCompositionSection, int i, int i2, int i3) {
        super(0);
        this.$originPreviewArea = rectF;
        this.this$0 = aiCompositionSection;
        this.$horizonOffset = i;
        this.$topOffset = i2;
        this.$bottomOffset = i3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateFinalPreviewArea. origin:" + this.$originPreviewArea + ", final=" + this.this$0.u + ", horizonOffset=" + this.$horizonOffset + "topOffset=" + this.$topOffset + ", bottomOffset=" + this.$bottomOffset;
    }
}
