package com.oplus.aiunit.vision;

import android.view.animation.PathInterpolator;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.gallery.photopager.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class dpg extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ PhotoPagerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dpg(PhotoPagerSection photoPagerSection) {
        super(1);
        this.this$0 = photoPagerSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool);
        return Unit.INSTANCE;
    }

    public final void invoke(Boolean bool) {
        ly8 e;
        ky8 ky8;
        PhotoPagerSection photoPagerSection = this.this$0;
        PathInterpolator pathInterpolator = PhotoPagerSection.X;
        photoPagerSection.getClass();
        kg8.x("PhotoPagerSection", 3, wog.INSTANCE);
        d e0 = photoPagerSection.e0(photoPagerSection.W());
        if (!(e0 == null || (e = e0.e()) == null || (ky8 = e.m) == null)) {
            ky8.d();
        }
        cla<PageArch, PageViewModel> cla = photoPagerSection.f13946a;
        bd2.f(((PhotoViewModel) cla.B0()).S().B, Float.valueOf(1.0f));
        PhotoPageManagementViewModel.n(((PhotoViewModel) cla.B0()).S(), true, null, 6);
        ((PhotoViewModel) cla.B0()).S().G(PhotoPageManagementViewModel.a.b.f14631a);
    }
}
