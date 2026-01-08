package com.oplus.aiunit.vision;

import android.view.animation.PathInterpolator;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class mog extends Lambda implements Function0<String> {
    final /* synthetic */ List<Integer> $neighborSlot;
    final /* synthetic */ PhotoPagerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mog(PhotoPagerSection photoPagerSection, List<Integer> list) {
        super(0);
        this.this$0 = photoPagerSection;
        this.$neighborSlot = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[invalidateFocusNeighborSlotsIfNeeded] invalidate, currentFocus = ");
        PhotoPagerSection photoPagerSection = this.this$0;
        PathInterpolator pathInterpolator = PhotoPagerSection.X;
        sb.append(photoPagerSection.W());
        sb.append(", neighborSlot = ");
        sb.append(this.$neighborSlot);
        return sb.toString();
    }
}
