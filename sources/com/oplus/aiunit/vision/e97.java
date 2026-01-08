package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EnhanceBusiness.kt */
/* loaded from: classes10.dex */
public final class e97 extends Lambda implements Function1<NotificationAction, Unit> {
    final /* synthetic */ b97 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e97(b97 b97) {
        super(1);
        this.this$0 = b97;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(NotificationAction notificationAction) {
        invoke(notificationAction);
        return Unit.INSTANCE;
    }

    public final void invoke(NotificationAction notificationAction) {
        Intrinsics.checkNotNullParameter(notificationAction, TrackHelper.KEY_ACTION_NAME);
        han.e(this.this$0.f2268a.K(), "NotificationVM/NotificationAction", notificationAction);
    }
}
