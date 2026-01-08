package com.oplus.gallery.photo_page.viewmodel.pagemanagement;

import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoContinuationPageManagementViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContinuationPageManagementViewModel.kt */
/* loaded from: classes8.dex */
public final class b extends Lambda implements Function0<String> {
    final /* synthetic */ PhotoContinuationPageManagementViewModel.ContinuationInfoStyle $continuationStyle;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(PhotoContinuationPageManagementViewModel.ContinuationInfoStyle continuationInfoStyle) {
        super(0);
        this.$continuationStyle = continuationInfoStyle;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[setContinuationInfo] continuationStyle=" + this.$continuationStyle;
    }
}
