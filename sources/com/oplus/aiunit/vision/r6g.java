package com.oplus.aiunit.vision;

import androidx.annotation.IdRes;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoMenuCopyToActionRule.kt */
/* loaded from: classes8.dex */
public final class r6g extends j3g {
    public final BaseFragment k;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r6g(@IdRes int i, PhotoViewModel photoViewModel, BaseFragment baseFragment) {
        super("PhotoMenuCopyToActionRule", i, photoViewModel, (int[]) null, 24);
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(baseFragment, "fragment");
        this.k = baseFragment;
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void b(qlc qlc, PhotoItemViewData photoItemViewData, Function0 function0) {
        fue fue;
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(function0, "onDone");
        j3g.p(this, "30", null, p6g.INSTANCE, 2);
        qlc B = vlc.B(qlc);
        if (B != null) {
            fue = B.b;
        } else {
            fue = null;
        }
        String str2 = photoItemViewData.c;
        if (fue == null) {
            StringBuilder a2 = yxh.a("[execute], itemPath is null. skip. id=", str2, ", path=");
            a2.append(qlc.b);
            kg8.e("PhotoMenuCopyToActionRule", a2.toString(), null);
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
        kg8.e("PhotoMenuCopyToActionRule", k03.b("[execute], id = ", str2, ", setPathStr=", str), null);
        bd2.f(this.c.L().x, Boolean.TRUE);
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
        jxc.f(44, g9d.a(), new q6g(function0, this), 8);
    }
}
