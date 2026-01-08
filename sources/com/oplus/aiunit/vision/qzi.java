package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestrictButtonConfigUtils.kt */
/* loaded from: classes8.dex */
public final class qzi extends Lambda implements Function0<String> {
    final /* synthetic */ IllegalArgumentException $e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qzi(IllegalArgumentException illegalArgumentException) {
        super(0);
        this.$e = illegalArgumentException;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "e = " + this.$e.getMessage();
    }
}
