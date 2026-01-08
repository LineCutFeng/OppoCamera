package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.aicomposition.bean.AiCompositionProgressStage;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.AiCompositionCapsuleView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionCapsuleView.kt */
/* loaded from: classes10.dex */
public final class xw extends Lambda implements Function0<String> {
    final /* synthetic */ long $currentTime;
    final /* synthetic */ long $delayTime;
    final /* synthetic */ AiCompositionProgressStage $newStage;
    final /* synthetic */ AiCompositionCapsuleView this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xw(AiCompositionProgressStage aiCompositionProgressStage, long j, AiCompositionCapsuleView aiCompositionCapsuleView, long j2) {
        super(0);
        this.$newStage = aiCompositionProgressStage;
        this.$currentTime = j;
        this.this$0 = aiCompositionCapsuleView;
        this.$delayTime = j2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("updateStageSmoothly, 2, -> ");
        sb.append(this.$newStage);
        sb.append(" || cur: ");
        sb.append(this.$currentTime);
        sb.append(", lastUpdateTime:");
        sb.append(this.this$0.v);
        sb.append(" ||| delayTime: ");
        return mu7.a(sb, this.$delayTime, ' ');
    }
}
