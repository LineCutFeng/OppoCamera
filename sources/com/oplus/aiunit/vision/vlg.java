package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageTransitionAdapter.kt */
/* loaded from: classes9.dex */
public final class vlg extends Lambda implements Function0<String> {
    final /* synthetic */ PhotoItemViewData $itemViewData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vlg(PhotoItemViewData photoItemViewData) {
        super(0);
        this.$itemViewData = photoItemViewData;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getFocusPagerThumbnailFromStartLoadContent] loaded drawable is null, show default drawable, viewData=" + this.$itemViewData;
    }
}
