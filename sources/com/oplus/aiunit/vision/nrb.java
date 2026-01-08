package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LnSOperator.kt */
/* loaded from: classes8.dex */
public final class nrb extends Lambda implements Function0<String> {
    public static final nrb INSTANCE = new nrb();

    public nrb() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[canDoContentLns] content and render images are the same. no need to lns.";
    }
}
