package com.oplus.aiunit.vision;

import android.app.Activity;
import android.os.Bundle;
import com.oplus.aiunit.vision.fr4;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkInterceptor.kt */
/* loaded from: classes8.dex */
public final class don extends fr4 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public don(Function1<? super NotificationAction, Unit> function1) {
        super(function1);
        Intrinsics.checkNotNullParameter(function1, "updateUI");
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        return vid.d();
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final NotificationAction.a e(fr4.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "confirmCallback");
        return new NotificationAction.b(null, null, Integer.valueOf(R$string.picture_editor_text_watermark_authorizing_request_network_title), Integer.valueOf(R$string.picture_editor_text_watermark_authorizing_request_network_msg), false, Integer.valueOf(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_option_allow), Integer.valueOf(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_option_refuse), null, aVar, 147);
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final void f(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        vid.h(true);
    }
}
