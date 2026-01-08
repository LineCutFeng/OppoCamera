package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSlotLoadingProxy.kt */
/* loaded from: classes9.dex */
public final class ixg extends Lambda implements Function0<String> {
    final /* synthetic */ PhotoItemViewData $itemData;
    final /* synthetic */ t7l $reply;
    final /* synthetic */ vvg this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ixg(PhotoItemViewData photoItemViewData, vvg vvg, t7l t7l) {
        super(0);
        this.$itemData = photoItemViewData;
        this.this$0 = vvg;
        this.$reply = t7l;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[tryUpdateViewData] ignore. itemData:");
        sb.append(this.$itemData);
        sb.append(", slotViewData.itemViewData:");
        vvg vvg = this.this$0;
        t7l t7l = this.$reply;
        vvg.getClass();
        sb.append(vvg.s(t7l).b);
        return sb.toString();
    }
}
