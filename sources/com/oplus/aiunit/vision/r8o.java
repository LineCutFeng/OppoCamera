package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: XqipResourceRequester.kt */
/* loaded from: classes9.dex */
public final class r8o extends Lambda implements Function0<String> {
    final /* synthetic */ swb $resourceKey;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r8o(swb swb) {
        super(0);
        this.$resourceKey = swb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getLocalBitmapRequester: Not support the mimeType " + this.$resourceKey.f() + " for LocalMediaResourceKey.";
    }
}
