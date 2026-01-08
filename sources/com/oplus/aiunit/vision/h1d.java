package com.oplus.aiunit.vision;

import android.app.Activity;
import android.os.Bundle;
import com.oplus.aiunit.vision.fr4;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UiFlowInterceptors.kt */
/* loaded from: classes8.dex */
public final class h1d extends fr4 {
    public final int b;
    public final int c;
    public final int d;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h1d(int i, int i2, int i3, Function1<? super NotificationAction, Unit> function1) {
        super(function1);
        Intrinsics.checkNotNullParameter(function1, "updateUI");
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        boolean b = NetworkMonitor.b();
        boolean c = vid.c();
        if (!b || c) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final NotificationAction.a e(fr4.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "confirmCallback");
        return new NotificationAction.b(null, null, Integer.valueOf(this.b), null, false, Integer.valueOf(this.c), Integer.valueOf(this.d), null, aVar, 155);
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final void f(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        vid.g(true);
    }
}
