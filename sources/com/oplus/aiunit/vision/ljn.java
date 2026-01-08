package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoTransformChannel.kt */
/* loaded from: classes6.dex */
public final class ljn extends Lambda implements Function0<String> {
    final /* synthetic */ lcl $result;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ljn(lcl lcl) {
        super(0);
        this.$result = lcl;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "start: checkStorageAvailable failed, result.storageType = " + this.$result.b;
    }
}
