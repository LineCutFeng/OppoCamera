package com.oplus.aiunit.vision;

import androidx.annotation.IdRes;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoMenuSetCoverActionRule.kt */
/* loaded from: classes8.dex */
public final class deg extends j3g {
    public final BaseFragment k;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public deg(@IdRes int i, PhotoViewModel photoViewModel, BaseFragment baseFragment) {
        super("PhotoMenuSetCoverActionRule", i, photoViewModel, (int[]) null, 24);
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(baseFragment, "fragment");
        this.k = baseFragment;
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void b(qlc qlc, PhotoItemViewData photoItemViewData, Function0 function0) {
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(function0, "onDone");
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.c, Dispatchers.getIO(), null, new ceg(this, photoItemViewData, qlc, function0, null), 2, null);
    }
}
