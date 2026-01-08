package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class gjf extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isFirstFrameRendered;
    final /* synthetic */ boolean $isPhotoPagerVisible;
    final /* synthetic */ PhotoPageManagementViewModel.FirstFrameRenderingStatus $renderingStatus;
    final /* synthetic */ boolean $shouldHideIntegrationUITransition;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gjf(boolean z, boolean z2, boolean z3, PhotoPageManagementViewModel.FirstFrameRenderingStatus firstFrameRenderingStatus) {
        super(0);
        this.$shouldHideIntegrationUITransition = z;
        this.$isPhotoPagerVisible = z2;
        this.$isFirstFrameRendered = z3;
        this.$renderingStatus = firstFrameRenderingStatus;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[tryToHideIntegrationUITransition]shouldHideIntegrationUITransition=" + this.$shouldHideIntegrationUITransition + ",isPhotoPagerVisible=" + this.$isPhotoPagerVisible + ",isFirstFrameRendered=" + this.$isFirstFrameRendered + ", renderingStatus=" + this.$renderingStatus;
    }
}
