package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageManagementViewModel.kt */
/* loaded from: classes8.dex */
public final class rkg extends Lambda implements Function0<Boolean> {
    final /* synthetic */ boolean $isVisible;
    final /* synthetic */ PhotoPageManagementViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rkg(PhotoPageManagementViewModel photoPageManagementViewModel, boolean z) {
        super(0);
        this.this$0 = photoPageManagementViewModel;
        this.$isVisible = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(this.this$0.c0.tryEmit(Boolean.valueOf(this.$isVisible)));
    }
}
