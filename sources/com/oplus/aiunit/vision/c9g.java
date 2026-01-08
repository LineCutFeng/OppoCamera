package com.oplus.aiunit.vision;

import androidx.annotation.IdRes;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.fileprocessor.FileProcessScene;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoMenuEncryptActionRule.kt */
/* loaded from: classes8.dex */
public final class c9g extends j3g {
    public final BaseActivity k;
    public final BaseFragment l;
    public final BottomMenuHelper m;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c9g(@IdRes int i, PhotoViewModel photoViewModel, BaseActivity baseActivity, BaseFragment baseFragment, BottomMenuHelper bottomMenuHelper) {
        super("PhotoMenuEncryptActionRule", i, photoViewModel, (int[]) null, 24);
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        Intrinsics.checkNotNullParameter(baseFragment, "fragment");
        Intrinsics.checkNotNullParameter(bottomMenuHelper, "bottomMenuHelper");
        this.k = baseActivity;
        this.l = baseFragment;
        this.m = bottomMenuHelper;
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void b(qlc qlc, PhotoItemViewData photoItemViewData, Function0 function0) {
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(function0, "onDone");
        if (a(photoItemViewData, qlc)) {
            kg8.c("PhotoMenuEncryptActionRule", 3, z8g.INSTANCE);
            kim.g(R$string.base_loading_photo_tip);
            function0.invoke();
            return;
        }
        this.c.D().j(this.k, FileProcessScene.DOWNLOAD_ORIGIN_SCENE_MOVE_TO_SAFE_BOX, new a9g(function0), new b9g(this, qlc, function0));
    }
}
