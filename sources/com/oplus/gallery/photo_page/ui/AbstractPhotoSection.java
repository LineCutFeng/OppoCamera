package com.oplus.gallery.photo_page.ui;

import com.oplus.aiunit.vision.cla;
import com.oplus.aiunit.vision.csd;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.e7j;
import com.oplus.gallery.foundation.arch.sectionpage.AbsSection;
import com.oplus.gallery.photo_page.ui.b;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbstractPhotoSection.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b \u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/AbstractPhotoSection;", "Lcom/oplus/gallery/foundation/arch/sectionpage/AbsSection;", "Lcom/oplus/gallery/photo_page/ui/PhotoFragment;", "Lcom/oplus/gallery/photo_page/viewmodel/PhotoViewModel;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public abstract class AbstractPhotoSection extends AbsSection<PhotoFragment, PhotoViewModel> {
    public final List<b.e> c = CollectionsKt.emptyList();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractPhotoSection(cla<PhotoFragment, PhotoViewModel> cla) {
        super(cla);
        Intrinsics.checkNotNullParameter(cla, "sectionPage");
    }

    public final int W() {
        return e7j.g(D().H());
    }

    public List<b.e> X() {
        return this.c;
    }

    public final PhotoFragment Y() {
        PhotoFragment photoFragment = (PhotoFragment) this.f13946a.w1();
        photoFragment.getClass();
        return photoFragment;
    }

    public final boolean Z() {
        boolean z;
        PhotoInputArgumentsViewModel.c value = D().J().n.getValue();
        if (value == null || !value.E) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            boolean b = csd.b(30);
            cla<PageArch, PageViewModel> cla = this.f13946a;
            if (b && ((PhotoFragment) cla.w1()).i2()) {
                return true;
            }
            if ((!csd.b(30) && (((PhotoFragment) cla.w1()).i2() || ((PhotoFragment) cla.w1()).o1())) || e01.n().e()) {
                return true;
            }
        }
        return false;
    }
}
