package com.oplus.gallery.photo_page.ui.section.photopagersection;

import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photopager.PhotoPager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class b extends Lambda implements Function0<Integer> {
    final /* synthetic */ PhotoPager $pager;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(PhotoPager photoPager) {
        super(0);
        this.$pager = photoPager;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        return Integer.valueOf(this.$pager.getContext().getResources().getDimensionPixelSize(R$dimen.photopage_exit_animation_damping_boundary));
    }
}
