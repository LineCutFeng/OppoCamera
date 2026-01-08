package com.oplus.gallery.photo_page.ui.section;

import com.oplus.aiunit.vision.aoj;
import com.oplus.aiunit.vision.cla;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nw3;
import com.oplus.aiunit.vision.vhg;
import com.oplus.gallery.business_lib.onetouchshare.OneTouchShareController;
import com.oplus.gallery.photo_page.ui.AbstractPhotoSection;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoOneTouchShareSection.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/PhotoOneTouchShareSection;", "Lcom/oplus/gallery/photo_page/ui/AbstractPhotoSection;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class PhotoOneTouchShareSection extends AbstractPhotoSection {
    public OneTouchShareController d;
    public final vhg e;
    public final nw3 f = new nw3(this, 1);

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoOneTouchShareSection(aoj aoj) {
        super(aoj);
        Intrinsics.checkNotNullParameter(aoj, "sectionPage");
        this.e = new vhg(aoj, this);
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void M() {
        kg8.b("PhotoOneTouchShareSection", 3, "[onPause] disable");
        cla<PageArch, PageViewModel> cla = this.f13946a;
        ((PhotoViewModel) cla.B0()).N().d.removeObserver(this.e);
        ((PhotoViewModel) cla.B0()).N().e.removeObserver(this.f);
        OneTouchShareController oneTouchShareController = this.d;
        if (oneTouchShareController != null) {
            oneTouchShareController.b();
        }
        this.d = null;
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void P() {
        kg8.b("PhotoOneTouchShareSection", 3, "[onResume] enable");
        cla<PageArch, PageViewModel> cla = this.f13946a;
        ((PhotoViewModel) cla.B0()).N().d.observeForever(this.e);
        ((PhotoViewModel) cla.B0()).N().e.observeForever(this.f);
    }
}
