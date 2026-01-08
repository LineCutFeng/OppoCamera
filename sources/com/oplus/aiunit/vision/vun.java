package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkMasterVM.kt */
/* loaded from: classes10.dex */
public final class vun extends Lambda implements Function1<NotificationAction, Unit> {
    public static final vun INSTANCE = new vun();

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ NotificationAction $action;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(NotificationAction notificationAction) {
            super(0);
            this.$action = notificationAction;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[downloadRestrictWatermark] action: " + this.$action;
        }
    }

    public vun() {
        super(1);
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
        kg8.x("WatermarkMasterVM", 3, new a(notificationAction));
    }
}
