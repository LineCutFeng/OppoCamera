package com.oplus.aiunit.vision;

import android.app.PendingIntent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuGooglePassScanActionRule.kt */
/* loaded from: classes8.dex */
public final class mag extends Lambda implements Function0<String> {
    final /* synthetic */ PendingIntent.CanceledException $e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mag(PendingIntent.CanceledException canceledException) {
        super(0);
        this.$e = canceledException;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[addBoardingPassToGoogleWallet] start Google Wallet fail: " + this.$e;
    }
}
