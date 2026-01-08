package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSlotLoadingProxy.kt */
/* loaded from: classes9.dex */
public final class fwg extends Lambda implements Function0<String> {
    final /* synthetic */ PhotoItemViewData $itemViewData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fwg(PhotoItemViewData photoItemViewData) {
        super(0);
        this.$itemViewData = photoItemViewData;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[setAlternativeThumbnailToSlotIfNeed] set alterThumb to photoSlot to prevent black flashing! itemViewData=" + this.$itemViewData;
    }
}
