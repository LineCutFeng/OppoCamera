package com.oplus.aiunit.vision;

import android.app.Activity;
import android.os.Bundle;
import com.oplus.aiunit.vision.fr4;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UiFlowInterceptors.kt */
/* loaded from: classes8.dex */
public final class lhd extends fr4 {
    public final Integer b;
    public final String c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lhd(Integer num, Function1 function1, String str, int i) {
        super(function1);
        num = (i & 1) != 0 ? null : num;
        str = (i & 4) != 0 ? null : str;
        Intrinsics.checkNotNullParameter(function1, "updateUI");
        this.b = num;
        this.c = str;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        return vid.d();
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final NotificationAction.a e(fr4.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "confirmCallback");
        return new khd(0, this.b, 0, 0, aVar, this.c, 45);
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final void f(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        vid.h(true);
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final void i() {
        vid.h(false);
    }
}
