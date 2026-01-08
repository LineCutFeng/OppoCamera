package com.oplus.gallery.photo_page.ui.section.photopagersection;

import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.gallery.photopager.d;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class j implements d.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoPagerSection f14448a;

    public j(PhotoPagerSection photoPagerSection) {
        this.f14448a = photoPagerSection;
    }

    @Override // com.oplus.gallery.photopager.d.a
    public final void a(int i, Object obj, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5;
        PhotoPagerSection photoPagerSection = this.f14448a;
        PhotoPageManagementViewModel.PageTransitionState value = PhotoPagerSection.a0(photoPagerSection).S().C.getValue();
        if (value == null || !value.isPresented()) {
            z3 = false;
        } else {
            z3 = true;
        }
        PhotoPageManagementViewModel.PageTransitionState value2 = photoPagerSection.D().S().C.getValue();
        if (value2 == null || !value2.isDoingTransition()) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (photoPagerSection.S == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        photoPagerSection.L0(PhotoPagerSection.TriggerSceneType.CONTENT_RENDERER_STATE_CHANGE, z2, z3, z4, z5);
    }
}
