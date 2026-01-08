package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$string;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorNotificationActions.kt */
/* loaded from: classes10.dex */
public final class xyi extends xf6 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xyi(int i, int i2, NotificationAction.e eVar) {
        super(null, null, null, Integer.valueOf(i), Integer.valueOf(i2), false, Integer.valueOf(R$string.picture3d_editor_text_reset), Integer.valueOf(com.oplus.gallery.basebiz.R$string.common_cancel), null, null, eVar, 7759);
        Intrinsics.checkNotNullParameter(eVar, "confirmCallback");
    }
}
