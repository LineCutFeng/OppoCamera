package com.oplus.aiunit.vision;

import androidx.annotation.IdRes;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoMenuSharedMediaTipActionRule.kt */
/* loaded from: classes8.dex */
public final class oeg extends j3g {
    public final BaseActivity k;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oeg(@IdRes int i, PhotoViewModel photoViewModel, BaseActivity baseActivity) {
        super("PhotoMenuSharedMediaTipActionRule", i, photoViewModel, (int[]) null, 24);
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        this.k = baseActivity;
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void b(qlc qlc, PhotoItemViewData photoItemViewData, Function0 function0) {
        nik nik;
        HashMap<String, Object> hashMap;
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(function0, "onDone");
        if (qlc instanceof nik) {
            nik = (nik) qlc;
        } else {
            nik = null;
        }
        if (nik != null) {
            rik rik = new rik();
            BaseActivity baseActivity = this.k;
            Intrinsics.checkNotNullParameter(baseActivity, "activity");
            rik.d = new WeakReference<>(baseActivity);
            nik nik2 = (nik) qlc;
            Intrinsics.checkNotNullParameter(nik2, "mediaItem");
            rik.e = nik2;
            rik.f8198a = h();
            hashMap = rik.a();
        } else {
            hashMap = null;
        }
        jxc.f(39, hashMap, null, 12);
        function0.invoke();
    }
}
