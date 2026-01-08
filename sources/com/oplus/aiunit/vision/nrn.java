package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkFileOperation.kt */
/* loaded from: classes9.dex */
public final class nrn extends Lambda implements Function0<String> {
    public static final nrn INSTANCE = new nrn();

    public nrn() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[syncExtendData] source file do not have extend data, no need to handle";
    }
}
