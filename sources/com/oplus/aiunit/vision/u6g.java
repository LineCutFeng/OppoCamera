package com.oplus.aiunit.vision;

import androidx.annotation.IdRes;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.fileprocessor.FileProcessScene;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoMenuCouldDownloadActionRule.kt */
/* loaded from: classes8.dex */
public final class u6g extends j3g {
    public final BaseActivity k;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u6g(@IdRes int i, PhotoViewModel photoViewModel, BaseActivity baseActivity) {
        super("PhotoMenuCouldDownloadActionRule", i, photoViewModel, (int[]) null, 24);
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        this.k = baseActivity;
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void b(qlc qlc, PhotoItemViewData photoItemViewData, Function0 function0) {
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(function0, "onDone");
        q("clickDownOrigin");
        Intrinsics.checkNotNullParameter("click", "buttonActionValue");
        fke.b("2006014025", new dke("click"));
        BaseActivity baseActivity = this.k;
        int i = photoItemViewData.i;
        PhotoViewModel photoViewModel = this.c;
        if (i == 3) {
            PhotoPlaybackViewModel.j(photoViewModel.U(), baseActivity, function0, 2);
        } else {
            photoViewModel.D().j(baseActivity, FileProcessScene.DOWNLOAD_ORIGIN_SCENE_PHOTO_VIEW, new s6g(function0), new t6g(function0));
        }
    }
}
