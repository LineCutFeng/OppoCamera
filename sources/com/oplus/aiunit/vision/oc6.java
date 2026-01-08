package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorAiIDPhotoState.kt */
/* loaded from: classes10.dex */
public final class oc6 extends Lambda implements Function1<NotificationAction, Unit> {
    final /* synthetic */ rc6 this$0;

    /* compiled from: EditorAiIDPhotoState.kt */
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
            return "switchState,  ipu checkSupportability: action:" + this.$action;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oc6(rc6 rc6) {
        super(1);
        this.this$0 = rc6;
    }

    public static final void invoke$lambda$0(rc6 rc6, NotificationAction notificationAction) {
        Intrinsics.checkNotNullParameter(rc6, "this$0");
        Intrinsics.checkNotNullParameter(notificationAction, "$action");
        dn6 dn6 = rc6.y;
        if (dn6 != null) {
            dn6.e(notificationAction);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(NotificationAction notificationAction) {
        invoke(notificationAction);
        return Unit.INSTANCE;
    }

    public final void invoke(NotificationAction notificationAction) {
        Intrinsics.checkNotNullParameter(notificationAction, TrackHelper.KEY_ACTION_NAME);
        kg8.c("EditorAiIDPhotoState", 3, new a(notificationAction));
        t3c.a().post(new mu0(3, this.this$0, notificationAction));
    }
}
