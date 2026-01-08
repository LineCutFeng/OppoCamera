package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FastCaptureManager.kt */
/* loaded from: classes8.dex */
public final class hr7 extends Lambda implements Function0<String> {
    final /* synthetic */ swb $resourceKey;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hr7(swb swb) {
        super(0);
        this.$resourceKey = swb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[trySaveThumbnail] resourceKey=" + this.$resourceKey;
    }
}
