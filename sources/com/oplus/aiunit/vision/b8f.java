package com.oplus.aiunit.vision;

import androidx.lifecycle.Lifecycle;
import com.oplus.gallery.framework.abilities.hardware.IScreen;
import com.oplus.gallery.framework.abilities.hardware.f;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSection;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoBrightenSection.kt */
/* loaded from: classes9.dex */
public final class b8f<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoBrightenSection f2257a;

    public b8f(PhotoBrightenSection photoBrightenSection) {
        this.f2257a = photoBrightenSection;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        PhotoItemViewData.ContentQuality contentQuality;
        boolean z;
        pba pba;
        f v5;
        PhotoItemViewData photoItemViewData;
        PhotoItemViewData photoItemViewData2;
        jj5 jj5 = (jj5) obj;
        PhotoItemViewData.ContentQuality contentQuality2 = null;
        if (jj5 == null || (photoItemViewData2 = jj5.f5920a) == null) {
            contentQuality = null;
        } else {
            contentQuality = photoItemViewData2.a();
        }
        PhotoItemViewData.ContentQuality contentQuality3 = PhotoItemViewData.ContentQuality.HIGH;
        PhotoBrightenSection photoBrightenSection = this.f2257a;
        if (contentQuality != contentQuality3) {
            if (!(jj5 == null || (photoItemViewData = jj5.b) == null)) {
                contentQuality2 = photoItemViewData.a();
            }
            if (contentQuality2 == contentQuality3 && jj5.b.i()) {
                kg8.c("PhotoBrightenSection", 3, a8f.INSTANCE);
                if (!(!((Boolean) photoBrightenSection.g.getValue()).booleanValue() || (pba = photoBrightenSection.d) == null || (v5 = pba.v5()) == null)) {
                    v5.c(IScreen.EdrScene.IMAGE_EDR_ENTER, ((Number) photoBrightenSection.h.getValue()).intValue(), 1300);
                }
            }
        }
        int i = PhotoBrightenSection.r;
        if (photoBrightenSection.i0()) {
            if (((PhotoFragment) photoBrightenSection.f13946a.w1()).getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                photoBrightenSection.j0(photoBrightenSection.f0());
            }
        }
        return Unit.INSTANCE;
    }
}
