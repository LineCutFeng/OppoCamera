package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoCoordinateLayoutInfoManager;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbLineContract.kt */
/* loaded from: classes9.dex */
public final class n2m extends Lambda implements Function0<String> {
    final /* synthetic */ int $anchorOffsetToRVCenter;
    final /* synthetic */ int $position;
    final /* synthetic */ PhotoCoordinateLayoutInfoManager.PresentationType $presentationType;
    final /* synthetic */ PhotoItemViewData $viewData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n2m(int i, PhotoCoordinateLayoutInfoManager.PresentationType presentationType, int i2, PhotoItemViewData photoItemViewData) {
        super(0);
        this.$position = i;
        this.$presentationType = presentationType;
        this.$anchorOffsetToRVCenter = i2;
        this.$viewData = photoItemViewData;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[generateDefaultAnchorLayoutInfo] position=" + this.$position + ", presentationType=" + this.$presentationType + ", anchorOffsetToRVCenter=" + this.$anchorOffsetToRVCenter + ", viewData=" + this.$viewData;
    }
}
