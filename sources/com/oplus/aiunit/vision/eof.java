package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.details.transition.controller.DetailsTransitionController;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDetailsCardViewManager.kt */
/* loaded from: classes9.dex */
public final class eof extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $displayStateChanged;
    final /* synthetic */ DetailsTransitionController.DisplayState $state;
    final /* synthetic */ dof this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eof(DetailsTransitionController.DisplayState displayState, dof dof, boolean z) {
        super(0);
        this.$state = displayState;
        this.this$0 = dof;
        this.$displayStateChanged = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "processDisplayStateChange state " + this.$state + ", last state " + this.this$0.q + ", displayStateChanged " + this.$displayStateChanged;
    }
}
