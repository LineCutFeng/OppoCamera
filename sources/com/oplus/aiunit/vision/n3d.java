package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.fr4;
import com.oplus.aiunit.vision.hca;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$string;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ModelInterceptors.kt */
/* loaded from: classes10.dex */
public final class n3d extends fr4 {
    public final sja b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n3d(sja sja, Function1<? super NotificationAction, Unit> function1) {
        super(function1);
        Intrinsics.checkNotNullParameter(sja, "remoteModelLoader");
        Intrinsics.checkNotNullParameter(function1, "postNotificationAction");
        this.b = sja;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        sja sja = this.b;
        if (!sja.isReady() || !sja.b() || sja.j()) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final NotificationAction.a e(fr4.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "confirmCallback");
        return new xf6(null, null, null, Integer.valueOf(R$string.picture3d_ai_filter_update_dialog_title), null, false, Integer.valueOf(R$string.picture3d_ai_filter_update_dialog_positive), Integer.valueOf(R$string.picture3d_ai_filter_update_dialog_negative), null, null, aVar, 7791);
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final void i() {
        this.b.f();
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final void j(hca.a<Bundle, Unit> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "chain");
        aVar.a(aVar.getParam());
    }
}
