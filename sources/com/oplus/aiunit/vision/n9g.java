package com.oplus.aiunit.vision;

import androidx.annotation.IdRes;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.foundation.tracing.constant.PictureTrackConstant$Value$MenuOperationResult;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.photo_page.R$string;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoMenuExportVideoActionRule.kt */
/* loaded from: classes8.dex */
public final class n9g extends j3g {
    public final BaseFragment k;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n9g(@IdRes int i, PhotoViewModel photoViewModel, BaseFragment baseFragment) {
        super("PhotoMenuExportVideoActionRule", i, photoViewModel, (int[]) null, 24);
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(baseFragment, "fragment");
        this.k = baseFragment;
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void b(qlc qlc, PhotoItemViewData photoItemViewData, Function0 function0) {
        fue fue;
        boolean z;
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(function0, "onDone");
        kg8.e("PhotoMenuExportVideoActionRule", "[execute], item = " + qlc + ", local = " + vlc.B(qlc), null);
        qlc B = vlc.B(qlc);
        if (B != null) {
            fue = B.b;
        } else {
            fue = null;
        }
        String str = photoItemViewData.c;
        if (fue == null) {
            StringBuilder a2 = yxh.a("[execute], itemPath is null. skip. id=", str, ", path=");
            a2.append(qlc.b);
            kg8.e("PhotoMenuExportVideoActionRule", a2.toString(), null);
            r("result_failed");
            function0.invoke();
            return;
        }
        fue e = j45.e(fue);
        String e2 = e();
        if (e2.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && (e == null || (e2 = e.toString()) == null)) {
            e2 = "";
        }
        if (!ypc.c().a().booleanValue()) {
            kim.g(R$string.photopage_menu_can_not_create_multiple_editor_and_export);
            kg8.b("PhotoMenuExportVideoActionRule", 3, "[execute] have exist a video engine, can't enter. ignore!");
            function0.invoke();
            return;
        }
        PhotoViewModel photoViewModel = this.c;
        if (Intrinsics.areEqual(photoViewModel.I().l.getValue(), Boolean.TRUE)) {
            photoViewModel.I().h(false, true);
        }
        StringBuilder a3 = xdo.a("[execute], id = ", str, ", setPathStr=", e2, ", defaultSet=");
        a3.append(e);
        kg8.e("PhotoMenuExportVideoActionRule", a3.toString(), null);
        nj7 nj7 = new nj7();
        List<fue> listOf = CollectionsKt.listOf(fue);
        Intrinsics.checkNotNullParameter(listOf, "paths");
        nj7.d = listOf;
        BaseFragment baseFragment = this.k;
        Intrinsics.checkNotNullParameter(baseFragment, "fragment");
        nj7.e = new WeakReference<>(baseFragment);
        Intrinsics.checkNotNullParameter(e2, "albumSetPath");
        nj7.f = e2;
        nj7.g = true;
        nj7.d(baseFragment.getLifecycle());
        jxc.f(45, nj7.a(), new l9g(this, function0), 8);
    }

    public final void r(String str) {
        PictureTrackConstant$Value$MenuOperationResult pictureTrackConstant$Value$MenuOperationResult;
        if (Intrinsics.areEqual(str, "result_success")) {
            pictureTrackConstant$Value$MenuOperationResult = PictureTrackConstant$Value$MenuOperationResult.SUCCESS;
        } else if (Intrinsics.areEqual(str, "result_cancel")) {
            pictureTrackConstant$Value$MenuOperationResult = PictureTrackConstant$Value$MenuOperationResult.CANCEL;
        } else {
            pictureTrackConstant$Value$MenuOperationResult = PictureTrackConstant$Value$MenuOperationResult.FAIL;
        }
        ExtraMap extraMap = new ExtraMap();
        extraMap.putString("oper_result", pictureTrackConstant$Value$MenuOperationResult.getResultCode());
        j3g.p(this, "32", extraMap, null, 4);
    }
}
