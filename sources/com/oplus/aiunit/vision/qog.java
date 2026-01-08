package com.oplus.aiunit.vision;

import android.view.animation.PathInterpolator;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.gallery.photopager.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class qog extends Lambda implements Function0<String> {
    final /* synthetic */ d.c $focusSlotRenderingStatus;
    final /* synthetic */ PhotoPageManagementViewModel.FirstFrameRenderingStatus $newRenderingStatus;
    final /* synthetic */ PhotoPageManagementViewModel.FirstFrameRenderingStatus $oldRenderingStatus;
    final /* synthetic */ PhotoPagerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qog(PhotoPagerSection photoPagerSection, d.c cVar, PhotoPageManagementViewModel.FirstFrameRenderingStatus firstFrameRenderingStatus, PhotoPageManagementViewModel.FirstFrameRenderingStatus firstFrameRenderingStatus2) {
        super(0);
        this.this$0 = photoPagerSection;
        this.$focusSlotRenderingStatus = cVar;
        this.$oldRenderingStatus = firstFrameRenderingStatus;
        this.$newRenderingStatus = firstFrameRenderingStatus2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[notifyFirstFrameRenderedIfNeeded] currentFocus=");
        PhotoPagerSection photoPagerSection = this.this$0;
        PathInterpolator pathInterpolator = PhotoPagerSection.X;
        sb.append(photoPagerSection.W());
        sb.append(", focusSlotRenderingStatus=");
        sb.append(this.$focusSlotRenderingStatus);
        sb.append(", oldRenderingStatus=");
        sb.append(this.$oldRenderingStatus);
        sb.append(", newRenderingStatus=");
        sb.append(this.$newRenderingStatus);
        sb.append(", ");
        return sb.toString();
    }
}
