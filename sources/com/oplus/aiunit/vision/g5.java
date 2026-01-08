package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeSection.kt */
/* loaded from: classes10.dex */
public final class g5 extends Lambda implements Function0<String> {
    public static final g5 INSTANCE = new g5();

    public g5() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onRecognized: bitmap is recycled or null";
    }
}
