package com.oplus.aiunit.vision;

import androidx.annotation.IdRes;
import androidx.lifecycle.MutableLiveData;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.fileprocessor.FileProcessScene;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoMenuMoveToActionRule.kt */
/* loaded from: classes8.dex */
public final class xbg extends j3g {
    public final BaseFragment k;
    public final BaseActivity l;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xbg(@IdRes int i, PhotoViewModel photoViewModel, BaseFragment baseFragment, BaseActivity baseActivity) {
        super("PhotoMenuMoveToActionRule", i, photoViewModel, (int[]) null, 24);
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(baseFragment, "fragment");
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        this.k = baseFragment;
        this.l = baseActivity;
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void b(qlc qlc, PhotoItemViewData photoItemViewData, Function0 function0) {
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(function0, "onDone");
        j3g.p(this, "3", null, tbg.INSTANCE, 2);
        PhotoViewModel photoViewModel = this.c;
        MutableLiveData<Boolean> mutableLiveData = photoViewModel.L().x;
        Boolean bool = Boolean.TRUE;
        bd2.f(mutableLiveData, bool);
        if (Intrinsics.areEqual(e01.c().E0(), bool)) {
            photoViewModel.D().j(this.l, FileProcessScene.DOWNLOAD_ORIGIN_SCENE_MOVE_TO, new ubg(function0), new vbg(this, photoItemViewData, qlc, function0));
            return;
        }
        r(qlc, photoItemViewData, function0);
        bd2.f(photoViewModel.L().x, Boolean.FALSE);
    }

    public final void r(qlc qlc, PhotoItemViewData photoItemViewData, Function0 function0) {
        fue fue;
        boolean z;
        String str;
        qlc B = vlc.B(qlc);
        if (B != null) {
            fue = B.b;
        } else {
            fue = null;
        }
        if (fue == null) {
            kg8.e("PhotoMenuMoveToActionRule", "[execute], itemPath is null. skip. id=" + photoItemViewData.c + ", path=" + qlc.b, null);
            function0.invoke();
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(fue);
        int c = z1n.c(arrayList);
        if (e().length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            fue e = j45.e(fue);
            if (e == null || (str = e.toString()) == null) {
                str = "";
            }
        } else {
            str = e();
        }
        kg8.e("PhotoMenuMoveToActionRule", o58.a(new StringBuilder("[execute], id = "), photoItemViewData.c, ", setPathStr=", str), null);
        PhotoPageManagementViewModel.I(this.c.S().h, PhotoPageManagementViewModel.JumpablePage.MOVE_TO_PAGE);
        g9d g9d = new g9d();
        Intrinsics.checkNotNullParameter(arrayList, "paths");
        g9d.d = arrayList;
        BaseFragment baseFragment = this.k;
        g9d.e(baseFragment);
        Intrinsics.checkNotNullParameter(str, "albumSetPath");
        g9d.f = str;
        g9d.g = c;
        g9d.j = true;
        g9d.f8198a = h();
        g9d.d(baseFragment.getLifecycle());
        jxc.f(25, g9d.a(), new wbg(function0, this, qlc), 8);
    }
}
