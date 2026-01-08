package com.oplus.gallery.photo_page.viewmodel.pagemanagement;

import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageManagementViewModel.kt */
/* loaded from: classes8.dex */
public final class f extends Lambda implements Function0<String> {
    final /* synthetic */ PhotoPageManagementViewModel.PageTransitionState $state;
    final /* synthetic */ PhotoPageManagementViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f(PhotoPageManagementViewModel.PageTransitionState pageTransitionState, PhotoPageManagementViewModel photoPageManagementViewModel) {
        super(0);
        this.$state = pageTransitionState;
        this.this$0 = photoPageManagementViewModel;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[changePhotoPageTransitionState] photo page transition state=" + this.$state + ", this = " + this.this$0.hashCode();
    }
}
