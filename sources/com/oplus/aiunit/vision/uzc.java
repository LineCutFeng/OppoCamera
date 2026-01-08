package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MetadataRecoveryProcessor.kt */
/* loaded from: classes9.dex */
public final class uzc extends Lambda implements Function0<String> {
    public static final uzc INSTANCE = new uzc();

    public uzc() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "processInsertFail, size not equal. not allow retry";
    }
}
