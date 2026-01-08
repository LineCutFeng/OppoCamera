package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestrictWatermarkDownloadHelper.kt */
/* loaded from: classes8.dex */
public final class p1j extends Lambda implements Function1<NotificationAction, Unit> {
    final /* synthetic */ Function1<NotificationAction, Unit> $postNotificationAction;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.foundation.ui.notification.NotificationAction, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p1j(Function1<? super NotificationAction, Unit> function1) {
        super(1);
        this.$postNotificationAction = function1;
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
        Function1<NotificationAction, Unit> function1 = this.$postNotificationAction;
        if (function1 != null) {
            function1.invoke(notificationAction);
        }
        kg8.b("RestrictWatermarkDownloadHelper", 3, "[downloadRestrictWatermark] action:" + notificationAction);
    }
}
