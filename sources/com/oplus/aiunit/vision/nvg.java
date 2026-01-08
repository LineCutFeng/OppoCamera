package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSlotForceMediumQualityThumbnailHelper.kt */
/* loaded from: classes9.dex */
public final class nvg extends Lambda implements Function0<String> {
    final /* synthetic */ String $currentMediaItemPath;
    final /* synthetic */ PhotoItemViewData $itemViewData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nvg(PhotoItemViewData photoItemViewData, String str) {
        super(0);
        this.$itemViewData = photoItemViewData;
        this.$currentMediaItemPath = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("isNeedForceTransition isNeedForceTransition = true，filePath = ");
        xr4.c(que.b, this.$itemViewData.f, sb, ", mediaType = ");
        sb.append(this.$itemViewData.i);
        sb.append(" , id = ");
        sb.append(this.$itemViewData.c);
        sb.append(" , currentMediaItemPath = ");
        return q15.a(sb, this.$currentMediaItemPath, ' ');
    }
}
