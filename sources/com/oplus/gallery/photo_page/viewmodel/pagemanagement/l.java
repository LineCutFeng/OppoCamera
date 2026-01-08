package com.oplus.gallery.photo_page.viewmodel.pagemanagement;

import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.bd2;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageManagementViewModel.kt */
/* loaded from: classes8.dex */
public final class l extends Lambda implements Function0<Unit> {
    final /* synthetic */ PhotoPageManagementViewModel this$0;

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "notifyEnterPreTransitionStart:not seamlessTransition";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l(PhotoPageManagementViewModel photoPageManagementViewModel) {
        super(0);
        this.this$0 = photoPageManagementViewModel;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        if (!this.this$0.r()) {
            kg8.c("PhotoPageManagementViewModel", 3, a.INSTANCE);
            MutableLiveData<Boolean> mutableLiveData = this.this$0.y;
            Boolean bool = Boolean.FALSE;
            bd2.f(mutableLiveData, bool);
            bd2.f(this.this$0.u, bool);
        }
        PhotoInputArgumentsViewModel.c value = this.this$0.c.J().n.getValue();
        if (value != null ? value.q : false) {
            e.b bVar = e.b.f;
            bd2.f(this.this$0.z, new e.b(bVar.b, bVar.c, null, "OPERATION_TYPE_ENTER", 4));
        } else {
            bd2.f(this.this$0.z, new e.c(e.c.d.b, "OPERATION_TYPE_ENTER"));
        }
        PhotoPageManagementViewModel.h(PhotoPageManagementViewModel.PageTransitionState.ENTERING, this.this$0);
    }
}
