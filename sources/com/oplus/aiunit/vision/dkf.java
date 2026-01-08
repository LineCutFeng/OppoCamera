package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContentLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class dkf extends Lambda implements Function0<String> {
    final /* synthetic */ PhotoItemViewData $newViewData;
    final /* synthetic */ PhotoItemViewData $oldViewData;
    final /* synthetic */ tjf this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dkf(tjf tjf, PhotoItemViewData photoItemViewData, PhotoItemViewData photoItemViewData2) {
        super(0);
        this.this$0 = tjf;
        this.$oldViewData = photoItemViewData;
        this.$newViewData = photoItemViewData2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[releaseOldFocusThumbnailIfNeeded] focusSlot=" + e7j.g(this.this$0.c.H()) + ", oldViewData=" + this.$oldViewData + ", newViewData=" + this.$newViewData;
    }
}
