package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageManagementViewModel.kt */
/* loaded from: classes8.dex */
public final class tjg extends Lambda implements Function0<String> {
    final /* synthetic */ PhotoItemViewData $newItem;
    final /* synthetic */ PhotoItemViewData $oldItem;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tjg(PhotoItemViewData photoItemViewData, PhotoItemViewData photoItemViewData2) {
        super(0);
        this.$newItem = photoItemViewData;
        this.$oldItem = photoItemViewData2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyPhotoRotationToIntegrationUITransitionIfNeeded] id=" + this.$newItem.d + ", rotation=(" + this.$oldItem.e() + " -> " + this.$newItem.e() + ')';
    }
}
