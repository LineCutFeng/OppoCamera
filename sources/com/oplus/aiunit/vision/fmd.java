package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NotificationVM.kt */
/* loaded from: classes10.dex */
public final class fmd extends s96 {
    public final k8i<NotificationAction> f;
    public final a g;

    /* compiled from: NotificationVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends irk<NotificationAction, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ fmd f4207a;

        public a(fmd fmd) {
            this.f4207a = fmd;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(NotificationAction notificationAction) {
            NotificationAction notificationAction2 = notificationAction;
            Intrinsics.checkNotNullParameter(notificationAction2, BusinessConstants.PARAM_ARG);
            k8i<NotificationAction> k8i = this.f4207a.f;
            if (k8i != null) {
                k8i.a(notificationAction2);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fmd(EditingVM editingVM) {
        super(editingVM);
        k8i<NotificationAction> k8i;
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        a aVar = new a(this);
        this.g = aVar;
        xpa xpa = this.c;
        if (xpa != null) {
            k8i = xpa.k("NotificationVM/NotificationAction", aVar);
        } else {
            k8i = null;
        }
        this.f = k8i;
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        xpa xpa = this.c;
        if (xpa != null) {
            han.n(xpa, "NotificationVM/NotificationAction", this.g, this.f);
        }
    }
}
