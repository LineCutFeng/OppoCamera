package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.br7;
import com.oplus.aiunit.vision.jle;
import com.oplus.gallery.bitmap.ICameraTransBitmap;
import com.oplus.gallery.business_lib.ui.dialog.BaseGuideDialog;
import com.oplus.gallery.photo_page.ui.section.liftandshift.PhotoLnSSection;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.viewmodel.dataloading.a;
import com.oplus.gallery.photopager.d;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class xrd implements BaseGuideDialog.a, br7.a, haa, wy0, a.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f12239a;

    public /* synthetic */ xrd(Object obj) {
        this.f12239a = obj;
    }

    @Override // com.oplus.aiunit.vision.wy0
    public final void a() {
        d e0;
        PhotoLnSSection photoLnSSection = (PhotoLnSSection) this.f12239a;
        int i = PhotoLnSSection.F;
        Intrinsics.checkNotNullParameter(photoLnSSection, "this$0");
        kxf kxf = photoLnSSection.l;
        if (kxf != null) {
            PhotoPagerSection e02 = photoLnSSection.e0();
            if (!(e02 == null || (e0 = e02.e0(photoLnSSection.W())) == null)) {
                e0.d(kxf);
            }
            photoLnSSection.l = null;
        }
    }

    @Override // com.oplus.aiunit.vision.br7.a
    public final Map b() {
        return ((ICameraTransBitmap) this.f12239a).getCameraBitmap();
    }

    @Override // com.oplus.gallery.business_lib.ui.dialog.BaseGuideDialog.a
    public final void c() {
        yrd.invoke$lambda$1((zrd) this.f12239a);
    }

    @Override // com.oplus.aiunit.vision.haa
    public final boolean check() {
        return jle.r4.invoke$lambda$0((jle) this.f12239a);
    }
}
