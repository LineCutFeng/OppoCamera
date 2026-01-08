package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.details.collaborator.contract.PanelContractEffectState;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoThumbLineSection.kt */
/* loaded from: classes9.dex */
public final class b0h extends Lambda implements Function1<PanelContractEffectState, Unit> {
    final /* synthetic */ PhotoThumbLineSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b0h(PhotoThumbLineSection photoThumbLineSection) {
        super(1);
        this.this$0 = photoThumbLineSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PanelContractEffectState panelContractEffectState) {
        invoke(panelContractEffectState);
        return Unit.INSTANCE;
    }

    public final void invoke(PanelContractEffectState panelContractEffectState) {
        Boolean value = PhotoThumbLineSection.b0(this.this$0).S().A.getValue();
        if (value == null) {
            value = Boolean.FALSE;
        }
        PhotoThumbLineSection.k0(this.this$0, "details_mode", false, !value.booleanValue(), 2);
    }
}
