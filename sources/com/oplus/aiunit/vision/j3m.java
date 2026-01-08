package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbLineContract.kt */
/* loaded from: classes9.dex */
public final class j3m extends Lambda implements Function0<String> {
    final /* synthetic */ int $currentPosition;
    final /* synthetic */ int $position;
    final /* synthetic */ PhotoItemViewData $viewData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j3m(int i, int i2, PhotoItemViewData photoItemViewData) {
        super(0);
        this.$position = i;
        this.$currentPosition = i2;
        this.$viewData = photoItemViewData;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[performClickItem] position=" + this.$position + ", currentPosition=" + this.$currentPosition + ", viewData=" + this.$viewData;
    }
}
