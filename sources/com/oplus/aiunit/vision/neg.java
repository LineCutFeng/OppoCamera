package com.oplus.aiunit.vision;

import androidx.annotation.IdRes;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoMenuSharedMediaDeleteActionRule.kt */
/* loaded from: classes8.dex */
public final class neg extends j3g {
    public final int k;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public neg(@IdRes int i, PhotoViewModel photoViewModel) {
        super("PhotoMenuSharedMediaDeleteActionRule", i, photoViewModel, (int[]) null, 24);
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        this.k = i;
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void b(qlc qlc, PhotoItemViewData photoItemViewData, Function0 function0) {
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(function0, "onDone");
        nug Y = this.c.Y();
        Set of = SetsKt.setOf(qlc.b);
        Y.getClass();
        Intrinsics.checkNotNullParameter(of, "selected");
        vtg vtg = Y.h;
        vtg.getClass();
        Intrinsics.checkNotNullParameter(of, "selected");
        Job unused = BuildersKt__Builders_commonKt.launch$default(vtg.c, Dispatchers.getIO(), null, new ytg(of, vtg, this.k, null), 2, null);
        function0.invoke();
    }
}
