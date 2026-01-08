package com.oplus.gallery.cshot_page.ui.section;

import android.graphics.Bitmap;
import androidx.lifecycle.Observer;
import com.oplus.aiunit.vision.cla;
import com.oplus.aiunit.vision.do2;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.yn2;
import com.oplus.aiunit.vision.zn2;
import com.oplus.gallery.cshot_page.ui.CShotFragment;
import com.oplus.gallery.cshot_page.viewmodel.CShotViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CShotContainerSection.kt */
@Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¨\u0006\u0003"}, d2 = {"com/oplus/gallery/cshot_page/ui/section/CShotContainerSection$coverPreviewShotObserver$1", "Landroidx/lifecycle/Observer;", "Landroid/graphics/Bitmap;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class CShotContainerSection$coverPreviewShotObserver$1 implements Observer<Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CShotContainerSection f13905a;
    public final /* synthetic */ cla<CShotFragment, CShotViewModel> b;

    public CShotContainerSection$coverPreviewShotObserver$1(CShotContainerSection cShotContainerSection, cla<CShotFragment, CShotViewModel> cla) {
        this.f13905a = cShotContainerSection;
        this.b = cla;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Bitmap bitmap) {
        Bitmap bitmap2 = bitmap;
        if (bitmap2 == null) {
            kg8.u("CShotContainerSection", null, a.INSTANCE, 2);
            return;
        }
        do2 do2 = this.f13905a.c;
        if (do2 != null) {
            Intrinsics.checkNotNullParameter(bitmap2, "coverPreview");
            if (do2.d || do2.e) {
                kg8.i("CShotEnterCoverMaskAnimManager", new zn2(do2), 2);
            } else {
                do2.b.post(new yn2(0, bitmap2, do2));
                do2.d = true;
            }
        }
        this.b.B0().W().f.removeObserver(this);
    }
}
