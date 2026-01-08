package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIRepairSection.kt */
/* loaded from: classes10.dex */
public final class of extends Lambda implements Function0<Unit> {
    final /* synthetic */ AIRepairSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public of(AIRepairSection aIRepairSection) {
        super(0);
        this.this$0 = aIRepairSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        AIRepairSection aIRepairSection = this.this$0;
        doj doj = AIRepairSection.y;
        han.e(aIRepairSection.j, "AIRepairVM/EffectEnd", Unit.INSTANCE);
    }
}
