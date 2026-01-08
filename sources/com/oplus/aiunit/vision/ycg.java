package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.photomenu.PhotoMenuSection;
import com.oplus.gallery.photopager.viewpager.widget.ViewPager;

/* compiled from: PhotoMenuSection.kt */
/* loaded from: classes9.dex */
public final class ycg extends ViewPager.g {

    /* renamed from: a  reason: collision with root package name */
    public Integer f12498a;
    public final /* synthetic */ PhotoMenuSection b;

    public ycg(PhotoMenuSection photoMenuSection) {
        this.b = photoMenuSection;
    }

    @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.g
    public final void a(int i) {
        PhotoMenuSection photoMenuSection = this.b;
        if (i == 0) {
            int g = e7j.g(photoMenuSection.D().H());
            Integer num = this.f12498a;
            if (num != null && g == num.intValue()) {
                photoMenuSection.i0().c();
            }
        } else if (i == 1) {
            this.f12498a = Integer.valueOf(e7j.g(photoMenuSection.D().H()));
            photoMenuSection.i0().b();
        }
    }
}
