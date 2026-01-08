package com.oplus.aiunit.vision;

import android.view.Choreographer;
import com.oplus.gallery.photo_page.ui.section.details.collaborator.contract.PanelContractEffectState;
import com.oplus.gallery.photo_page.ui.section.photomenu.PhotoMenuSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuSection.kt */
/* loaded from: classes9.dex */
public final class ldg extends Lambda implements Function1<PanelContractEffectState, Unit> {
    final /* synthetic */ PhotoMenuSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ldg(PhotoMenuSection photoMenuSection) {
        super(1);
        this.this$0 = photoMenuSection;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$0(PhotoMenuSection photoMenuSection, long j) {
        Intrinsics.checkNotNullParameter(photoMenuSection, "this$0");
        photoMenuSection.j0().v();
        photoMenuSection.g0().n();
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PanelContractEffectState panelContractEffectState) {
        invoke(panelContractEffectState);
        return Unit.INSTANCE;
    }

    public final void invoke(PanelContractEffectState panelContractEffectState) {
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: com.oplus.aiunit.vision.kdg
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                ldg.invoke$lambda$0(PhotoMenuSection.this, j);
            }
        });
    }
}
