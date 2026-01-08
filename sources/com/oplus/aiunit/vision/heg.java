package com.oplus.aiunit.vision;

import androidx.annotation.IdRes;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.fileprocessor.FileProcessScene;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoMenuSetWallpaperActionRule.kt */
/* loaded from: classes8.dex */
public final class heg extends j3g {
    public final BaseActivity k;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public heg(@IdRes int i, PhotoViewModel photoViewModel, BaseActivity baseActivity) {
        super("PhotoMenuSetWallpaperActionRule", i, photoViewModel, (int[]) null, 24);
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        this.k = baseActivity;
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void b(qlc qlc, PhotoItemViewData photoItemViewData, Function0 function0) {
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(function0, "onDone");
        j3g.p(this, "7", null, null, 6);
        this.c.D().j(this.k, FileProcessScene.DOWNLOAD_ORIGIN_SCENE_WALLPAPER, new feg(function0), new geg(this, photoItemViewData, function0));
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final boolean j() {
        return false;
    }
}
