package com.oplus.aiunit.vision;

import androidx.annotation.IdRes;
import androidx.lifecycle.Lifecycle;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.fileprocessor.BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1;
import com.oplus.gallery.business_lib.fileprocessor.FileProcessScene;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoMenuPreviewSelectActionRule.kt */
/* loaded from: classes8.dex */
public final class hcg extends j3g {
    public final BaseActivity k;
    public final PhotoFragment l;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hcg(@IdRes int i, PhotoViewModel photoViewModel, BaseActivity baseActivity, PhotoFragment photoFragment) {
        super("PhotoMenuPreviewSelectActionRule", i, photoViewModel, (int[]) null, 24);
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        Intrinsics.checkNotNullParameter(photoFragment, "fragment");
        this.k = baseActivity;
        this.l = photoFragment;
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void b(qlc qlc, PhotoItemViewData photoItemViewData, Function0 function0) {
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(function0, "onDone");
        kg8.i("PhotoMenuPreviewSelectActionRule", new fcg(photoItemViewData, qlc), 2);
        j3g.p(this, "31", null, null, 6);
        PhotoViewModel photoViewModel = this.c;
        boolean z = photoViewModel.J().o().getBoolean("isSupportPreviewPhoto.key");
        PhotoFragment photoFragment = this.l;
        if (z) {
            atg V = photoViewModel.V();
            V.getClass();
            Intrinsics.checkNotNullParameter(qlc, "mediaItem");
            fue fue = qlc.b;
            int i = photoItemViewData.b;
            if (fue == null) {
                kg8.s("PhotoPreviewViewModel", 3, null, new ctg(i), 4);
            } else {
                V.o(i, fue);
            }
            photoFragment.E3();
        } else {
            gcg gcg = new gcg(this, photoItemViewData, qlc);
            if (qlc.D() == 8) {
                kg8.e("PhotoMenuPreviewSelectActionRule", "[downloadOrigin] LocalFileStatus is ORIGINAL, ignore download origin", null);
                gcg.a(200, "", true);
            } else {
                yv7 yv7 = new yv7(this.k, CollectionsKt.listOf(qlc.b), gcg, FileProcessScene.DOWNLOAD_ORIGIN_SCENE_EDIT);
                yv7.a();
                mp1 b = yv7.b();
                if (b != null) {
                    wv7.c(b);
                    Lifecycle lifecycle = photoFragment.getLifecycle();
                    Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                    Intrinsics.checkNotNullParameter(b, "<this>");
                    Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
                    fw4.d(new BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1(lifecycle, b));
                }
            }
        }
        function0.invoke();
    }
}
