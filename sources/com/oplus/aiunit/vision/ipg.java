package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.tjf;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photopager.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class ipg extends Lambda implements Function0<String> {
    final /* synthetic */ PhotoItemViewData $data;
    final /* synthetic */ tjf.e $info;
    final /* synthetic */ d.c $newRenderingStatus;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ipg(PhotoItemViewData photoItemViewData, tjf.e eVar, d.c cVar) {
        super(0);
        this.$data = photoItemViewData;
        this.$info = eVar;
        this.$newRenderingStatus = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateSpecialThumbnailLoadRequesterIfNeeded] data.mediaId: " + this.$data.d + ",info.mediaId: " + this.$info.f10381a + ", newRenderingStatus: " + this.$newRenderingStatus;
    }
}
