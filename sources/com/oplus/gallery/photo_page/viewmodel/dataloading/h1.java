package com.oplus.gallery.photo_page.viewmodel.dataloading;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class h1 extends Lambda implements Function1<PhotoItemViewData, Boolean> {
    final /* synthetic */ String $itemPath;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h1(String str) {
        super(1);
        this.$itemPath = str;
    }

    public final Boolean invoke(PhotoItemViewData photoItemViewData) {
        Intrinsics.checkNotNullParameter(photoItemViewData, "photoItemViewData");
        return Boolean.valueOf(Intrinsics.areEqual(photoItemViewData.c, this.$itemPath));
    }
}
