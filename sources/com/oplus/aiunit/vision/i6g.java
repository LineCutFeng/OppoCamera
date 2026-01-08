package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.details.PhotoInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuControlViewModel.kt */
/* loaded from: classes8.dex */
public final class i6g extends Lambda implements Function0<String> {
    final /* synthetic */ PhotoInfo $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i6g(PhotoInfo photoInfo) {
        super(0);
        this.$it = photoInfo;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[subscribeStatesFromViewModel] currentPhotoInfo=" + this.$it;
    }
}
