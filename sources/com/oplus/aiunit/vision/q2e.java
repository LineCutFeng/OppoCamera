package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.olive.OliveSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveSection.kt */
/* loaded from: classes10.dex */
public final class q2e extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function0<Unit> $nextAction;
    final /* synthetic */ OliveSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q2e(OliveSection oliveSection, Function0<Unit> function0) {
        super(0);
        this.this$0 = oliveSection;
        this.$nextAction = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        OliveSection oliveSection = this.this$0;
        doj doj = OliveSection.j0;
        w3e w3e = (w3e) han.b(oliveSection.j, "OliveVM/UiState");
        if (w3e != null) {
            w3e.l = true;
        }
        this.$nextAction.invoke();
    }
}
