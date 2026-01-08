package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIUnitInterceptors.kt */
/* loaded from: classes10.dex */
public final class xg extends gim {
    public final int b;
    public final String c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xg(String str, int i, Function1 function1) {
        super(function1);
        Intrinsics.checkNotNullParameter(str, "stateConfigId");
        Intrinsics.checkNotNullParameter(function1, "postNotificationAction");
        this.b = i;
        this.c = str;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        int f = bq4.f(this.c, 0);
        mq.b("[onCheckCondition] function is unavailable， state is ", f, "AIUnitAvailableInterceptor", 3);
        if (f != 0) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.gim
    public final NotificationAction.ToastAction e() {
        return new NotificationAction.ToastAction(Integer.valueOf(this.b), null, null, 6);
    }
}
