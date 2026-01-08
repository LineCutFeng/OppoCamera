package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$string;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorNotificationActions.kt */
/* loaded from: classes10.dex */
public final class cid extends e89 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cid(NotificationAction.e eVar) {
        super(R$string.picture3d_editor_text_network_error, eVar);
        Intrinsics.checkNotNullParameter(eVar, "confirmCallback");
    }
}
