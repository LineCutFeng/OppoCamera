package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.aicomposition.bean.AiCompositionProgressStage;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.AiCompositionCapsuleView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionCapsuleView.kt */
/* loaded from: classes10.dex */
public final class yw extends Lambda implements Function0<Unit> {
    final /* synthetic */ AiCompositionProgressStage $newStage;
    final /* synthetic */ AiCompositionCapsuleView this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yw(AiCompositionCapsuleView aiCompositionCapsuleView, AiCompositionProgressStage aiCompositionProgressStage) {
        super(0);
        this.this$0 = aiCompositionCapsuleView;
        this.$newStage = aiCompositionProgressStage;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        AiCompositionCapsuleView aiCompositionCapsuleView = this.this$0;
        AiCompositionProgressStage aiCompositionProgressStage = this.$newStage;
        int i = AiCompositionCapsuleView.y;
        aiCompositionCapsuleView.o(aiCompositionProgressStage);
    }
}
