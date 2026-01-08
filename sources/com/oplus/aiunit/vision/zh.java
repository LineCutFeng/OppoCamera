package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.fr4;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CollagePopoutAIUnitInterceptors.kt */
/* loaded from: classes8.dex */
public final class zh extends fr4 {
    public final int b;
    public final String c = "ai_popout_detect_state";
    public final Function1<NotificationAction, Unit> d;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zh(int i, Function1 function1) {
        super(function1);
        Intrinsics.checkNotNullParameter("ai_popout_detect_state", "stateConfigId");
        Intrinsics.checkNotNullParameter(function1, "postNotificationAction");
        this.b = i;
        this.d = function1;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        int f = bq4.f(this.c, 0);
        mq.b("[onCheckCondition] function is offline， state is ", f, "AIUnitOfflineInterceptor", 3);
        if (f != 12) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final NotificationAction.a e(fr4.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "confirmCallback");
        return new NotificationAction.b(null, null, Integer.valueOf(this.b), Integer.valueOf(R$string.picture3d_editor_aihd_disable_policy), false, null, Integer.valueOf(R$string.common_ok), null, aVar, 179);
    }
}
