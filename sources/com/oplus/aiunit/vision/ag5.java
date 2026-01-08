package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.details.transition.controller.DetailsTransitionController;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DetailsTransitionController.kt */
/* loaded from: classes9.dex */
public final class ag5 extends Lambda implements Function0<String> {
    final /* synthetic */ DetailsTransitionController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ag5(DetailsTransitionController detailsTransitionController) {
        super(0);
        this.this$0 = detailsTransitionController;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onPositionUpdate] hashCode = " + this.this$0.hashCode() + ", transitionProgress = " + this.this$0.h;
    }
}
