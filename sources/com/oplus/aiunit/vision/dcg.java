package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuPreviewCheckActionRule.kt */
/* loaded from: classes8.dex */
public final class dcg extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isItemSelected;
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ PhotoItemViewData $viewData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dcg(PhotoItemViewData photoItemViewData, qlc qlc, boolean z) {
        super(0);
        this.$viewData = photoItemViewData;
        this.$mediaItem = qlc;
        this.$isItemSelected = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[execute] viewData:" + this.$viewData + " mediaItem:" + this.$mediaItem + " isItemSelected:" + this.$isItemSelected;
    }
}
