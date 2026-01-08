package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoStrategyLookup.kt */
/* loaded from: classes9.dex */
public final class gyg extends Lambda implements Function0<String> {
    final /* synthetic */ PhotoItemViewData $focusItemViewData;
    final /* synthetic */ boolean $isSlotOliveSupport;
    final /* synthetic */ PhotoItemViewData $slotItemViewData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gyg(PhotoItemViewData photoItemViewData, PhotoItemViewData photoItemViewData2, boolean z) {
        super(0);
        this.$slotItemViewData = photoItemViewData;
        this.$focusItemViewData = photoItemViewData2;
        this.$isSlotOliveSupport = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[shouldLimitToThumbState] slot == 4K, slotItemViewData=" + this.$slotItemViewData + ", focusItemViewData=" + this.$focusItemViewData + ", isSlotOliveSupport=" + this.$isSlotOliveSupport;
    }
}
