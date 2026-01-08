package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SingleThreadBlockingPipeline.kt */
/* loaded from: classes10.dex */
public final class psk extends Lambda implements Function0<String> {
    final /* synthetic */ lui $request;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public psk(lui lui) {
        super(0);
        this.$request = lui;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[submit] pipeline is working, unable to handle other request" + this.$request + ". return";
    }
}
