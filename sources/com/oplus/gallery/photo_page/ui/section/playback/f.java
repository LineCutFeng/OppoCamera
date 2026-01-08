package com.oplus.gallery.photo_page.ui.section.playback;

import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPlaybackSection.kt */
/* loaded from: classes9.dex */
public final class f extends Lambda implements Function0<String> {
    final /* synthetic */ PhotoPageManagementViewModel.PageTransitionState $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f(PhotoPageManagementViewModel.PageTransitionState pageTransitionState) {
        super(0);
        this.$it = pageTransitionState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[setPlaybackUIController] redispatch photoPageTransitionState(" + this.$it + ") to controller";
    }
}
