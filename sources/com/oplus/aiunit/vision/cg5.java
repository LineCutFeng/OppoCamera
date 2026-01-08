package com.oplus.aiunit.vision;

import android.util.Size;
import com.oplus.gallery.photo_page.ui.section.details.transition.controller.DetailsTransitionController;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DetailsTransitionController.kt */
/* loaded from: classes9.dex */
public final class cg5 extends Lambda implements Function0<String> {
    final /* synthetic */ Size $size;
    final /* synthetic */ DetailsTransitionController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cg5(DetailsTransitionController detailsTransitionController, Size size) {
        super(0);
        this.this$0 = detailsTransitionController;
        this.$size = size;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onTransitionViewSizeChanged] hashCode = " + this.this$0.hashCode() + ", size = " + this.$size;
    }
}
