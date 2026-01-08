package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuGooglePassScanActionRule.kt */
/* loaded from: classes8.dex */
public final class nag extends Lambda implements Function0<String> {
    public static final nag INSTANCE = new nag();

    public nag() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[addBoardingPassToGoogleWallet] fail: pendingIntent is null";
    }
}
