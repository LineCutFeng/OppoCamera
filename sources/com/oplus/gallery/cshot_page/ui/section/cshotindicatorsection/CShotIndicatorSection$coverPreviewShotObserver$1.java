package com.oplus.gallery.cshot_page.ui.section.cshotindicatorsection;

import android.graphics.Bitmap;
import androidx.lifecycle.Observer;
import com.oplus.aiunit.vision.cla;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.cshot_page.ui.CShotFragment;
import com.oplus.gallery.cshot_page.viewmodel.CShotViewModel;
import com.oplus.gallery.photopagerindicator.PhotoPagerIndicator;
import kotlin.Metadata;

/* compiled from: CShotIndicatorSection.kt */
@Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¨\u0006\u0003"}, d2 = {"com/oplus/gallery/cshot_page/ui/section/cshotindicatorsection/CShotIndicatorSection$coverPreviewShotObserver$1", "Landroidx/lifecycle/Observer;", "Landroid/graphics/Bitmap;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class CShotIndicatorSection$coverPreviewShotObserver$1 implements Observer<Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CShotIndicatorSection f13909a;
    public final /* synthetic */ cla<CShotFragment, CShotViewModel> b;

    public CShotIndicatorSection$coverPreviewShotObserver$1(CShotIndicatorSection cShotIndicatorSection, cla<CShotFragment, CShotViewModel> cla) {
        this.f13909a = cShotIndicatorSection;
        this.b = cla;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Bitmap bitmap) {
        int i;
        Bitmap bitmap2 = bitmap;
        Integer num = null;
        if (bitmap2 == null) {
            kg8.u("CShotIndicatorSection", null, a.INSTANCE, 2);
            return;
        }
        float width = ((float) bitmap2.getWidth()) / ((float) bitmap2.getHeight());
        if (width >= 1.0f) {
            width = ((float) 1) / width;
        }
        CShotIndicatorSection cShotIndicatorSection = this.f13909a;
        PhotoPagerIndicator photoPagerIndicator = cShotIndicatorSection.d;
        if (photoPagerIndicator != null) {
            num = Integer.valueOf(photoPagerIndicator.getItemWidth());
        }
        if (num != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        cShotIndicatorSection.W(width, i);
        this.b.B0().W().f.removeObserver(this);
    }
}
