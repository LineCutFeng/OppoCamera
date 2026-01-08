package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorAiIDPhotoState.kt */
/* loaded from: classes10.dex */
public final class qc6 extends Lambda implements Function1<NotificationAction, Unit> {
    final /* synthetic */ rc6 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qc6(rc6 rc6) {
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
        kg8.b("EditorAiIDPhotoState", 3, "switchState,  checkSupportability: action:" + notificationAction);
        t3c.a().post(new lgo(4, this.this$0, notificationAction));
    }
}
