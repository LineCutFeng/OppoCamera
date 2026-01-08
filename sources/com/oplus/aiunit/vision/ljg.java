package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageManagementViewModel.kt */
/* loaded from: classes8.dex */
public final class ljg extends Lambda implements Function0<String> {
    final /* synthetic */ PhotoItemViewData $focusItemViewData;
    final /* synthetic */ int $triggerMediaId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ljg(int i, PhotoItemViewData photoItemViewData) {
        super(0);
        this.$triggerMediaId = i;
        this.$focusItemViewData = photoItemViewData;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[notifyCameraPhotoLoadingCompletedIfNeed] triggerMediaId = ");
        sb.append(this.$triggerMediaId);
        sb.append(", focusSlotMediaId = ");
        return cic.a(sb, this.$focusItemViewData.d, ". return");
    }
}
