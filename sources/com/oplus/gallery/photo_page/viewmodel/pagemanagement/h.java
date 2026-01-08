package com.oplus.gallery.photo_page.viewmodel.pagemanagement;

import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageManagementViewModel.kt */
/* loaded from: classes8.dex */
public final class h extends Lambda implements Function0<String> {
    final /* synthetic */ PhotoPageManagementViewModel.RefreshRateRequest $request;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h(PhotoPageManagementViewModel.RefreshRateRequest refreshRateRequest) {
        super(0);
        this.$request = refreshRateRequest;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyChangeWindowRefreshRate] request=" + this.$request;
    }
}
