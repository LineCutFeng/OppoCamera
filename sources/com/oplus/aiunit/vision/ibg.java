package com.oplus.aiunit.vision;

import android.app.ActivityOptions;
import android.os.Bundle;
import androidx.annotation.IdRes;
import com.oplus.aiunit.vision.a7l;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuLaunchGalleryActionRule.kt */
/* loaded from: classes8.dex */
public final class ibg extends j3g {
    public final BaseActivity k;
    public final PhotoFragment l;
    public boolean m;

    /* compiled from: PhotoMenuLaunchGalleryActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ ibg this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ibg ibg) {
            super(0);
            this.this$0 = ibg;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onStop] isExitingPhotoDelayed=" + this.this$0.m;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ibg(@IdRes int i, PhotoViewModel photoViewModel, BaseActivity baseActivity, PhotoFragment photoFragment) {
        super("PhotoMenuLaunchGalleryActionRule", i, photoViewModel, (int[]) null, 24);
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        Intrinsics.checkNotNullParameter(photoFragment, "fragment");
        this.k = baseActivity;
        this.l = photoFragment;
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void b(qlc qlc, PhotoItemViewData photoItemViewData, Function0 function0) {
        boolean z;
        Bundle bundle;
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(function0, "onDone");
        BaseActivity baseActivity = this.k;
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("hasAuthUseNetPermission", true);
        bundle2.putString("media-from", p7b.g(this.k.getIntent(), "media-from"));
        pkh pkh = new pkh("router://app/main_activity");
        PhotoViewModel photoViewModel = this.c;
        PhotoInputArgumentsViewModel.c value = photoViewModel.J().n.getValue();
        boolean z2 = false;
        if (value != null) {
            z = value.l;
        } else {
            z = false;
        }
        if (!z) {
            bundle = null;
        } else {
            Bundle bundle3 = new Bundle();
            bundle3.putBoolean((String) v28.b.getValue(), true);
            ActivityOptions makeBasic = ActivityOptions.makeBasic();
            Intrinsics.checkNotNullExpressionValue(makeBasic, "makeBasic(...)");
            bundle = v28.c(makeBasic, bundle3);
        }
        new a7l.a((Object) baseActivity, bundle2, pkh, (Integer) null, bundle, false, false, (Function1) hbg.INSTANCE, 232).a();
        function0.invoke();
        PhotoPageManagementViewModel.I(photoViewModel.S().h, PhotoPageManagementViewModel.JumpablePage.INTERNAL_PAGE);
        kg8.i("PhotoMenuLaunchGalleryActionRule", new jbg(this), 2);
        PhotoInputArgumentsViewModel.c value2 = photoViewModel.J().n.getValue();
        if (value2 != null) {
            z2 = value2.l;
        }
        this.m = z2;
        if (!z2) {
            this.l.E3();
        }
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void n() {
        kg8.i("PhotoMenuLaunchGalleryActionRule", new a(this), 2);
        if (this.m) {
            this.m = false;
            this.l.E3();
        }
    }
}
