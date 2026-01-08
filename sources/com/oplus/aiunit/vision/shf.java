package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import com.oplus.gallery.photopager.viewpager.widget.ViewPager;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class shf extends ViewPager.g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoContainerSection f9931a;

    public shf(PhotoContainerSection photoContainerSection) {
        this.f9931a = photoContainerSection;
    }

    @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.g
    public final void a(int i) {
        boolean z;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        this.f9931a.Q0(z);
    }

    @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.g
    public final void c(int i) {
    }

    @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.g
    public final void b(int i, float f, int i2) {
    }
}
