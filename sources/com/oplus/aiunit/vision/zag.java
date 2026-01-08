package com.oplus.aiunit.vision;

import androidx.annotation.IdRes;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.fileprocessor.FileProcessScene;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoMenuHdrToSdrActionRule.kt */
/* loaded from: classes8.dex */
public final class zag extends j3g {
    public final BaseFragment k;
    public final BaseActivity l;
    public final t5o m;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zag(@IdRes int i, PhotoViewModel photoViewModel, BaseFragment baseFragment, BaseActivity baseActivity, iwh iwh) {
        super("PhotoMenuHdrToSdrActionRule", i, photoViewModel, (int[]) null, 24);
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(baseFragment, "fragment");
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        Intrinsics.checkNotNullParameter(iwh, "session");
        this.k = baseFragment;
        this.l = baseActivity;
        this.m = iwh;
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void b(qlc qlc, PhotoItemViewData photoItemViewData, Function0 function0) {
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(function0, "onDone");
        j3g.p(this, "25", null, null, 6);
        int s = qlc.s();
        BaseActivity baseActivity = this.l;
        if (s > 1800000) {
            String string = baseActivity.getResources().getString(R$string.base_HDR_transform_limit, 30);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            kim.d(string);
            function0.invoke();
            return;
        }
        this.c.D().j(baseActivity, FileProcessScene.DOWNLOAD_ORIGIN_SCENE_HDR_TO_SDR, new xag(function0), new yag(this, qlc, function0));
    }
}
