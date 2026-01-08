package com.oplus.aiunit.vision;

import androidx.annotation.IdRes;
import com.oplus.gallery.business_lib.gifsynthesis.GifSynthesisSpecificationChecker;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoMenuPreviewCheckActionRule.kt */
/* loaded from: classes8.dex */
public final class ecg extends j3g {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ecg(@IdRes int i, PhotoViewModel photoViewModel) {
        super("PhotoMenuPreviewCheckActionRule", i, photoViewModel, (int[]) null, 24);
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void b(qlc qlc, PhotoItemViewData photoItemViewData, Function0 function0) {
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(function0, "onDone");
        PhotoViewModel photoViewModel = this.c;
        String string = photoViewModel.J().o().getString("media-from");
        if (string == null) {
            string = "";
        }
        if (Intrinsics.areEqual("from_gif_synthesis", string)) {
            GifSynthesisSpecificationChecker.f13557a.getClass();
            if (!GifSynthesisSpecificationChecker.d(qlc)) {
                function0.invoke();
                return;
            }
        }
        boolean m = photoViewModel.V().m(qlc);
        kg8.c("PhotoMenuPreviewCheckActionRule", 3, new dcg(photoItemViewData, qlc, m));
        j3g.p(this, "31", null, null, 6);
        int i = photoItemViewData.b;
        if (m) {
            atg V = photoViewModel.V();
            V.getClass();
            Intrinsics.checkNotNullParameter(qlc, "mediaItem");
            fue h = atg.h(qlc);
            if (h == null) {
                kg8.u("PhotoPreviewViewModel", null, new gtg(i), 2);
            } else {
                V.i().r(i, h, true);
            }
        } else {
            photoViewModel.V().p(i, qlc);
        }
        function0.invoke();
    }
}
