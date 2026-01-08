package com.oplus.aiunit.vision;

import com.coui.appcompat.animation.COUIOutEaseInterpolator;
import com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSectionMode;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class e8f implements vha {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoBrightenSectionCompatLHDR f3581a;

    public /* synthetic */ e8f(PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR) {
        this.f3581a = photoBrightenSectionCompatLHDR;
    }

    @Override // com.oplus.aiunit.vision.vha
    public final void a(PhotoPagerSectionMode photoPagerSectionMode, PhotoPagerSectionMode photoPagerSectionMode2) {
        PhotoPagerSectionMode photoPagerSectionMode3;
        COUIOutEaseInterpolator cOUIOutEaseInterpolator = PhotoBrightenSectionCompatLHDR.H;
        PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR = this.f3581a;
        Intrinsics.checkNotNullParameter(photoBrightenSectionCompatLHDR, "this$0");
        Intrinsics.checkNotNullParameter(photoPagerSectionMode, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(photoPagerSectionMode2, "<anonymous parameter 1>");
        PhotoPagerSection i0 = photoBrightenSectionCompatLHDR.i0();
        if (i0 == null || (photoPagerSectionMode3 = lpg.a(i0)) == null) {
            photoPagerSectionMode3 = PhotoPagerSectionMode.SINGLE;
        }
        photoBrightenSectionCompatLHDR.z = photoPagerSectionMode3;
        photoBrightenSectionCompatLHDR.t0();
    }
}
