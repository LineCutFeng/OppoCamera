package com.oplus.aiunit.vision;

import android.view.animation.PathInterpolator;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class gpg extends Lambda implements Function0<String> {
    final /* synthetic */ lj5 $diffedPhotoViewDataSet;
    final /* synthetic */ PhotoPagerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gpg(PhotoPagerSection photoPagerSection, lj5 lj5) {
        super(0);
        this.this$0 = photoPagerSection;
        this.$diffedPhotoViewDataSet = lj5;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[updatePhotoPagerDataSet] focus=");
        PhotoPagerSection photoPagerSection = this.this$0;
        PathInterpolator pathInterpolator = PhotoPagerSection.X;
        sb.append(photoPagerSection.W());
        sb.append(", isAllDataChanged=");
        sb.append(this.$diffedPhotoViewDataSet.a());
        sb.append(", viewDataSetDiff=");
        sb.append(this.$diffedPhotoViewDataSet);
        return sb.toString();
    }
}
