package com.oplus.aiunit.vision;

import android.view.animation.PathInterpolator;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photopager.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class vog extends Lambda implements Function0<String> {
    final /* synthetic */ d.c $newStatus;
    final /* synthetic */ d.c $oldStatus;
    final /* synthetic */ int $slot;
    final /* synthetic */ PhotoPagerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vog(int i, PhotoPagerSection photoPagerSection, d.c cVar, d.c cVar2) {
        super(0);
        this.$slot = i;
        this.this$0 = photoPagerSection;
        this.$oldStatus = cVar;
        this.$newStatus = cVar2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[updateFirstFrameRenderedStatus] slot=");
        sb.append(this.$slot);
        sb.append(", currentFocus=");
        PhotoPagerSection photoPagerSection = this.this$0;
        PathInterpolator pathInterpolator = PhotoPagerSection.X;
        sb.append(photoPagerSection.W());
        sb.append(", oldStatus=");
        sb.append(this.$oldStatus);
        sb.append(", newStatus=");
        sb.append(this.$newStatus);
        return sb.toString();
    }
}
