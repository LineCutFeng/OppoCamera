package com.oplus.aiunit.vision;

import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.aiunit.vision.fr4;
import com.oplus.gallery.foundation.authorizing.R$string;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GalleryNotificationActions.kt */
/* loaded from: classes8.dex */
public final class vwh extends NotificationAction.b {
    public final int m;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vwh(int i, fr4.a aVar) {
        super(null, null, null, null, false, Integer.valueOf(R$string.authorizing_option_agree_and_use), Integer.valueOf(R$string.authorizing_option_disagree), null, aVar, VibrateUtils.TYPE_STEPABLE_EDGE);
        Intrinsics.checkNotNullParameter(aVar, "confirmCallback");
        this.m = i;
    }
}
