package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.view.animation.PathInterpolator;
import com.oplus.aiunit.vision.tjf;
import com.oplus.gallery.basebiz.transition.InvokeFrom;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.gallery.photopager.d;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class png implements d.AbstractC0976d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ cla f8580a;
    public final /* synthetic */ PhotoPagerSection b;

    public /* synthetic */ png(aoj aoj, PhotoPagerSection photoPagerSection) {
        this.f8580a = aoj;
        this.b = photoPagerSection;
    }

    @Override // com.oplus.gallery.photopager.d.AbstractC0976d
    public final void r(int i, Object obj, d.c cVar, d.c cVar2) {
        String str;
        boolean z;
        PhotoItemViewData a2;
        PhotoItemViewData.ContentQuality contentQuality;
        Bundle bundle;
        cla cla = this.f8580a;
        PhotoPagerSection photoPagerSection = this.b;
        PathInterpolator pathInterpolator = PhotoPagerSection.X;
        Intrinsics.checkNotNullParameter(cla, "$sectionPage");
        Intrinsics.checkNotNullParameter(photoPagerSection, "this$0");
        Intrinsics.checkNotNullParameter(cVar, "oldStatus");
        Intrinsics.checkNotNullParameter(cVar2, "newStatus");
        kg8.x("PhotoPagerSection", 3, new vog(i, photoPagerSection, cVar, cVar2));
        PhotoPageManagementViewModel S = ((PhotoViewModel) cla.B0()).S();
        int W = photoPagerSection.W();
        synchronized (S) {
            Intrinsics.checkNotNullParameter(cVar, "oldStatus");
            Intrinsics.checkNotNullParameter(cVar2, "newStatus");
            if (i >= 0 && i == W) {
                bd2.f(S.H, cVar2);
            }
            S.A(i, cVar, cVar2);
        }
        if (i >= 0 && i == photoPagerSection.W()) {
            ajg ajg = (ajg) ((PhotoViewModel) cla.B0()).S().m.getValue();
            ajg.getClass();
            Intrinsics.checkNotNullParameter(cVar2, "status");
            PhotoViewModel photoViewModel = ajg.f1956a;
            InvokeFrom value = photoViewModel.J().e.getValue();
            if (value != null) {
                str = value.b;
            } else {
                str = null;
            }
            boolean z2 = false;
            if (str == null || str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z && Intrinsics.areEqual(str, "from_camera")) {
                ajg.b = ajg.c;
                PhotoItemViewData f = e7j.f(photoViewModel.H());
                if (f == null || (bundle = f.l) == null) {
                    contentQuality = null;
                } else if (bundle.getBoolean("result_key_is_fast_capture_temporary_quick", false)) {
                    contentQuality = PhotoItemViewData.ContentQuality.MEDIUM;
                } else if (bundle.getBoolean("result_key_is_fast_capture_temporary_tmp", false)) {
                    contentQuality = PhotoItemViewData.ContentQuality.LOW;
                } else {
                    contentQuality = PhotoItemViewData.ContentQuality.HIGH;
                }
                if (contentQuality == PhotoItemViewData.ContentQuality.HIGH && !Intrinsics.areEqual(d.c.C0974c.b, cVar2) && !ajg.d) {
                    ajg.d = true;
                    qi8.f(ajg.b + "Test loaded full image from " + ajg.b);
                    kg8.o("PhotoPageDebugger", ajg.b + "Test loaded full image from " + ajg.b, null);
                    try {
                        blm.b();
                    } catch (Exception e) {
                        kg8.o("GTrace", "traceEnd, e:", e);
                    }
                    kg8.o("PhotoPageDebugger", ajg.b + "Test " + ajg.b + " View Picture End", null);
                    if (bi8.f2380a) {
                        z2 = ((Boolean) ci8.i0.getValue()).booleanValue();
                    }
                    if (z2) {
                        kim.h("大图第一帧绘制！！！");
                    }
                }
            }
            ajg ajg2 = (ajg) ((PhotoViewModel) cla.B0()).S().m.getValue();
            ajg2.getClass();
            Intrinsics.checkNotNullParameter(cVar, "oldStatus");
            Intrinsics.checkNotNullParameter(cVar2, "newStatus");
            PhotoItemViewData f2 = e7j.f(ajg2.f1956a.H());
            if (f2 != null) {
                PhotoItemViewData.ContentQuality a3 = f2.a();
                d.c.C0975d dVar = d.c.C0975d.b;
                boolean a4 = cVar.a(dVar);
                boolean a5 = cVar2.a(dVar);
                if (a3 == PhotoItemViewData.ContentQuality.HIGH && !a4 && a5) {
                    qi8.c(new yig(i, f2), new zig(i, f2));
                }
            }
            photoPagerSection.I0();
            tjf.e eVar = photoPagerSection.D().E().r;
            if (eVar != null) {
                v2h i2 = e7j.i(photoPagerSection.D().H());
                if (i2 == null || (a2 = i2.a(i)) == null) {
                    kg8.u("PhotoPagerSection", null, kpg.INSTANCE, 2);
                    return;
                }
                kg8.i("PhotoPagerSection", new ipg(a2, eVar, cVar2), 2);
                if (a2.d == eVar.f10381a && cVar2.a(d.c.b.b)) {
                    kg8.i("PhotoPagerSection", jpg.INSTANCE, 2);
                    photoPagerSection.D().E().w(null);
                }
            }
        }
    }
}
