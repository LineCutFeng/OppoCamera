package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageManagementViewModel.kt */
/* loaded from: classes8.dex */
public final class vjg extends Lambda implements Function0<String> {
    final /* synthetic */ PhotoPageManagementViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vjg(PhotoPageManagementViewModel photoPageManagementViewModel) {
        super(0);
        this.this$0 = photoPageManagementViewModel;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyQuitFastCaptureBrowsingIfNeeded] is support quick public: " + this.this$0.y() + ", has notify: " + this.this$0.l0;
    }
}
