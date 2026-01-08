package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LoadingStage.kt */
/* loaded from: classes9.dex */
public final class xtb extends Lambda implements Function0<String> {
    public static final xtb INSTANCE = new xtb();

    public xtb() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[close] already close ! should not close it again .";
    }
}
