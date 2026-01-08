package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeSection.kt */
/* loaded from: classes10.dex */
public final class c5 extends Lambda implements Function0<Unit> {
    final /* synthetic */ wn7 $faceFrame;
    final /* synthetic */ AIBestTakeSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c5(AIBestTakeSection aIBestTakeSection, wn7 wn7) {
        super(0);
        this.this$0 = aIBestTakeSection;
        this.$faceFrame = wn7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        AIBestTakeSection aIBestTakeSection = this.this$0;
        doj doj = AIBestTakeSection.l0;
        han.e(aIBestTakeSection.j, "AIBestTakeVM/SelectTarget", this.$faceFrame);
    }
}
