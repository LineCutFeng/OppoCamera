package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.widget.SuperTextSelectionLayout;
import com.oplus.gallery.photo_page.ui.section.supertext.PhotoSuperTextSection;
import com.oplus.gallery.photopager.viewpager.widget.ViewPager;

/* compiled from: PhotoSuperTextSection.kt */
/* loaded from: classes9.dex */
public final class ryg extends ViewPager.g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoSuperTextSection f9694a;

    public ryg(PhotoSuperTextSection photoSuperTextSection) {
        this.f9694a = photoSuperTextSection;
    }

    @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.g
    public final void a(int i) {
        SuperTextSelectionLayout superTextSelectionLayout;
        if (i == 0 && (superTextSelectionLayout = this.f9694a.d) != null && superTextSelectionLayout.b()) {
            superTextSelectionLayout.h.setTextHandlerVisibility(true);
        }
    }
}
