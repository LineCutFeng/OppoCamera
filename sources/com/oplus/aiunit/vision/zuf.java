package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.details.collaborator.contract.PanelContractEffectState;
import com.oplus.gallery.photo_page.ui.section.googlelens.PhotoGoogleLensSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoGoogleLensSection.kt */
/* loaded from: classes9.dex */
public final class zuf extends Lambda implements Function1<PanelContractEffectState, Unit> {
    final /* synthetic */ PhotoGoogleLensSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zuf(PhotoGoogleLensSection photoGoogleLensSection) {
        super(1);
        this.this$0 = photoGoogleLensSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PanelContractEffectState panelContractEffectState) {
        invoke(panelContractEffectState);
        return Unit.INSTANCE;
    }

    public final void invoke(PanelContractEffectState panelContractEffectState) {
        PhotoGoogleLensSection photoGoogleLensSection = this.this$0;
        if (photoGoogleLensSection.d != null) {
            PhotoGoogleLensSection.e0(photoGoogleLensSection, null, true, 1);
        }
    }
}
