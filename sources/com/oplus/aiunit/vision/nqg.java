package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.DynamicVisibility;
import com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPlaybackSection.kt */
/* loaded from: classes9.dex */
public final class nqg extends Lambda implements Function0<Unit> {
    final /* synthetic */ jj5 $it;
    final /* synthetic */ PhotoPlaybackSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nqg(jj5 jj5, PhotoPlaybackSection photoPlaybackSection) {
        super(0);
        this.$it = jj5;
        this.this$0 = photoPlaybackSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        PhotoItemViewData photoItemViewData;
        jj5 jj5 = this.$it;
        boolean z = false;
        if (!(jj5 == null || (photoItemViewData = jj5.b) == null || !(!photoItemViewData.n()))) {
            z = true;
        }
        if (z) {
            PhotoPlaybackSection photoPlaybackSection = this.this$0;
            DynamicVisibility dynamicVisibility = DynamicVisibility.HIDE_IMMEDIATELY;
            int i = PhotoPlaybackSection.B;
            photoPlaybackSection.h0(dynamicVisibility);
            PhotoPlaybackSection.a0(this.this$0).T().q("playback", true);
            return;
        }
        PhotoPlaybackSection photoPlaybackSection2 = this.this$0;
        int i2 = PhotoPlaybackSection.B;
        photoPlaybackSection2.c0();
    }
}
