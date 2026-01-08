package com.oplus.aiunit.vision;

import android.net.Uri;
import androidx.annotation.IdRes;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoMenuSaveActionRule.kt */
/* loaded from: classes8.dex */
public final class vcg extends j3g {
    public final int k;
    public final BaseActivity l;
    public final t5o m;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vcg(@IdRes int i, PhotoViewModel photoViewModel, BaseActivity baseActivity, iwh iwh) {
        super("PhotoMenuSaveActionRule", i, photoViewModel, (int[]) null, 24);
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        Intrinsics.checkNotNullParameter(iwh, "session");
        this.k = i;
        this.l = baseActivity;
        this.m = iwh;
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void b(qlc qlc, PhotoItemViewData photoItemViewData, Function0 function0) {
        String str;
        String str2;
        Uri uri;
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(function0, "onDone");
        if (this.k == R$id.action_shared_media_save) {
            str = "action_shared_media_save";
        } else {
            str = "";
        }
        boolean areEqual = Intrinsics.areEqual(str, "action_shared_media_save");
        PhotoViewModel photoViewModel = this.c;
        boolean z = false;
        if (areEqual) {
            nug Y = photoViewModel.Y();
            Set of = SetsKt.setOf(qlc.b);
            Y.getClass();
            Intrinsics.checkNotNullParameter(of, "selected");
            vtg vtg = Y.h;
            vtg.getClass();
            Intrinsics.checkNotNullParameter(of, "selected");
            vtg.h = false;
            Job unused = BuildersKt__Builders_commonKt.launch$default(vtg.c, Dispatchers.getIO(), null, new ztg(of, false, vtg, null), 2, null);
            function0.invoke();
            return;
        }
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(function0, "onDone");
        q("save_view");
        PhotoInputArgumentsViewModel.e value = photoViewModel.J().k.getValue();
        if (value == null || (uri = value.f14608a) == null) {
            str2 = null;
        } else {
            str2 = uri.getFragment();
        }
        if (str2 == null || str2.length() == 0) {
            z = true;
        }
        if (z) {
            kg8.o("PhotoMenuSaveActionRule", "[execute] Output destination is missing in Input Arguments, cannot export media", null);
            function0.invoke();
            return;
        }
        new stg(new ucg(function0, this)).a(this.m, qlc, str2, true);
    }
}
