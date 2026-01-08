package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection;
import com.oplus.gallery.photopager.viewpager.widget.ViewPager;

/* compiled from: PhotoPlaybackSection.kt */
/* loaded from: classes9.dex */
public final class lqg extends ViewPager.g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoPlaybackSection f6878a;

    public lqg(PhotoPlaybackSection photoPlaybackSection) {
        this.f6878a = photoPlaybackSection;
    }

    @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.g
    public final void a(int i) {
        PhotoPlaybackSection photoPlaybackSection = this.f6878a;
        photoPlaybackSection.l = i;
        photoPlaybackSection.k0();
    }
}
