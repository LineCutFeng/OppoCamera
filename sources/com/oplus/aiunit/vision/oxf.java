package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.liftandshift.PhotoLnSSection;
import com.oplus.gallery.photopager.d;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class oxf implements d.AbstractC0976d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoLnSSection f8266a;

    public /* synthetic */ oxf(PhotoLnSSection photoLnSSection) {
        this.f8266a = photoLnSSection;
    }

    @Override // com.oplus.gallery.photopager.d.AbstractC0976d
    public final void r(int i, Object obj, d.c cVar, d.c cVar2) {
        int i2 = PhotoLnSSection.F;
        PhotoLnSSection photoLnSSection = this.f8266a;
        Intrinsics.checkNotNullParameter(photoLnSSection, "this$0");
        Intrinsics.checkNotNullParameter(cVar, "<anonymous parameter 2>");
        Intrinsics.checkNotNullParameter(cVar2, "newRenderingStatus");
        if (i == photoLnSSection.W() && Intrinsics.areEqual(photoLnSSection.D().K().t.getValue(), Boolean.TRUE)) {
            boolean a2 = cVar2.a(d.c.b.b);
            kg8.i("PhotoLnSSection", new ezf(a2), 2);
            photoLnSSection.j0(a2);
        }
    }
}
