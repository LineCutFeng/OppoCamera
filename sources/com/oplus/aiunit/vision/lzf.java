package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.liftandshift.EffectState;
import com.oplus.gallery.photo_page.ui.section.liftandshift.PhotoLnSSection;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSSection.kt */
/* loaded from: classes9.dex */
public final class lzf extends Lambda implements Function0<Unit> {
    final /* synthetic */ PhotoLnSSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lzf(PhotoLnSSection photoLnSSection) {
        super(0);
        this.this$0 = photoLnSSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        PhotoLnSSection photoLnSSection = this.this$0;
        boolean z = false;
        photoLnSSection.n = false;
        photoLnSSection.o = false;
        Long l = photoLnSSection.D().K().k;
        long currentTimeMillis = l != null ? System.currentTimeMillis() - l.longValue() : -1;
        photoLnSSection.D().K().k = null;
        PhotoPagerSection e0 = photoLnSSection.e0();
        if (e0 != null) {
            e0.B0("lns onLongPressHandUpCallback", true);
        }
        Boolean n = photoLnSSection.D().M().n();
        Boolean bool = Boolean.TRUE;
        boolean areEqual = Intrinsics.areEqual(n, bool);
        boolean z2 = currentTimeMillis > PhotoLnSSection.E;
        if (areEqual || z2) {
            z = true;
        }
        kg8.i("PhotoLnSSection", new pyf(areEqual, currentTimeMillis, z2, z), 2);
        if (z) {
            photoLnSSection.h0("olive play completed");
            return;
        }
        photoLnSSection.l0();
        photoLnSSection.k0("onLongPressHandUp", new qyf(photoLnSSection));
        rqb rqb = photoLnSSection.d0().f11328a;
        rqb.getClass();
        kg8.i("LnSEffectImpl_Domestic", new sqb(rqb), 2);
        fqb fqb = rqb.q;
        rqb.q = fqb.HAND_UP;
        if (rqb.p == EffectState.SHOW) {
            if (fqb == fqb.PRE_DRAG) {
                rqb.f();
            } else {
                rqb.l(new tqb(rqb));
                vij vij = rqb.w;
                if (vij != null) {
                    vij.b();
                }
            }
        }
        if (Intrinsics.areEqual(photoLnSSection.D().M().e.getValue(), bool)) {
            photoLnSSection.d0().f11328a.m(null);
        }
        PhotoPageManagementViewModel.n(photoLnSSection.D().S(), true, null, 6);
    }
}
