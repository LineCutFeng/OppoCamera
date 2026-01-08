package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.fr4;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: UiFlowInterceptors.kt */
/* loaded from: classes8.dex */
public final class n1d extends fr4 {
    public final int b;
    public final int c;
    public final int d;

    /* compiled from: UiFlowInterceptors.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isAllowDownloadOnMobile;
        final /* synthetic */ boolean $isMobileValidated;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, boolean z2) {
            super(0);
            this.$isMobileValidated = z;
            this.$isAllowDownloadOnMobile = z2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onCheckCondition] isMobileValidated=" + this.$isMobileValidated + ", isAllowDownloadOnMobile=" + this.$isAllowDownloadOnMobile;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n1d(int i, int i2, int i3, Function1<? super NotificationAction, Unit> function1) {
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
        kg8.c("MobileWarnInterceptor", 3, new a(b, c));
        if (!b || c) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final NotificationAction.a e(fr4.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "confirmCallback");
        return new i1d(this.b, this.c, this.d, aVar);
    }
}
