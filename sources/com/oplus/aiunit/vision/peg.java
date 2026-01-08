package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.annotation.IdRes;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoMenuSlidingShowActionRule.kt */
/* loaded from: classes8.dex */
public final class peg extends j3g {
    public final BaseFragment k;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public peg(@IdRes int i, PhotoViewModel photoViewModel, BaseFragment baseFragment) {
        super("PhotoMenuSlidingShowActionRule", i, photoViewModel, (int[]) null, 24);
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(baseFragment, "fragment");
        this.k = baseFragment;
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void b(qlc qlc, PhotoItemViewData photoItemViewData, Function0 function0) {
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(function0, "onDone");
        int g = e7j.g(this.c.H());
        BaseFragment baseFragment = this.k;
        pkh pkh = new pkh("router://picture3d/sliding_show_fragment");
        Bundle bundle = new Bundle();
        bundle.putString("media-set-path", e());
        bundle.putString("media_model_type", f());
        bundle.putString("current_page", "photo_page");
        bundle.putInt("index-hint", g);
        Unit unit = Unit.INSTANCE;
        BaseFragment.D2(baseFragment, null, 0, pkh, null, null, bundle, null, 91);
        function0.invoke();
    }
}
