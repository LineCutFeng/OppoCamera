package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransformSupportCheckStrategy.kt */
/* loaded from: classes10.dex */
public final class lrm implements pna {
    @Override // com.oplus.aiunit.vision.pna
    public final void a(Context context, Function1<? super Boolean, Unit> function1, Function1<? super NotificationAction, Unit> function12) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "function");
        Intrinsics.checkNotNullParameter(function12, "postNotificationAction");
        kg8.e("TransformSupportCheckStrategy", "updateAiUnitConfig.", null);
        fw4.g(null, new krm(context), 3);
        function1.invoke(Boolean.TRUE);
    }

    @Override // com.oplus.aiunit.vision.pna
    public final void destroy() {
    }
}
