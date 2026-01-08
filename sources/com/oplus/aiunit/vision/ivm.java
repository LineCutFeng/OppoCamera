package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.transition.TransitionSection;
import com.oplus.gallery.photoeditor.editingvvm.transition.TransitionState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransitionSection.kt */
/* loaded from: classes10.dex */
public final class ivm extends Lambda implements Function0<Unit> {
    final /* synthetic */ TransitionSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ivm(TransitionSection transitionSection) {
        super(0);
        this.this$0 = transitionSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        TransitionSection transitionSection = this.this$0;
        doj doj = TransitionSection.y;
        han.e(transitionSection.j, "TransitionVM/TransitionStateChanged", TransitionState.ENTER_START);
    }
}
