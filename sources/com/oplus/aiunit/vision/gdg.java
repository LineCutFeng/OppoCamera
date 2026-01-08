package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.photomenu.PhotoMenuSection;
import com.oplus.gallery.photo_page.viewmodel.details.DetailsPanelTransitionStatus;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuSection.kt */
/* loaded from: classes9.dex */
public final class gdg extends Lambda implements Function1<DetailsPanelTransitionStatus, Unit> {
    final /* synthetic */ PhotoMenuSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gdg(PhotoMenuSection photoMenuSection) {
        super(1);
        this.this$0 = photoMenuSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(DetailsPanelTransitionStatus detailsPanelTransitionStatus) {
        invoke(detailsPanelTransitionStatus);
        return Unit.INSTANCE;
    }

    public final void invoke(DetailsPanelTransitionStatus detailsPanelTransitionStatus) {
        if (detailsPanelTransitionStatus == DetailsPanelTransitionStatus.EnterStart) {
            PhotoMenuSection photoMenuSection = this.this$0;
            photoMenuSection.s = photoMenuSection.r;
            photoMenuSection.p0();
        } else {
            this.this$0.s = null;
        }
        if (detailsPanelTransitionStatus == DetailsPanelTransitionStatus.ExitEnd) {
            this.this$0.p0();
        }
    }
}
