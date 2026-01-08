package com.oplus.aiunit.vision;

import com.oplus.gallery.business.renderer.olive.OLiveState;
import com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsInfoSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDetailsInfoSection.kt */
/* loaded from: classes9.dex */
public final class epf extends Lambda implements Function1<OLiveState, Unit> {
    final /* synthetic */ PhotoDetailsInfoSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public epf(PhotoDetailsInfoSection photoDetailsInfoSection) {
        super(1);
        this.this$0 = photoDetailsInfoSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(OLiveState oLiveState) {
        invoke(oLiveState);
        return Unit.INSTANCE;
    }

    public final void invoke(OLiveState oLiveState) {
        PhotoDetailsInfoSection photoDetailsInfoSection = this.this$0;
        PhotoDetailsInfoSection.b0(photoDetailsInfoSection, oLiveState, PhotoDetailsInfoSection.a0(photoDetailsInfoSection).M().g.getValue());
    }
}
