package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuPreviewSelectActionRule.kt */
/* loaded from: classes8.dex */
public final class fcg extends Lambda implements Function0<String> {
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ PhotoItemViewData $viewData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fcg(PhotoItemViewData photoItemViewData, qlc qlc) {
        super(0);
        this.$viewData = photoItemViewData;
        this.$mediaItem = qlc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[execute] viewData:" + this.$viewData + " mediaItem:" + this.$mediaItem;
    }
}
