package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsInfoSection;
import com.oplus.gallery.photo_page.ui.section.details.collaborator.contract.PanelContractEffectState;
import com.oplus.gallery.photo_page.widget.PhotoAnimatedReplacementView;
import com.oplus.gallery.photo_page.widget.infotag.PhotoTagContainer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDetailsInfoSection.kt */
/* loaded from: classes9.dex */
public final class wof extends Lambda implements Function1<PanelContractEffectState, Unit> {
    final /* synthetic */ PhotoDetailsInfoSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wof(PhotoDetailsInfoSection photoDetailsInfoSection) {
        super(1);
        this.this$0 = photoDetailsInfoSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PanelContractEffectState panelContractEffectState) {
        invoke(panelContractEffectState);
        return Unit.INSTANCE;
    }

    public final void invoke(PanelContractEffectState panelContractEffectState) {
        PhotoTagContainer photoTagContainer;
        View currentContent;
        View currentContent2;
        PhotoDetailsInfoSection photoDetailsInfoSection = this.this$0;
        PanelContractEffectState value = photoDetailsInfoSection.D().I().t.getValue();
        if (value != null && (photoTagContainer = photoDetailsInfoSection.f) != null && photoTagContainer.getCurrentContent() != null) {
            if (value == PanelContractEffectState.EXPAND_EFFECT_STARTED || value == PanelContractEffectState.COLLAPSE_EFFECT_STOPPED) {
                PhotoTagContainer photoTagContainer2 = photoDetailsInfoSection.f;
                if (photoTagContainer2 != null && (currentContent2 = photoTagContainer2.getCurrentContent()) != null) {
                    PhotoAnimatedReplacementView.f(photoTagContainer2, currentContent2, null, null, 5);
                    return;
                }
                return;
            }
            PhotoTagContainer photoTagContainer3 = photoDetailsInfoSection.f;
            if (photoTagContainer3 != null && (currentContent = photoTagContainer3.getCurrentContent()) != null) {
                photoTagContainer3.h(currentContent, photoTagContainer3.f14652a, 1.0f, null);
            }
        }
    }
}
