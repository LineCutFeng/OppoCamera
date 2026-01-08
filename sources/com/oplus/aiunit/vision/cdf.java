package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoCommonViewModel.kt */
/* loaded from: classes7.dex */
public final class cdf extends Lambda implements Function0<String> {
    final /* synthetic */ PhotoItemViewData $draggingViewData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cdf(PhotoItemViewData photoItemViewData) {
        super(0);
        this.$draggingViewData = photoItemViewData;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyStartDragAndDrop] draggingViewData: " + this.$draggingViewData;
    }
}
