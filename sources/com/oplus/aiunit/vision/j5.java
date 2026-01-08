package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeSection.kt */
/* loaded from: classes10.dex */
public final class j5 extends Lambda implements Function0<String> {
    public static final j5 INSTANCE = new j5();

    public j5() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onReplacing: bitmap is recycled or null";
    }
}
