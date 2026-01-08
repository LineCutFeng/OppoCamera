package com.oplus.gallery.photo_page.viewmodel.pagemanagement;

import com.oplus.aiunit.vision.bd2;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageManagementViewModel.kt */
/* loaded from: classes8.dex */
public final class m extends Lambda implements Function0<Unit> {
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
            return "notifyEnterTransitionEnd:not seamlessTransition";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m(PhotoPageManagementViewModel photoPageManagementViewModel) {
        super(0);
        this.this$0 = photoPageManagementViewModel;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        if (!this.this$0.r()) {
            kg8.c("PhotoPageManagementViewModel", 3, a.INSTANCE);
            bd2.f(this.this$0.y, Boolean.FALSE);
            bd2.f(this.this$0.u, Boolean.TRUE);
        }
        PhotoPageManagementViewModel.h(PhotoPageManagementViewModel.PageTransitionState.PRESENTED, this.this$0);
    }
}
