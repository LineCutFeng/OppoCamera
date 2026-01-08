package com.oplus.aiunit.vision;

import android.view.View;
import androidx.annotation.VisibleForTesting;
import androidx.lifecycle.LifecycleOwner;
import com.oplus.gallery.photopager.PhotoPager;
import com.oplus.gallery.slidingshow_page.R$id;
import com.oplus.gallery.slidingshow_page.viewmodel.SlidingShowViewModel;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SlidingShowPhotoPagerSection.kt */
@VisibleForTesting
@ExperimentalUnsignedTypes
/* loaded from: classes10.dex */
public final class luk extends puk {
    public final String c = "SlidingShowPhotoPagerSection";
    public PhotoPager d;

    @Override // com.oplus.aiunit.vision.puk
    public final String b() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.puk
    public final void c(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View findViewById = view.findViewById(R$id.photo_pager);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        PhotoPager photoPager = (PhotoPager) findViewById;
        this.d = photoPager;
        PhotoPager photoPager2 = null;
        if (photoPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoPager");
            photoPager = null;
        }
        SlidingShowViewModel C3 = a().C3();
        LifecycleOwner viewLifecycleOwner = a().getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        photoPager.setAdapter(new ztk(C3, viewLifecycleOwner));
        PhotoPager photoPager3 = this.d;
        if (photoPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoPager");
        } else {
            photoPager2 = photoPager3;
        }
        photoPager2.post(new tji(this, 11));
    }
}
