package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionVM.kt */
/* loaded from: classes10.dex */
public final class p00 extends Lambda implements Function1<NotificationAction, Unit> {
    final /* synthetic */ sz this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p00(sz szVar) {
        super(1);
        this.this$0 = szVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(NotificationAction notificationAction) {
        invoke(notificationAction);
        return Unit.INSTANCE;
    }

    public final void invoke(NotificationAction notificationAction) {
        Intrinsics.checkNotNullParameter(notificationAction, "it");
        xpa xpa = this.this$0.c;
        if (xpa != null) {
            han.e(xpa, "NotificationVM/NotificationAction", notificationAction);
        }
    }
}
