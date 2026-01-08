package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeSection.kt */
/* loaded from: classes10.dex */
public final class z4 extends Lambda implements Function0<String> {
    public static final z4 INSTANCE = new z4();

    public z4() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onFailAndExit AIBestTakeState.RECOGNIZING_FAIL";
    }
}
