package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.aicomposition.bean.AiCompositionProgressStage;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionCapsuleView.kt */
/* loaded from: classes10.dex */
public final class ww extends Lambda implements Function0<String> {
    final /* synthetic */ long $currentTime;
    final /* synthetic */ AiCompositionProgressStage $newStage;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ww(AiCompositionProgressStage aiCompositionProgressStage, long j) {
        super(0);
        this.$newStage = aiCompositionProgressStage;
        this.$currentTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateStageSmoothly, 1, -> " + this.$newStage + " || cur: " + this.$currentTime;
    }
}
