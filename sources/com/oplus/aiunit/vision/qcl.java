package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.fr4;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GalleryNotificationActions.kt */
/* loaded from: classes8.dex */
public final class qcl extends NotificationAction.b {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qcl(String str, fr4.a aVar) {
        super(null, null, Integer.valueOf(R$string.photopage_group_photo_install_fail_tips_title), null, false, Integer.valueOf(R$string.base_copy_clean_up), Integer.valueOf(R$string.common_cancel), null, aVar, 155);
        Intrinsics.checkNotNullParameter(str, "messageString");
        Intrinsics.checkNotNullParameter(aVar, "confirmCallback");
        this.l = str;
    }
}
