package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.fr4;
import com.oplus.aiunit.vision.hca;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ModelInterceptors.kt */
/* loaded from: classes10.dex */
public final class j3d extends fr4 {
    public final String b;
    public final String c;
    public final sja d;
    public final boolean e = true;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j3d(sja sja, String str, String str2, Function1 function1) {
        super(function1);
        Intrinsics.checkNotNullParameter(sja, "remoteModelLoader");
        Intrinsics.checkNotNullParameter(function1, "postNotificationAction");
        this.b = str;
        this.c = str2;
        this.d = sja;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        sja sja = this.d;
        if (!sja.isReady() || !sja.b() || sja.j()) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final NotificationAction.a e(fr4.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "confirmCallback");
        return new xf6(null, this.b, this.c, null, null, this.e, Integer.valueOf(R$string.base_install), Integer.valueOf(R$string.common_cancel), null, null, aVar, 7731);
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final void i() {
        this.d.f();
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final void j(hca.a<Bundle, Unit> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "chain");
        aVar.a(aVar.getParam());
    }
}
