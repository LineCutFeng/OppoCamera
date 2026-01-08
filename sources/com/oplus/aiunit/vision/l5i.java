package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.AiCompositionMaskView;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ProcessingUIController.kt */
/* loaded from: classes10.dex */
public final class l5i extends Lambda implements Function0<Unit> {
    final /* synthetic */ b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l5i(b bVar) {
        super(0);
        this.this$0 = bVar;
    }

    public static final void invoke$lambda$1$lambda$0(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "this$0");
        han.e(bVar.f14723a.K(), "OperatingVM/Action", new qde(R$id.editor_id_text_action_cancel));
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        b bVar = this.this$0;
        AiCompositionMaskView aiCompositionMaskView = bVar.b;
        if (aiCompositionMaskView != null) {
            aiCompositionMaskView.setHollowEnable(true);
            aiCompositionMaskView.b(aiCompositionMaskView.getResources().getDimension(R$dimen.photo_editor_ai_composition_coe_view_corner_radius));
            aiCompositionMaskView.post(new fz2(bVar, 4));
        }
    }
}
