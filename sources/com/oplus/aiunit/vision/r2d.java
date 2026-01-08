package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.fr4;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ModelInterceptors.kt */
/* loaded from: classes10.dex */
public final class r2d extends fr4 {
    public final sja b;
    public final String c;
    public final String d;
    public final boolean e = true;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r2d(sja sja, String str, String str2, Function1 function1) {
        super(function1);
        Intrinsics.checkNotNullParameter(sja, "remoteModelLoader");
        Intrinsics.checkNotNullParameter(function1, "postNotificationAction");
        this.b = sja;
        this.c = str;
        this.d = str2;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        return !this.b.e();
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final NotificationAction.a e(fr4.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "confirmCallback");
        return new xf6(null, this.c, this.d, null, null, this.e, Integer.valueOf(R$string.base_install), Integer.valueOf(R$string.common_cancel), null, null, aVar, 7731);
    }
}
