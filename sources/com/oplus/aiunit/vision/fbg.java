package com.oplus.aiunit.vision;

import androidx.annotation.IdRes;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoMenuImportActionRule.kt */
/* loaded from: classes8.dex */
public final class fbg extends j3g {
    public final BaseActivity k;
    public final BottomMenuHelper l;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fbg(@IdRes int i, PhotoViewModel photoViewModel, BaseActivity baseActivity, BottomMenuHelper bottomMenuHelper) {
        super("PhotoMenuImportActionRule", i, photoViewModel, (int[]) null, 24);
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        Intrinsics.checkNotNullParameter(bottomMenuHelper, "bottomMenuHelper");
        this.k = baseActivity;
        this.l = bottomMenuHelper;
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void b(qlc qlc, PhotoItemViewData photoItemViewData, Function0 function0) {
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(function0, "onDone");
        this.l.r(qlc.b, this.k, h());
        function0.invoke();
    }
}
