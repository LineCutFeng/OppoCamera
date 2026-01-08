package com.oplus.aiunit.vision;

import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import com.coui.appcompat.scrollview.COUIScrollView;
import com.oplus.aiunit.vision.lpf;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.details.transition.controller.DetailsTransitionController;
import com.oplus.gallery.photo_page.ui.section.details.widget.PanelDetailsView;
import com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsAlbumSetCardView;
import com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsDocumentCardView;
import com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsImageParamCardView;
import com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsLensCardView;
import com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsTimeCardView;
import com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsVideoParamCardView;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DetailPanelContentContract.kt */
@SourceDebugExtension({"SMAP\nDetailPanelContentContract.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DetailPanelContentContract.kt\ncom/oplus/gallery/photo_page/ui/section/details/collaborator/contract/DetailPanelContentContract\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,130:1\n1#2:131\n*E\n"})
/* loaded from: classes9.dex */
public final class bf5 implements tga {

    /* renamed from: a  reason: collision with root package name */
    public final Function0<? extends COUIScrollView> f2338a;
    public final Function0<dof> b;
    public final Function0<Integer> c;
    public final Function0<cla<PhotoFragment, PhotoViewModel>> d;
    public final boolean e = bq4.e("feature_is_support_local_hdr_only", false, 6);

    public bf5(lpf.j.l lVar, lpf.j.m mVar, lpf.j.n nVar, lpf.j.o oVar) {
        Intrinsics.checkNotNullParameter(lVar, "panelRootViewGetter");
        Intrinsics.checkNotNullParameter(mVar, "detailsCardViewManagerGetter");
        Intrinsics.checkNotNullParameter(nVar, "slotGetter");
        Intrinsics.checkNotNullParameter(oVar, "sectionPageGetter");
        this.f2338a = lVar;
        this.b = mVar;
        this.c = nVar;
        this.d = oVar;
    }

    @Override // com.oplus.aiunit.vision.yga
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (!this.e) {
            m().l();
        }
        if (bVar.e.b()) {
            m().f(null);
        }
    }

    @Override // com.oplus.aiunit.vision.uga
    public final void b(DetailsTransitionController.DisplayState displayState) {
        boolean z;
        Intrinsics.checkNotNullParameter(displayState, "state");
        dof m = m();
        m.getClass();
        Function0<Integer> function0 = this.c;
        Intrinsics.checkNotNullParameter(function0, "slotGetter");
        Intrinsics.checkNotNullParameter(displayState, "state");
        if (m.q != displayState) {
            z = true;
        } else {
            z = false;
        }
        if (m.i()) {
            kg8.c("PhotoDetailsCardViewManager", 3, new eof(displayState, m, z));
        }
        m.q = displayState;
        if (z && m.g("displayStateChange", function0)) {
            if (displayState == DetailsTransitionController.DisplayState.EXPAND) {
                m.k();
            } else {
                m.j("processDisplayStateCollapsed");
            }
        }
    }

    @Override // com.oplus.aiunit.vision.xga
    public final void f() {
        m().l();
        m().h("onAttach", this.c);
    }

    @Override // com.oplus.aiunit.vision.xga
    public final void g() {
        m().h("onDetach", this.c);
    }

    @Override // com.oplus.aiunit.vision.vga
    public final void h() {
        m().m();
    }

    @Override // com.oplus.aiunit.vision.wga
    public final void k() {
        COUIScrollView cOUIScrollView = (COUIScrollView) this.f2338a.invoke();
        if (cOUIScrollView != null) {
            dof m = m();
            m.getClass();
            Intrinsics.checkNotNullParameter(cOUIScrollView, "view");
            if (!Intrinsics.areEqual(m.v, cOUIScrollView)) {
                m.l = null;
            }
            m.v = cOUIScrollView;
            PhotoDetailsTimeCardView photoDetailsTimeCardView = (PhotoDetailsTimeCardView) cOUIScrollView.findViewById(R$id.base_info);
            m.c = photoDetailsTimeCardView;
            if (photoDetailsTimeCardView != null) {
                photoDetailsTimeCardView.setMapClickListener$photo_page_opporealmeDeviceallDomesticApilevelallRelease(new aof(m));
            }
            m.d = (PhotoDetailsLensCardView) cOUIScrollView.findViewById(R$id.exif_info);
            m.e = (FrameLayout) cOUIScrollView.findViewById(R$id.exif_iso);
            m.f = (PhotoDetailsImageParamCardView) cOUIScrollView.findViewById(R$id.exif_image);
            m.g = (PhotoDetailsVideoParamCardView) cOUIScrollView.findViewById(R$id.exif_video);
            PhotoDetailsDocumentCardView photoDetailsDocumentCardView = (PhotoDetailsDocumentCardView) cOUIScrollView.findViewById(R$id.storage);
            m.h = photoDetailsDocumentCardView;
            if (photoDetailsDocumentCardView != null) {
                photoDetailsDocumentCardView.setOnCardListener$photo_page_opporealmeDeviceallDomesticApilevelallRelease(new bof(m));
            }
            PhotoDetailsAlbumSetCardView photoDetailsAlbumSetCardView = (PhotoDetailsAlbumSetCardView) cOUIScrollView.findViewById(R$id.album_set);
            m.k = photoDetailsAlbumSetCardView;
            if (photoDetailsAlbumSetCardView != null) {
                photoDetailsAlbumSetCardView.setOnCardListener$photo_page_opporealmeDeviceallDomesticApilevelallRelease(new cof(m));
            }
            m.j = (PanelDetailsView) cOUIScrollView.findViewById(R$id.exif_info_diver_line);
            m.i = (PanelDetailsView) cOUIScrollView.findViewById(R$id.storage_diver_line);
            PanelDetailsView panelDetailsView = (PanelDetailsView) cOUIScrollView.findViewById(R$id.top_diver_line);
            PhotoDetailsTimeCardView photoDetailsTimeCardView2 = m.c;
            if (photoDetailsTimeCardView2 != null) {
                Lifecycle d = m.f3366a.d();
                Intrinsics.checkNotNullParameter(d, "lifecycle");
                kg8.b("PhotoDetailsTimeCardView", 3, "registerLifecycle lifecycle " + d + ", this: " + photoDetailsTimeCardView2);
                photoDetailsTimeCardView2.x = d;
                d.addObserver(photoDetailsTimeCardView2.E);
            }
            PhotoDetailsTimeCardView photoDetailsTimeCardView3 = m.c;
            if (photoDetailsTimeCardView3 != null) {
                photoDetailsTimeCardView3.setIDisplayStateGetter(m);
            }
            PhotoDetailsTimeCardView photoDetailsTimeCardView4 = m.c;
            if (photoDetailsTimeCardView4 != null) {
                photoDetailsTimeCardView4.setMapPool(m.b);
            }
            m.f(cOUIScrollView.getContext());
        }
        m().l();
    }

    public final dof m() {
        return this.b.invoke();
    }

    public final String toString() {
        return "DetailPanelContentContract@" + hashCode();
    }

    @Override // com.oplus.aiunit.vision.yga
    public final void d() {
    }

    @Override // com.oplus.aiunit.vision.vga
    public final void i() {
    }

    @Override // com.oplus.aiunit.vision.vga
    public final void j() {
    }

    @Override // com.oplus.aiunit.vision.vga
    public final void l() {
    }

    @Override // com.oplus.aiunit.vision.zga
    public final void c(float f, float f2) {
    }

    @Override // com.oplus.aiunit.vision.zga
    public final void e(int i, int i2) {
    }
}
