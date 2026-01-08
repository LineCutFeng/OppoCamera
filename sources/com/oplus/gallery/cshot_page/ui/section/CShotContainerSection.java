package com.oplus.gallery.cshot_page.ui.section;

import android.graphics.Rect;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.oplus.aiunit.vision.cla;
import com.oplus.aiunit.vision.do2;
import com.oplus.aiunit.vision.jn2;
import com.oplus.aiunit.vision.kn2;
import com.oplus.aiunit.vision.qp2;
import com.oplus.aiunit.vision.rp2;
import com.oplus.aiunit.vision.sp2;
import com.oplus.aiunit.vision.tfj;
import com.oplus.gallery.cshot_page.ui.CShotFragment;
import com.oplus.gallery.cshot_page.ui.section.cshotpagersection.CShotPagerSection;
import com.oplus.gallery.cshot_page.viewmodel.CShotViewModel;
import com.oplus.gallery.foundation.arch.sectionpage.AbsSection;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photopager.PhotoPager;
import com.oplus.gallery.photopager.d;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: CShotContainerSection.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/cshot_page/ui/section/CShotContainerSection;", "Lcom/oplus/gallery/foundation/arch/sectionpage/AbsSection;", "Lcom/oplus/gallery/cshot_page/ui/CShotFragment;", "Lcom/oplus/gallery/cshot_page/viewmodel/CShotViewModel;", "Lcom/oplus/gallery/photopager/d$d;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@ExperimentalUnsignedTypes
/* loaded from: classes8.dex */
public final class CShotContainerSection extends AbsSection<CShotFragment, CShotViewModel> implements d.AbstractC0976d {
    public static final Rect e = new Rect(-1, -1, -1, -1);
    public do2 c;
    public final CShotContainerSection$coverPreviewShotObserver$1 d;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CShotContainerSection(cla<CShotFragment, CShotViewModel> cla) {
        super(cla);
        Intrinsics.checkNotNullParameter(cla, "sectionPage");
        this.d = new CShotContainerSection$coverPreviewShotObserver$1(this, cla);
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void I() {
        ((CShotViewModel) this.f13946a.B0()).W().f.removeObserver(this.d);
        CShotPagerSection W = W();
        if (W != null) {
            Intrinsics.checkNotNullParameter(this, "listener");
            PhotoPager photoPager = W.e;
            if (photoPager != null) {
                Intrinsics.checkNotNullParameter(this, "listener");
                photoPager.h.remove(this);
            }
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void Q() {
        FragmentActivity activity = ((CShotFragment) this.f13946a.w1()).getActivity();
        if (activity != null) {
            sp2 sp2 = (sp2) D().Z().a(sp2.class);
            sp2.getClass();
            Intrinsics.checkNotNullParameter(activity, "key");
            Job unused = BuildersKt__Builders_commonKt.launch$default(sp2.c, tfj.h(Dispatchers.INSTANCE), null, new rp2(sp2, activity, null), 2, null);
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void R() {
        FragmentActivity activity = ((CShotFragment) this.f13946a.w1()).getActivity();
        if (activity != null) {
            sp2 sp2 = (sp2) D().Z().a(sp2.class);
            sp2.getClass();
            Intrinsics.checkNotNullParameter(activity, "key");
            Job unused = BuildersKt__Builders_commonKt.launch$default(sp2.c, tfj.h(Dispatchers.INSTANCE), null, new qp2(sp2, activity, null), 2, null);
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void S(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ImageView imageView = (ImageView) view.findViewById(R$id.cshot_preview_cover_imageview);
        if (imageView != null && this.c == null) {
            this.c = new do2(new jn2(this), imageView, new kn2(this));
            Unit unit = Unit.INSTANCE;
        }
        if (!D().V().e) {
            cla<PageArch, PageViewModel> cla = this.f13946a;
            ((CShotViewModel) cla.B0()).W().f.observe((LifecycleOwner) cla.w1(), this.d);
            CShotPagerSection W = W();
            if (W != null) {
                Intrinsics.checkNotNullParameter(this, "listener");
                PhotoPager photoPager = W.e;
                if (photoPager != null) {
                    photoPager.f(this);
                }
            }
        }
    }

    public final CShotPagerSection W() {
        return (CShotPagerSection) this.f13946a.getSections().a(CShotPagerSection.class);
    }

    @Override // com.oplus.gallery.photopager.d.AbstractC0976d
    public final void r(int i, Object obj, d.c cVar, d.c cVar2) {
        Intrinsics.checkNotNullParameter(cVar, "oldRenderingStatus");
        Intrinsics.checkNotNullParameter(cVar2, "newRenderingStatus");
        if (i == 0) {
            d.c.C0975d dVar = d.c.C0975d.b;
            if (!cVar.a(dVar) && cVar2.a(dVar)) {
                do2 do2 = this.c;
                if (do2 != null) {
                    do2.a();
                }
                CShotPagerSection W = W();
                if (W != null) {
                    Intrinsics.checkNotNullParameter(this, "listener");
                    PhotoPager photoPager = W.e;
                    if (photoPager != null) {
                        Intrinsics.checkNotNullParameter(this, "listener");
                        photoPager.h.remove(this);
                    }
                }
                D().V().e |= true;
            }
        }
    }
}
