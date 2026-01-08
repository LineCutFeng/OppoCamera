package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.vvg;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSlotLoadingProxy.kt */
/* loaded from: classes9.dex */
public final class wvg extends Lambda implements Function0<String> {
    final /* synthetic */ vvg.b $bindDataRequest;
    final /* synthetic */ PhotoItemViewData $itemData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wvg(PhotoItemViewData photoItemViewData, vvg.b bVar) {
        super(0);
        this.$itemData = photoItemViewData;
        this.$bindDataRequest = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[handleBindDataRequest] invalid slot, position=" + this.$itemData.b + ", requestSlot=" + this.$bindDataRequest.a();
    }
}
