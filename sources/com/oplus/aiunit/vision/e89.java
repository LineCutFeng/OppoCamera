package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorNotificationActions.kt */
/* loaded from: classes10.dex */
public class e89 extends xf6 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e89(int i, NotificationAction.e eVar) {
        super(null, null, null, Integer.valueOf(i), null, false, Integer.valueOf(R$string.common_ok), null, null, null, eVar, 8047);
        Intrinsics.checkNotNullParameter(eVar, "confirmCallback");
    }
}
