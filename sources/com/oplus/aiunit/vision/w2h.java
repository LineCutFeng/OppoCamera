package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoViewModel.kt */
/* loaded from: classes7.dex */
public final class w2h extends Lambda implements Function1<PhotoItemViewData, qlc> {
    final /* synthetic */ PhotoViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w2h(PhotoViewModel photoViewModel) {
        super(1);
        this.this$0 = photoViewModel;
    }

    public final qlc invoke(PhotoItemViewData photoItemViewData) {
        Intrinsics.checkNotNullParameter(photoItemViewData, "photoItemViewData");
        this.this$0.H().getClass();
        return j.u(photoItemViewData);
    }
}
