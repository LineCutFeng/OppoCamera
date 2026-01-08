package com.oplus.aiunit.vision;

import android.view.animation.PathInterpolator;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class epg extends Lambda implements Function0<String> {
    final /* synthetic */ jj5 $diffedFocusViewData;
    final /* synthetic */ PhotoPagerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public epg(PhotoPagerSection photoPagerSection, jj5 jj5) {
        super(0);
        this.this$0 = photoPagerSection;
        this.$diffedFocusViewData = jj5;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[updateFocusSlotViewData] updating. currentFocus: ");
        PhotoPagerSection photoPagerSection = this.this$0;
        PathInterpolator pathInterpolator = PhotoPagerSection.X;
        sb.append(photoPagerSection.W());
        sb.append(" diff=");
        sb.append(this.$diffedFocusViewData);
        return sb.toString();
    }
}
