package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.hca;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OliveCoverProXDRInterceptors.kt */
/* loaded from: classes10.dex */
public abstract class twd extends fr4 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public twd(Function1<? super NotificationAction, Unit> function1) {
        super(function1);
        Intrinsics.checkNotNullParameter(function1, "updateUI");
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final void j(hca.a<Bundle, Unit> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "chain");
        aVar.a(aVar.getParam());
    }
}
