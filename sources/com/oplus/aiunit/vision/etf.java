package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoFuncViewModel.kt */
/* loaded from: classes8.dex */
public final class etf extends Lambda implements Function0<String> {
    final /* synthetic */ PhotoPageManagementViewModel.PageTransitionState $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public etf(PhotoPageManagementViewModel.PageTransitionState pageTransitionState) {
        super(0);
        this.$it = pageTransitionState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "observer photoPageTransitionState:" + this.$it;
    }
}
