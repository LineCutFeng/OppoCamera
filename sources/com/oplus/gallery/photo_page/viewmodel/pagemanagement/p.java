package com.oplus.gallery.photo_page.viewmodel.pagemanagement;

import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.bd2;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageManagementViewModel.kt */
/* loaded from: classes8.dex */
public final class p extends Lambda implements Function0<Unit> {
    final /* synthetic */ PhotoPageManagementViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p(PhotoPageManagementViewModel photoPageManagementViewModel) {
        super(0);
        this.this$0 = photoPageManagementViewModel;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        PhotoPageManagementViewModel.h(PhotoPageManagementViewModel.PageTransitionState.EXITING, this.this$0);
        bd2.f(this.this$0.y, Boolean.TRUE);
        bd2.f(this.this$0.u, Boolean.FALSE);
        MutableLiveData<e> mutableLiveData = this.this$0.z;
        e.b bVar = e.b.g;
        bd2.f(mutableLiveData, new e.b(bVar.b, bVar.c, null, "OPERATION_TYPE_EXIT", 4));
        this.this$0.J("TRANSITION_EXITING");
    }
}
