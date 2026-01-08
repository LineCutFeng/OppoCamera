package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.details.collaborator.contract.PanelContractEffectState;
import com.oplus.gallery.photo_page.ui.section.playback.AlterPlaybackThumbProgressController;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlterPlaybackThumbProgressController.kt */
/* loaded from: classes9.dex */
public final class qq0 extends Lambda implements Function1<PanelContractEffectState, Unit> {
    final /* synthetic */ AlterPlaybackThumbProgressController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qq0(AlterPlaybackThumbProgressController alterPlaybackThumbProgressController) {
        super(1);
        this.this$0 = alterPlaybackThumbProgressController;
    }

    public static final void invoke$lambda$0(AlterPlaybackThumbProgressController alterPlaybackThumbProgressController) {
        Intrinsics.checkNotNullParameter(alterPlaybackThumbProgressController, "this$0");
        AlterPlaybackThumbProgressController.a(alterPlaybackThumbProgressController);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PanelContractEffectState panelContractEffectState) {
        invoke(panelContractEffectState);
        return Unit.INSTANCE;
    }

    public final void invoke(PanelContractEffectState panelContractEffectState) {
        AlterPlaybackThumbProgressController alterPlaybackThumbProgressController = this.this$0;
        alterPlaybackThumbProgressController.c.post(new lzj(alterPlaybackThumbProgressController, 7));
    }
}
